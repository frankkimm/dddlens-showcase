package de.kimmlingen.dddlens.showcase;

import com.fasterxml.jackson.databind.JsonNode;
import java.util.ArrayList;
import java.util.List;

/**
 * Compares the deliveries in the system export with the resources expected from the charts and manifests of the
 * project ({@code deployment} in the expectations): each expected resource is rendered in its environment and assigned
 * to the application, and each expected rule of the mesh lies at its connection.
 */
final class DeploymentExpectations {

    /** Prefix of a deviation that a known limit in the expectations ({@code deploymentKnownLimit}) documents. */
    static final String KNOWN_LIMIT = "known limit: ";

    private DeploymentExpectations() {
    }

    /**
     * Returns the deviations from the expected deliveries.
     *
     * @param name     the name of the application
     * @param expected expectations of the application
     * @param system   the system export; a missing node without export
     * @return deviations, empty if all expected resources are there; with a known limit each one starts with
     *         {@link #KNOWN_LIMIT} and is reported, not checked
     */
    static List<String> check(final String name, final JsonNode expected, final JsonNode system) {
        final List<String> deviations = new ArrayList<>();
        final JsonNode deployment = system.path("deployment");
        for (final JsonNode wanted : expected.path("deployment").path("resources")) {
            final String environment = wanted.path("environment").asText();
            final String label = environment + " " + wanted.path("kind").asText() + "/" + wanted.path("name").asText();
            final JsonNode found = resource(deployment, environment, wanted.path("kind").asText(),
                wanted.path("name").asText());
            if (found == null) {
                deviations.add("no resource " + label);
            } else if (!name.equals(found.path("application").asText())) {
                deviations.add(label + " assigned to " + found.path("application").asText("nothing"));
            }
        }
        for (final JsonNode wanted : expected.path("deployment").path("meshRules")) {
            final String label = wanted.path("environment").asText() + " " + wanted.path("resource").asText();
            boolean found = false;
            for (final JsonNode rule : deployment.path("meshRules")) {
                found |= rule.path("environment").asText().equals(wanted.path("environment").asText())
                    && rule.path("resource").asText().equals(wanted.path("resource").asText())
                    && rule.path("text").asText().contains(wanted.path("text").asText());
            }
            if (!found) {
                deviations.add("no rule " + label + " with " + wanted.path("text").asText());
            }
        }
        if (!expected.path("deploymentKnownLimit").isMissingNode()) {
            deviations.replaceAll(deviation -> KNOWN_LIMIT + deviation);
        }
        return deviations;
    }

    /** The rendered resource of a kind and name in an environment; {@code null} if there is none. */
    private static JsonNode resource(final JsonNode deployment, final String environment, final String kind,
            final String name) {
        for (final JsonNode delivery : deployment.path("deliveries")) {
            if (!environment.equals(delivery.path("environment").asText())) {
                continue;
            }
            for (final JsonNode resource : delivery.path("resources")) {
                if (kind.equals(resource.path("kind").asText()) && name.equals(resource.path("name").asText())) {
                    return resource;
                }
            }
        }
        return null;
    }
}
