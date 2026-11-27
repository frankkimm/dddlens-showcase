package de.kimmlingen.dddlens.showcase;

import com.fasterxml.jackson.databind.JsonNode;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

/**
 * Compares the views of the use cases in the model export of an application with the use cases expected from the code
 * of its project ({@code useCases} in the expectations): each expected use case has a view, reaches the aggregates
 * named under {@code reads}, writes those under {@code writes} and reaches the tables under {@code tables}.
 */
final class UseCaseExpectations {

    private UseCaseExpectations() {
    }

    /**
     * Returns the deviations from the expected use cases.
     *
     * @param expected expectations of the application
     * @param export   model export of the application; a missing node without export
     * @return deviations, empty if all expected use cases are as expected
     */
    static List<String> check(final JsonNode expected, final JsonNode export) {
        final List<String> deviations = new ArrayList<>();
        final Map<String, JsonNode> views = views(export);
        for (final JsonNode useCase : expected.path("useCases")) {
            final String entry = useCase.path("entry").asText();
            final JsonNode view = views.get(entry);
            if (view == null) {
                deviations.add("no view of " + entry);
                continue;
            }
            final Map<String, String> aggregates = new TreeMap<>();
            view.path("aggregates").forEach(aggregate -> aggregates.put(simple(aggregate.path("aggregate").asText()),
                aggregate.path("access").asText()));
            useCase.path("reads").forEach(name -> {
                if (!aggregates.containsKey(name.asText())) {
                    deviations.add(entry + " does not reach " + name.asText());
                }
            });
            useCase.path("writes").forEach(name -> {
                if (!"WRITE".equals(aggregates.get(name.asText()))) {
                    deviations.add(entry + " does not write " + name.asText());
                }
            });
            final List<String> tables = new ArrayList<>();
            view.path("endpoints").forEach(endpoint -> {
                if ("TABLE".equals(endpoint.path("kind").asText())) {
                    tables.add(endpoint.path("name").asText().toLowerCase(java.util.Locale.ROOT));
                }
            });
            useCase.path("tables").forEach(table -> {
                if (!tables.contains(table.asText().toLowerCase(java.util.Locale.ROOT))) {
                    deviations.add(entry + " does not reach table " + table.asText());
                }
            });
        }
        return deviations;
    }

    /**
     * Returns the number of use case views in the export.
     *
     * @param export model export; a missing node without export
     * @return number of views
     */
    static int count(final JsonNode export) {
        return export.path("useCases").size();
    }

    private static Map<String, JsonNode> views(final JsonNode export) {
        final Map<String, JsonNode> views = new TreeMap<>();
        export.path("useCases").forEach(view -> views.put(simple(view.path("entry").asText()), view));
        return views;
    }

    private static String simple(final String qualified) {
        return qualified.substring(qualified.lastIndexOf('.') + 1);
    }
}
