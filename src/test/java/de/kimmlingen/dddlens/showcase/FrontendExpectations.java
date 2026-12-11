package de.kimmlingen.dddlens.showcase;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.node.MissingNode;
import java.util.ArrayList;
import java.util.List;

/**
 * Compares the frontends in the system export with the frontends expected from the code of their projects
 * ({@code frontends} in the expectations of the application they call): the routes are read, and each expected call
 * leads from its route through the operation of the description to the endpoint of the application.
 */
final class FrontendExpectations {

    private FrontendExpectations() {
    }

    /**
     * Returns the deviations from the expected frontends.
     *
     * @param expected expectations of the application
     * @param system   the system export; a missing node without export
     * @return deviations, empty if all expected frontends are as expected
     */
    static List<String> check(final JsonNode expected, final JsonNode system) {
        final List<String> deviations = new ArrayList<>();
        for (final JsonNode wanted : expected.path("frontends")) {
            final String name = wanted.path("name").asText();
            final JsonNode frontend = byName(system.path("frontends"), name);
            if (frontend == null) {
                deviations.add("frontend " + name + " not read");
                continue;
            }
            final List<String> routes = new ArrayList<>();
            collect(frontend.path("routes"), routes);
            wanted.path("routes").forEach(route -> {
                if (!routes.contains(route.asText())) {
                    deviations.add(name + ": no route " + route.asText());
                }
            });
            final JsonNode operations = operationsOf(system, name);
            for (final JsonNode call : wanted.path("calls")) {
                final String label = call.path("owner").asText() + "." + call.path("member").asText();
                final JsonNode found = callOf(frontend, call);
                if (found == null) {
                    deviations.add(name + ": no call " + label);
                    continue;
                }
                final String operation = found.path("operation").path("operationId").asText();
                if (!operation.equals(call.path("operation").asText())) {
                    deviations.add(name + ": " + label + " meets " + operation + ", expected "
                        + call.path("operation").asText());
                    continue;
                }
                final JsonNode target = byOperation(operations, operation);
                final String endpoint = target == null || target.path("endpoint").isMissingNode() ? "none"
                    : simple(target.path("endpoint").path("adapter").asText()) + "."
                        + target.path("endpoint").path("method").asText();
                if (!endpoint.equals(call.path("endpoint").asText())) {
                    deviations.add(name + ": " + operation + " at " + endpoint + ", expected "
                        + call.path("endpoint").asText());
                }
            }
        }
        return deviations;
    }

    private static void collect(final JsonNode routes, final List<String> paths) {
        for (final JsonNode route : routes) {
            paths.add(route.path("path").asText());
            collect(route.path("children"), paths);
        }
    }

    private static JsonNode callOf(final JsonNode frontend, final JsonNode call) {
        for (final JsonNode candidate : frontend.path("calls")) {
            if (candidate.path("owner").asText().equals(call.path("owner").asText())
                && candidate.path("member").asText().equals(call.path("member").asText())) {
                return candidate;
            }
        }
        return null;
    }

    private static JsonNode operationsOf(final JsonNode system, final String frontend) {
        for (final JsonNode entry : system.path("operations")) {
            if (frontend.equals(entry.path("frontend").asText())) {
                return entry.path("operations");
            }
        }
        return MissingNode.getInstance();
    }

    private static JsonNode byOperation(final JsonNode operations, final String operationId) {
        for (final JsonNode operation : operations) {
            if (operationId.equals(operation.path("operationId").asText())) {
                return operation;
            }
        }
        return null;
    }

    private static JsonNode byName(final JsonNode list, final String name) {
        for (final JsonNode entry : list) {
            if (name.equals(entry.path("name").asText())) {
                return entry;
            }
        }
        return null;
    }

    private static String simple(final String name) {
        return name.substring(name.lastIndexOf('.') + 1);
    }
}
