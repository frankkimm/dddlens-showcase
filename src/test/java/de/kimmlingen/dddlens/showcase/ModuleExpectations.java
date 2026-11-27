package de.kimmlingen.dddlens.showcase;

import com.fasterxml.jackson.databind.JsonNode;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

/**
 * Compares the Maven modules in the model export of an application with the layers expected from the structure of its
 * project ({@code modules} in the expectations: module name to layer, e.g. {@code model: DOMAIN}).
 */
final class ModuleExpectations {

    private ModuleExpectations() {
    }

    /**
     * Returns the deviations from the expected layers of the modules.
     *
     * @param expected expectations of the application
     * @param export   model export of the application; a missing node without export
     * @return deviations, empty if every expected module has its layer
     */
    static List<String> check(final JsonNode expected, final JsonNode export) {
        final List<String> deviations = new ArrayList<>();
        final Map<String, String> layers = new TreeMap<>();
        export.path("modules").path("modules").forEach(module -> layers.put(module.path("name").asText(),
            module.path("layer").asText()));
        expected.path("modules").properties().forEach(entry -> {
            final String actual = layers.get(entry.getKey());
            if (!entry.getValue().asText().equals(actual)) {
                deviations.add("module " + entry.getKey() + " is " + (actual == null ? "missing" : actual)
                    + ", expected " + entry.getValue().asText());
            }
        });
        return deviations;
    }
}
