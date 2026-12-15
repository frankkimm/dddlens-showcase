package de.kimmlingen.dddlens.showcase;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.node.ArrayNode;
import com.fasterxml.jackson.databind.node.ObjectNode;
import com.fasterxml.jackson.dataformat.yaml.YAMLFactory;
import de.kimmlingen.dddlens.application.analysis.port.in.AnalyzeWorkspaceCommand;
import de.kimmlingen.dddlens.application.analysis.port.in.WorkspaceAnalysisResult;
import de.kimmlingen.dddlens.application.workspace.model.RunOptions;
import de.kimmlingen.dddlens.application.workspace.port.in.RunWorkspaceCommand;
import de.kimmlingen.dddlens.bootstrap.DddlensRunner;
import de.kimmlingen.dddlens.domain.workspace.ApplicationOutcome;
import de.kimmlingen.dddlens.domain.workspace.ApplicationResult;
import de.kimmlingen.dddlens.domain.workspace.WorkspaceResult;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.time.Duration;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.TreeSet;
import java.util.concurrent.TimeUnit;
import java.util.stream.Collectors;
import java.util.stream.Stream;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.Assumptions;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

/**
 * The showcase of dddlens: public DDD and hexagonal repositories, fetched at their commits and documented from their
 * sources without a build. Writes {@code target/showcase/result.md} and {@code index.html}; with
 * {@code -Dshowcase.updateGallery=true} the gallery in {@code gallery/} and the proposed configurations in
 * {@code public-examples/<name>/dddlens.yaml}. {@code -Dshowcase.only=<name>,…} runs only the named applications. dddlens
 * describing itself lives in the dddlens repository.
 */
@DisplayName("Showcase")
class ShowcaseIT {

    private static final Path EXAMPLES = Path.of("public-examples");
    private static final Path OUTPUT = Path.of("target/showcase").toAbsolutePath();
    private static final Path CHECKOUTS = Path.of("target/repositories").toAbsolutePath();
    private static final Path GALLERY = Path.of("gallery/examples");
    private static final Path DDDLENS = Path.of(System.getProperty("showcase.dddlens.dir", "../dddlens"));
    private static final boolean UPDATE_GALLERY = Boolean.getBoolean("showcase.updateGallery");
    private static final Set<String> ONLY = Arrays.stream(System.getProperty("showcase.only", "").split(","))
        .map(String::strip).filter(name -> !name.isEmpty()).collect(Collectors.toCollection(TreeSet::new));

    /** Placeholder for the dddlens version in the checked in configurations. */
    private static final String VERSION_PLACEHOLDER = "${dddlens.version}";

    /** Analysis and documentation of one application may take at most this long, without fetching. */
    private static final Duration LIMIT = Duration.ofMinutes(2);

    private final ObjectMapper yaml = new ObjectMapper(new YAMLFactory());
    private final ObjectMapper json = new ObjectMapper();

    /**
     * Git writes its objects read-only; on Windows a later {@code mvn clean} could not delete the copies. They stay
     * for the next run, but writable.
     */
    @AfterAll
    static void makeCopiesWritable() throws IOException {
        if (Files.exists(CHECKOUTS)) {
            try (Stream<Path> files = Files.walk(CHECKOUTS)) {
                files.forEach(file -> file.toFile().setWritable(true));
            }
        }
    }

