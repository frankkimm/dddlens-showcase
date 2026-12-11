package de.kimmlingen.dddlens.showcase;

import com.fasterxml.jackson.databind.JsonNode;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import java.util.TreeSet;

/**
 * Checks the expected interfaces of a public example against its system export and the expected bounded contexts
 * against its analysis export. Keys missing in the expectations are not checked; endpoints are checked as subset.
 */
final class SystemExpectations {

    private SystemExpectations() {
    }

    /**
     * What a run found, in short, for the result table.
     *
     * @param interfaces offered HTTP interfaces (controllers and resources) with their endpoints
     * @param clients    used interfaces
     * @param channels   message channels
     * @param database   kinds of database access, or {@code -}
     * @param contexts   proposed bounded contexts, or {@code -}
     */
    record Found(int interfaces, int clients, int channels, String database, String contexts) {
    }

    /**
     * Summarises what a run found.
     *
     * @param application the participant of the application in the system export, or a missing node
     * @param analysis    the analysis export, or a missing node
     * @return the summary
     */
    static Found found(final JsonNode application, final JsonNode analysis) {
        int interfaces = 0;
        for (final JsonNode offered : application.path("offered")) {
            if (!offered.path("kind").isMissingNode()) {
                interfaces++;
            }
        }
        final List<String> access = new ArrayList<>();
        application.path("database").path("access").forEach(kind -> access.add(kind.asText()));
        final List<String> contexts = new ArrayList<>();
        analysis.path("partitions").forEach(partition -> contexts.add(partition.path("name").asText()));
        return new Found(interfaces, application.path("clients").size(), application.path("channels").size(),
            access.isEmpty() ? "-" : String.join(", ", access), contexts.isEmpty() ? "-" : String.join(", ", contexts));
    }

    /**
     * Checks the expectations of one application.
     *
     * @param expected    the expectations of the application
     * @param application the participant of the application in the system export, or a missing node
     * @param analysis    the analysis export, or a missing node
     * @return the deviations, empty if everything expected was found
     */
    static List<String> check(final JsonNode expected, final JsonNode application, final JsonNode analysis) {
        final List<String> deviations = new ArrayList<>();
        final JsonNode system = expected.path("system");
        system.path("offered").forEach(offered -> offered(offered, application, deviations));
        system.path("used").forEach(used -> used(used, application, deviations));
        system.path("channels").forEach(channel -> channel(channel, application, deviations));
        if (!system.path("database").isMissingNode()) {
            final Set<String> wanted = texts(system.path("database"));
            final Set<String> found = texts(application.path("database").path("access"));
            if (!wanted.equals(found)) {
                deviations.add("database " + found + ", expected " + wanted);
            }
        }
        if (!expected.path("contexts").isMissingNode()) {
            final Set<String> wanted = texts(expected.path("contexts"));
            final Set<String> found = new TreeSet<>();
            analysis.path("partitions").forEach(partition -> found.add(partition.path("name").asText()));
            if (!wanted.equals(found)) {
                deviations.add("contexts " + found + ", expected " + wanted);
            }
        }
        return deviations;
    }

    private static void offered(final JsonNode expected, final JsonNode application, final List<String> deviations) {
        final String adapter = expected.path("adapter").asText();
        final String kind = expected.path("kind").asText("java-api");
        for (final JsonNode offered : application.path("offered")) {
            if (named(offered.path("adapter").asText(), adapter) && kind.equals(offered.path("kind")
                .asText("java-api"))) {
                final Set<String> endpoints = new TreeSet<>();
                offered.path("operations").forEach(operation -> {
                    final JsonNode http = operation.path("http");
                    if (!http.isMissingNode()) {
                        endpoints.add(http.path("method").asText() + " " + http.path("path").asText());
                    }
                });
                expected.path("endpoints").forEach(endpoint -> {
                    if (!endpoints.contains(endpoint.asText())) {
                        deviations.add(adapter + ": endpoint " + endpoint.asText() + " missing");
                    }
                });
                return;
            }
        }
        deviations.add(adapter + " (" + kind + ") not offered");
    }

    private static void used(final JsonNode expected, final JsonNode application, final List<String> deviations) {
        final String name = expected.path("name").asText();
        for (final JsonNode client : application.path("clients")) {
            if (named(client.path("client").asText(), name)) {
                final JsonNode target = expected.path("target");
                if (target.isNull() && client.has("target")) {
                    deviations.add(name + ": target " + client.path("target").asText() + ", expected none");
                } else if (target.isTextual() && !target.asText().equals(client.path("target").asText())) {
                    deviations.add(name + ": target " + client.path("target").asText() + ", expected "
                        + target.asText());
                }
                return;
            }
        }
        deviations.add("client " + name + " not found");
    }

    private static void channel(final JsonNode expected, final JsonNode application, final List<String> deviations) {
        final String name = expected.path("name").isNull() ? null : expected.path("name").asText(null);
        final String technology = expected.path("technology").asText();
        final String direction = expected.path("direction").asText();
        for (final JsonNode channel : application.path("channels")) {
            final String found = channel.has("name") ? channel.path("name").asText() : null;
            if (technology.equals(channel.path("technology").asText())
                && direction.equals(channel.path("direction").asText())
                && (name == null ? found == null : name.equals(found)) && contractFits(expected, channel)) {
                return;
            }
        }
        deviations.add("channel " + (name == null ? "without name" : name) + " (" + technology + ", " + direction
            + (expected.has("contract") ? ", contract " + expected.path("contract").asText(null) : "")
            + ") not found");
    }

    /** Whether the channel is assigned to the expected contract channel; null expects none. Without key: any. */
    private static boolean contractFits(final JsonNode expected, final JsonNode channel) {
        if (!expected.has("contract")) {
            return true;
        }
        final String wanted = expected.path("contract").isNull() ? null : expected.path("contract").asText();
        final String found = channel.has("contractChannel") ? channel.path("contractChannel").asText() : null;
        return wanted == null ? found == null : wanted.equals(found);
    }

    private static boolean named(final String qualified, final String simple) {
        return qualified.endsWith("." + simple) || qualified.endsWith("$" + simple) || qualified.equals(simple);
    }

    private static Set<String> texts(final JsonNode array) {
        final Set<String> result = new TreeSet<>();
        array.forEach(value -> result.add(value.asText()));
        return result;
    }
}
