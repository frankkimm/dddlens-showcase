package de.kimmlingen.dddlens.showcase;

import com.fasterxml.jackson.databind.JsonNode;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/**
 * Compares the BPMN processes in the model export of an application with the expectations taken from its models and
 * its workers ({@code processes}: process identifier to {@code deployed} and the work types {@code bound} to code;
 * {@code processFindings}: codes of findings the run must report).
 */
final class ProcessExpectations {

    private ProcessExpectations() {
    }

    /**
     * Returns the deviations from the expected processes.
     *
     * @param expected expectations of the application
     * @param export   model export of the application; a missing node without export
     * @return deviations, empty if every expected process is there, deployed as expected and its work types bound
     */
    static List<String> check(final JsonNode expected, final JsonNode export) {
        final List<String> deviations = new ArrayList<>();
        expected.path("processes").properties().forEach(entry -> {
            final JsonNode process = process(export, entry.getKey());
            if (process == null) {
                deviations.add("process " + entry.getKey() + " is missing");
                return;
            }
            final boolean deployed = entry.getValue().path("deployed").asBoolean(true);
            if (process.path("deployed").asBoolean() != deployed) {
                deviations.add("process " + entry.getKey() + " is " + (deployed ? "not " : "") + "deployed");
            }
            final Set<String> bound = bound(process);
            entry.getValue().path("bound").forEach(type -> {
                if (!bound.contains(type.asText())) {
                    deviations.add("work type " + type.asText() + " of process " + entry.getKey() + " is not bound");
                }
            });
        });
        final Set<String> codes = new HashSet<>();
        export.path("findings").forEach(finding -> codes.add(finding.path("code").asText()));
        expected.path("processFindings").forEach(code -> {
            if (!codes.contains(code.asText())) {
                deviations.add("finding " + code.asText() + " is missing");
            }
        });
        return deviations;
    }

    private static JsonNode process(final JsonNode export, final String id) {
        for (final JsonNode process : export.path("processes").path("processes")) {
            if (id.equals(process.path("id").asText())) {
                return process;
            }
        }
        return null;
    }

    /** The work types of the leading version that are bound to code. */
    private static Set<String> bound(final JsonNode process) {
        final Set<String> bound = new HashSet<>();
        process.path("versions").path(0).path("elements").forEach(element -> {
            if (!element.path("bindings").isEmpty()) {
                bound.add(element.path("workType").asText());
            }
        });
        return bound;
    }
}