    @Test
    @DisplayName("analyses and documents the public examples from their sources, with the expected results")
    void shouldDocumentPublicExamples() throws Exception {
        final JsonNode expectations = yaml.readTree(EXAMPLES.resolve("expectations.yaml").toFile()).get("applications");
        final JsonNode workspaceFile = yaml.readTree(EXAMPLES.resolve("dddlens-workspace.yaml").toFile());
        final Map<String, JsonNode> all = new LinkedHashMap<>();
        workspaceFile.get("applications").forEach(application -> all.put(application.get("name").asText(),
            application));
        assertThat(new TreeSet<>(fieldNames(expectations))).as("expectations and workspace name the same applications")
            .isEqualTo(new TreeSet<>(all.keySet()));
        final Map<String, JsonNode> applications = new LinkedHashMap<>();
        all.forEach((name, application) -> {
            if (ONLY.isEmpty() || ONLY.contains(name)) {
                applications.put(name, application);
            }
        });
        Assumptions.assumeFalse(applications.isEmpty(), "no public example selected by showcase.only");

        Files.createDirectories(OUTPUT);
        // A configuration left by an earlier run would be kept and used instead of the new proposal; the copies of
        // the repositories stay.
        for (final String name : applications.keySet()) {
            delete(OUTPUT.resolve(name));
        }
        final Path workspace = Files.copy(EXAMPLES.resolve("dddlens-workspace.yaml"),
            OUTPUT.resolve("dddlens-workspace.yaml"), StandardCopyOption.REPLACE_EXISTING);
        final DddlensRunner runner = new DddlensRunner();
        // First pass: fetch every repository and propose its configuration.
        runner.analyzeWorkspace().execute(new AnalyzeWorkspaceCommand(workspace, applications.keySet(),
            options(true), null, null));

        final List<Outcome> outcomes = new ArrayList<>();
        for (final String name : applications.keySet()) {
            outcomes.add(measure(runner, workspace, systemOf(name, applications.get(name),
                    frontendsOf(name, workspaceFile.path("frontends")), expectations.get(name).has("deployment")
                        ? workspaceFile.path("deployments") : null), name,
                expectations.get(name), applications.get(name).get("repository").get("commit").asText()));
        }
        final List<String> dirty = dirtyCopies();
        Files.writeString(OUTPUT.resolve("result.md"), "# Showcase\n\n" + version() + "\n\n" + table(outcomes, false)
            + (dirty.isEmpty() ? "" : "\nCopies with changes: " + dirty + "\n"), StandardCharsets.UTF_8);
        // The entry page written by a workspace run would name only one application; this one names all.
        Files.writeString(OUTPUT.resolve("index.html"), overview(outcomes), StandardCharsets.UTF_8);
        if (UPDATE_GALLERY) {
            gallery(outcomes, applications.size() == all.size());
        }
        // The proposals are checked in next to the workspace, so that it opens in the web UI; the analysis starts
        // from scratch every time, and a proposal that changed shows here.
        final List<String> changedProposals = new ArrayList<>();
        for (final String name : applications.keySet()) {
            final Path proposed = OUTPUT.resolve(name).resolve("dddlens.yaml");
            if (!Files.isRegularFile(proposed)) {
                continue;
            }
            final Path kept = EXAMPLES.resolve(name).resolve("dddlens.yaml");
            final String text = withPlaceholder(Files.readString(proposed, StandardCharsets.UTF_8));
            if (UPDATE_GALLERY) {
                Files.createDirectories(kept.getParent());
                Files.writeString(kept, text, StandardCharsets.UTF_8);
            } else if (!Files.isRegularFile(kept) || !Files.readString(kept, StandardCharsets.UTF_8).equals(text)) {
                changedProposals.add(name);
            }
        }

        // Every application is documented without error; the share of types with a role is reported as a guide.
        assertThat(outcomes).as("applications documented without error").allMatch(Outcome::documented);
        for (final Outcome outcome : outcomes.stream().filter(outcome -> "core".equals(outcome.set())).toList()) {
            if (!outcome.expectedProfile().isEmpty()) {
                assertThat(outcome.profile()).as(outcome.name() + ": profile").isEqualTo(outcome.expectedProfile());
            }
            // A known limit of the recognition is documented in the expectations instead of being checked.
            if (expectations.get(outcome.name()).path("knownLimit").isMissingNode()) {
                assertThat(outcome.wrongRoles()).as(outcome.name() + ": expected aggregates, entities and module layers")
                    .isEmpty();
            }
            assertThat(outcome.duration()).as(outcome.name() + ": analysis and documentation")
                .isLessThanOrEqualTo(LIMIT);
        }
        // The expected interfaces, channels, databases and bounded contexts of every repository; a known limit of
        // the recognition of the system is documented instead of being checked.
        for (final Outcome outcome : outcomes) {
            if (expectations.get(outcome.name()).path("systemKnownLimit").isMissingNode()) {
                // Deviations of the deliveries under a known limit (deploymentKnownLimit) are reported only.
                assertThat(outcome.systemDeviations()).as(outcome.name() + ": expected system")
                    .allMatch(deviation -> deviation.startsWith(DeploymentExpectations.KNOWN_LIMIT));
            }
            // The expected use cases, taken from the code of each project; a known limit is documented instead.
            if (expectations.get(outcome.name()).path("useCasesKnownLimit").isMissingNode()) {
                assertThat(outcome.useCaseDeviations()).as(outcome.name() + ": expected use cases").isEmpty();
            }
        }
        assertThat(dirty).as("copies with changes").isEmpty();
        assertThat(changedProposals).as("proposed configurations that differ from public-examples/<name>/dddlens.yaml"
            + " (update with -Dshowcase.updateGallery=true)").isEmpty();
        // Outputs and gallery are published: they name no folder of the machine that wrote them
        assertThat(localFolders(List.of(OUTPUT, GALLERY))).as("outputs naming a folder of this machine").isEmpty();
    }

    /**
     * The text outputs below the folders that name a folder of this machine: a file: address, the temporary folder
     * of the system (e.g. of sources compiled there) or the home folder of the user.
     *
     * @param folders the folders
     * @return per file the first such name found
     * @throws IOException if a file cannot be read
     */
    static List<String> localFolders(final List<Path> folders) throws IOException {
        final List<String> local = new ArrayList<>();
        final List<String> named = List.of("file:/", "dddlens-sources-",
            slash(Path.of(System.getProperty("java.io.tmpdir")).toAbsolutePath().normalize()),
            slash(Path.of(System.getProperty("user.home")).toAbsolutePath().normalize()));
        for (final Path folder : folders) {
            for (final Path file : files(folder, Set.of(".html", ".md", ".adoc", ".json", ".puml", ".nomnoml",
                ".svg"))) {
                final String text = Files.readString(file, StandardCharsets.UTF_8).replace('\\', '/');
                named.stream().filter(text::contains).findFirst().ifPresent(name -> local.add(slash(file) + ": "
                    + name));
            }
        }
        return local;
    }

    private static String slash(final Path path) {
        return path.toString().replace('\\', '/');
    }

    /**
     * Version and commit of dddlens the showcase ran with: the version of the installed modules, the commit of the
     * dddlens repository next to the showcase, if there is one.
     *
     * @return a line for result and gallery
     */
    static String version() {
        String commit = "unknown";
        try {
            final Process process = new ProcessBuilder("git", "rev-parse", "--short=12", "HEAD")
                .directory(DDDLENS.toFile()).redirectErrorStream(true).start();
            final String output = new String(process.getInputStream().readAllBytes(), StandardCharsets.UTF_8).strip();
            if (process.waitFor(1, TimeUnit.MINUTES) && process.exitValue() == 0 && !output.isEmpty()) {
                commit = output;
            }
        } catch (final IOException e) {
            commit = "unknown";
        } catch (final InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        return "dddlens " + DddlensRunner.version() + ", commit `" + commit + "` of " + DDDLENS.toAbsolutePath()
            .normalize().getFileName();
    }

    /**
     * Replaces the running dddlens version by {@link #VERSION_PLACEHOLDER}, as in the checked in configurations.
     */
    private static String withPlaceholder(final String text) {
        return text.replace("dddlens " + DddlensRunner.version(), "dddlens " + VERSION_PLACEHOLDER);
    }

    /**
     * Writes a workspace with this one application in a folder of its own, so that its run is a run of all
     * applications and writes a system report into the folder of the application; configuration and output stay
     * where the shared workspace has them, its entry page is not touched. The frontends that call the application
     * belong to its system, and the deliveries of the shared workspace when its expectations name deliveries.
     */
    private Path systemOf(final String name, final JsonNode application, final ArrayNode frontends,
            final JsonNode deployments)
            throws IOException {
        final String folder = "../../" + name;
        final ObjectNode single = application.deepCopy();
        single.put("config", folder + "/dddlens.yaml");
        single.put("output", folder);
        final ObjectNode root = yaml.createObjectNode();
        root.put("version", 1);
        final ObjectNode system = root.putObject("system");
        system.put("output", folder + "/system");
        system.putArray("formats").add("nomnoml").add("plantuml").add("html").add("svg");
        system.putObject("svg").putArray("sources").add("plantuml").add("nomnoml");
        // The architecture page of the application, next to its other outputs and so in the gallery.
        root.putObject("documentation").put("enabled", true).put("directory", folder + "/architecture");
        root.putArray("applications").add(single);
        // the deliveries only for an application whose expectations name them, so that the others fetch nothing more
        if (deployments != null && !deployments.isMissingNode()) {
            root.set("deployments", deployments.deepCopy());
        }
        if (!frontends.isEmpty()) {
            root.set("frontends", frontends);
        }
        final Path file = Files.createDirectories(OUTPUT.resolve("systems").resolve(name))
            .resolve("dddlens-workspace.yaml");
        Files.writeString(file, yaml.writeValueAsString(root), StandardCharsets.UTF_8);
        return file;
    }

    /** The frontends of the shared workspace that call the application: a prefix of theirs names it. */
    private ArrayNode frontendsOf(final String name, final JsonNode frontends) {
        final ArrayNode result = yaml.createArrayNode();
        for (final JsonNode frontend : frontends) {
            boolean calls = false;
            for (final JsonNode prefix : frontend.path("prefixes")) {
                calls |= name.equals(prefix.path("application").asText());
            }
            if (calls) {
                result.add(frontend.deepCopy());
            }
        }
        return result;
    }

    private Outcome measure(final DddlensRunner runner, final Path workspace, final Path system, final String name,
            final JsonNode expected, final String commit) throws IOException {
        final long start = System.nanoTime();
        final WorkspaceAnalysisResult analysis = runner.analyzeWorkspace().execute(new AnalyzeWorkspaceCommand(
            workspace, Set.of(name), options(false), null, null));
        // The run of the workspace with this application alone also writes its system report; the sources of the
        // deliveries, named only in this run, are fetched here the first time and reused afterwards.
        final ApplicationResult run = runner.runWorkspace().execute(new RunWorkspaceCommand(system, null,
            options(expected.has("deployment")), null)).applications().getFirst();
        final Duration duration = Duration.ofNanos(System.nanoTime() - start);
        final WorkspaceAnalysisResult.ApplicationAnalysis analysed = analysis.applications().getFirst();
        final String failure = analysed.failure() != null ? analysed.failure().toString()
            : run.failure() != null ? run.failure().toString() : null;
        final double share = analysed.result() == null || analysed.result().typesInScope() == 0 ? 0
            : (double) analysed.result().typesWithRole() / analysed.result().typesInScope();
        final List<String> wrong = new ArrayList<>();
        final Path export = run.outputDirectory().resolve("model.json");
        final JsonNode exported = Files.isRegularFile(export) ? json.readTree(export.toFile()) : json.missingNode();
        if (!exported.isMissingNode()) {
            final JsonNode types = exported.get("types");
            expected.path("aggregates").forEach(type -> check(types, type.asText(), "AGGREGATE_ROOT", wrong));
            expected.path("entities").forEach(type -> check(types, type.asText(), "ENTITY", wrong));
            wrong.addAll(ModuleExpectations.check(expected, exported));
            wrong.addAll(ProcessExpectations.check(expected, exported));
        }
        final JsonNode application = participant(run.outputDirectory().resolve("system/system.json"), name);
        final Path systemExport = run.outputDirectory().resolve("system/system.json");
        // the drill-down from a frontend down to the tables: calls to endpoints here, use cases to tables below
        final List<String> chains = new ArrayList<>(UseCaseExpectations.check(expected, exported));
        chains.addAll(FrontendExpectations.check(expected, Files.isRegularFile(systemExport)
            ? json.readTree(systemExport.toFile()) : json.missingNode()));
        final Path analysisExport = run.outputDirectory().resolve("analysis/analysis.json");
        final JsonNode analysisJson = Files.isRegularFile(analysisExport) ? json.readTree(analysisExport.toFile())
            : json.missingNode();
        // the expected interfaces and the expected deliveries of the system
        final List<String> systemDeviations = new ArrayList<>(SystemExpectations.check(expected, application,
            analysisJson));
        systemDeviations.addAll(DeploymentExpectations.check(name, expected, Files.isRegularFile(systemExport)
            ? json.readTree(systemExport.toFile()) : json.missingNode()));
        return new Outcome(name, expected.path("set").asText("extension"), expected.path("url").asText(),
            expected.path("license").asText(), expected.path("gallery").asBoolean(false), commit,
            expected.path("profile").asText(""), analysed.result() == null ? "" : analysed.result().selectedProfile(),
            share, analysed.result() == null ? 0 : analysed.result().typesInScope(), wrong, duration, failure,
            run.outputDirectory(), systemDeviations,
            SystemExpectations.found(application, analysisJson), chains,
            UseCaseExpectations.count(exported));
    }

    /**
     * The participant of the application in its system export; a missing node without export.
     */
    private JsonNode participant(final Path export, final String name) throws IOException {
        if (!Files.isRegularFile(export)) {
            return json.missingNode();
        }
        for (final JsonNode participant : json.readTree(export.toFile()).path("participants")) {
            if (name.equals(participant.path("name").asText())) {
                return participant;
            }
        }
        return json.missingNode();
    }

    private static void check(final JsonNode types, final String simpleName, final String role,
            final List<String> wrong) {
        final List<JsonNode> matches = new ArrayList<>();
        types.forEach(type -> {
            final String name = type.get("name").asText();
            if (name.endsWith("." + simpleName)) {
                matches.add(type);
            }
        });
        if (matches.size() != 1) {
            wrong.add(simpleName + " (" + matches.size() + " types)");
            return;
        }
        final Set<String> roles = new TreeSet<>();
        matches.getFirst().path("roles").forEach(assigned -> roles.add(assigned.get("role").asText()));
        if (!roles.contains(role)) {
            wrong.add(simpleName + " is " + roles + ", not " + role);
        }
    }

    private static RunOptions options(final boolean fetch) {
        return new RunOptions(true, false, null, null, null, CHECKOUTS, fetch);
    }

    private static List<String> dirtyCopies() throws Exception {
        final List<String> dirty = new ArrayList<>();
        if (!Files.isDirectory(CHECKOUTS)) {
            return dirty;
        }
        try (Stream<Path> paths = Files.walk(CHECKOUTS, 6)) {
            for (final Path git : paths.filter(path -> path.getFileName().toString().equals(".git")).toList()) {
                final Process process = new ProcessBuilder("git", "status", "--porcelain").directory(
                    git.getParent().toFile()).redirectErrorStream(true).start();
                final String output = new String(process.getInputStream().readAllBytes(), StandardCharsets.UTF_8);
                process.waitFor(1, TimeUnit.MINUTES);
                if (!output.isBlank()) {
                    dirty.add(CHECKOUTS.relativize(git.getParent()).toString().replace('\\', '/'));
                }
            }
        }
        return dirty;
    }

    /**
     * The short name of a repository for the table: owner and name of a GitHub repository, with the branch after
     * {@code @} when the address names one; any other address unchanged.
     *
     * @param url the address of the repository
     * @return the label of its link
     */
    private static String repositoryLabel(final String url) {
        final String github = "https://github.com/";
        return url.startsWith(github) ? url.substring(github.length()).replace("/tree/", "@") : url;
    }

    /**
     * The table of the outcomes in Markdown.
     *
     * @param outcomes the outcomes of the run
     * @param gallery  whether the table is the overview of the gallery: then the name of an application in the gallery
     *                 links to its diagram page there
     * @return the table
     */
    private static String table(final List<Outcome> outcomes, final boolean gallery) {
        final StringBuilder out = new StringBuilder();
        out.append("| Application | Pages | System | Set | Repository | Commit | Profile (expected) | Types in scope |"
            + " With role | Expected roles | Interfaces | Channels | Database | Contexts | Expected system | Use cases"
            + " | Expected use cases | Time | Status |\n");
        out.append("|---|---|---|---|---|---|---|---:|---:|---|---:|---:|---|---|---|---:|---|---:|---|\n");
        for (final Outcome outcome : outcomes) {
            final String name = gallery && outcome.gallery() && outcome.documented()
                ? "[" + outcome.name() + "](" + outcome.name() + "/index.html)" : outcome.name();
            out.append("| " + name + " | " + pageLinks(outcome, gallery) + " | " + systemLink(outcome, gallery) + " | "
                + outcome.set() + " | ["
                + repositoryLabel(outcome.url()) + "]("
                + outcome.url() + ") | `"
                + outcome.commit().substring(0, 12) + "` | " + outcome.profile()
                + (outcome.expectedProfile().isEmpty() ? "" : " (" + outcome.expectedProfile() + ")") + " | "
                + outcome.typesInScope() + " | " + String.format(Locale.ROOT, "%.1f %%", outcome.share() * 100)
                + " | " + (outcome.wrongRoles().isEmpty() ? "ok" : String.join("; ", outcome.wrongRoles())) + " | "
                + outcome.found().interfaces() + " (+" + outcome.found().clients() + " used) | "
                + outcome.found().channels() + " | " + outcome.found().database() + " | " + outcome.found().contexts()
                + " | " + systemCell(outcome) + " | "
                + outcome.useCases() + " | " + (outcome.useCaseDeviations().isEmpty() ? "ok"
                    : String.join("; ", outcome.useCaseDeviations())) + " | "
                + outcome.duration().toSeconds() + " s | " + (outcome.documented() ? "documented"
                    : "failed: " + outcome.failure()) + " |\n");
        }
        return out.toString();
    }

    /**
     * The cell of the system view: in the overview of the gallery a link to the system overview of the application,
     * when it was written; otherwise {@code -}.
     */
    private static String systemLink(final Outcome outcome, final boolean gallery) {
        if (!gallery || !outcome.gallery() || !outcome.documented() || !hasSystem(outcome)) {
            return "-";
        }
        final String export = Files.isRegularFile(outcome.output().resolve("system/system.json"))
            ? " · [export](" + outcome.name() + "/system/system.json)" : "";
        return "[system view](" + outcome.name() + "/system/index.html)" + export;
    }

    /** The pages of an application in the gallery and the file each lives in, in the order of the column Pages. */
    private static final List<Map.Entry<String, String>> PAGES = List.of(Map.entry("documentation", "index.html"),
        Map.entry("architecture", "architecture.html"), Map.entry("report", "report.html"),
        Map.entry("analysis", "analysis/analysis-report.html"), Map.entry("export", "model.json"));

    /**
     * The cell of the pages: in the overview of the gallery links to documentation, architecture, report, analysis and
     * export, each only when the run wrote its file; otherwise {@code -}.
     */
    private static String pageLinks(final Outcome outcome, final boolean gallery) {
        if (!gallery || !outcome.gallery() || !outcome.documented()) {
            return "-";
        }
        final List<String> links = PAGES.stream()
            .filter(page -> Files.isRegularFile(outcome.output().resolve(page.getValue())))
            .map(page -> "[" + page.getKey() + "](" + outcome.name() + "/" + page.getValue() + ")").toList();
        return links.isEmpty() ? "-" : String.join(" · ", links);
    }

    /** The cell of the expected system: {@code ok} or the deviations, as plain text. */
    private static String systemCell(final Outcome outcome) {
        return outcome.systemDeviations().isEmpty() ? "ok"
            : String.join("; ", outcome.systemDeviations()).replace("|", "\\|");
    }

    /** Whether the run of the application wrote its system overview. */
    private static boolean hasSystem(final Outcome outcome) {
        return Files.isRegularFile(outcome.output().resolve("system/index.html"));
    }

    /**
     * The entry page of the run for the browser: one row per application with its result and links to its
     * documentation, report, system overview and analysis.
     */
    private static String overview(final List<Outcome> outcomes) {
        final StringBuilder rows = new StringBuilder();
        for (final Outcome outcome : outcomes) {
            final String name = outcome.name();
            rows.append("<tr><td>").append(name).append("</td><td>").append(outcome.set()).append("</td><td>")
                .append(outcome.profile()).append(outcome.expectedProfile().isEmpty() ? ""
                    : " (" + outcome.expectedProfile() + ")")
                .append("</td><td>").append(String.format(Locale.ROOT, "%.1f %%", outcome.share() * 100))
                .append("</td><td>").append(outcome.documented() ? "documented" : "failed").append("</td><td>")
                .append(link(name + "/index.html", "documentation")).append(' ')
                .append(link(name + "/report.html", "report")).append(' ')
                .append(link(name + "/system/index.html", "system")).append(' ')
                .append(link(name + "/analysis/analysis-report.html", "analysis")).append(' ')
                .append("<a href=\"").append(outcome.url()).append("\">repository</a></td></tr>\n");
        }
        return "<!doctype html>\n<html lang=\"en\"><head><meta charset=\"utf-8\"><title>Showcase</title>"
            + "<style>body{font-family:sans-serif;margin:2em}table{border-collapse:collapse}"
            + "td,th{border:1px solid #ccc;padding:4px 8px;text-align:left}a{margin-right:6px}</style></head><body>\n"
            + "<h1>Showcase</h1>\n<p>Documented from their sources by " + version().replace("`", "")
            + ".</p>\n<table><tr><th>Application</th><th>Set</th><th>Profile (expected)</th><th>With role</th>"
            + "<th>Status</th><th>Pages</th></tr>\n" + rows + "</table>\n</body></html>\n";
    }

    private static String link(final String path, final String label) {
        return Files.isRegularFile(OUTPUT.resolve(path)) ? "<a href=\"" + path + "\">" + label + "</a>" : "";
    }

    /**
     * Writes the gallery of the applications of this run; the overview table only when all applications ran.
     */
    private static void gallery(final List<Outcome> outcomes, final boolean complete) throws IOException {
        Files.createDirectories(GALLERY);
        final String version = DddlensRunner.version();
        if (complete) {
            Files.writeString(GALLERY.resolve("README.md"), "# Public examples\n\n"
                + "Public DDD and hexagonal repositories, fetched by dddlens at the commit named here and documented"
                + " from their sources without a build, with the configuration dddlens proposed (" + version()
                + ").\nApplications with an open licence link to their diagrams and reports: the column Pages to"
                + " documentation, architecture, report, analysis and export (`model.json`), the column System to"
                + " their system view and its export (`system/system.json`).\n\n" + table(outcomes, true),
                StandardCharsets.UTF_8);
        }
        for (final Outcome outcome : outcomes) {
            final Path target = GALLERY.resolve(outcome.name());
            delete(target);
            if (!outcome.gallery() || !outcome.documented()) {
                continue;
            }
            // Working files stay out of the gallery: the build log and the classes woven for the sequences.
            copy(outcome.output(), target, relative -> !relative.getFileName().toString().equals("build.log")
                && !relative.startsWith("enhanced-classes"));
            Files.writeString(target.resolve("README.md"), "# " + outcome.name() + "\n\n- Repository: "
                + outcome.url() + "\n- Commit: `" + outcome.commit() + "`\n- Licence: " + outcome.license()
                + "\n- dddlens: " + version + "\n- Profile: " + outcome.profile() + "\n\nDiagram page:"
                + " [index.html](index.html), architecture page: [architecture/" + outcome.name() + ".md](architecture/"
                + outcome.name() + ".md), assignment report: [report.md](report.md)"
                + (hasSystem(outcome) ? ", system: [system/index.html](system/index.html)" : "") + ", analysis:"
                + " [analysis/analysis-report.md](analysis/analysis-report.md).\n", StandardCharsets.UTF_8);
        }
    }

    private static void copy(final Path from, final Path to, final java.util.function.Predicate<Path> include)
            throws IOException {
        try (Stream<Path> files = Files.walk(from)) {
            for (final Path file : files.filter(Files::isRegularFile)
                    .filter(file -> include.test(from.relativize(file))).toList()) {
                final Path target = to.resolve(from.relativize(file).toString());
                Files.createDirectories(target.getParent());
                Files.copy(file, target, StandardCopyOption.REPLACE_EXISTING);
            }
        }
    }

    private static List<Path> files(final Path directory, final Set<String> endings) throws IOException {
        if (!Files.isDirectory(directory)) {
            return List.of();
        }
        try (Stream<Path> stream = Files.walk(directory)) {
            return stream.filter(Files::isRegularFile)
                .filter(file -> !file.toString().contains("enhanced-classes"))
                .filter(file -> endings.stream().anyMatch(ending -> file.toString().endsWith(ending)))
                .sorted()
                .toList();
        }
    }

    private static List<String> relative(final Path base, final List<Path> files) {
        return files.stream().map(file -> base.relativize(file).toString().replace('\\', '/')).toList();
    }

    private static void delete(final Path root) throws IOException {
        if (!Files.exists(root)) {
            return;
        }
        try (Stream<Path> files = Files.walk(root)) {
            for (final Path file : files.sorted((a, b) -> b.getNameCount() - a.getNameCount()).toList()) {
                file.toFile().setWritable(true);
                Files.delete(file);
            }
        }
    }

    private static List<String> fieldNames(final JsonNode node) {
        final List<String> names = new ArrayList<>();
        node.fieldNames().forEachRemaining(names::add);
        return names;
    }

    /**
     * Result of one application.
     */
    private record Outcome(String name, String set, String url, String license, boolean gallery, String commit,
            String expectedProfile, String profile, double share, int typesInScope, List<String> wrongRoles,
            Duration duration, String failure, Path output, List<String> systemDeviations,
            SystemExpectations.Found found, List<String> useCaseDeviations, int useCases) {

        boolean documented() {
            return failure == null;
        }
    }
}
