package com.jwebmp.webawesomepro.components.richtexteditor;

import com.jwebmp.webawesome.components.WaTemplate;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.stream.Collectors;

/** Data exchanged with Angular providers. AbortSignal and Error remain browser objects. */
public final class EditorTypes {
    private EditorTypes() {}

    public record Swatch(String color, String label) {}
    public record Image(String src, String alt) {}
    public record Embed(String src, String title, Integer width, Integer height) {}
    public record SuggestionRequest(String trigger, String query) {}
    public record SuggestionItem(String label, String value, String description) {}
    public record SuggestionsError(String error, SuggestionRequest request) {}
    public record Selection(int from, int to, boolean empty) {}

    /** Omitted fields retain native defaults. Explicit null clears nullable fields. */
    public static final class Options {
        private final Map<String, String> entries = new LinkedHashMap<>();

        private Options put(String name, Object value) {
            entries.put(name, value instanceof String text ? WaTemplate.literal(text) : String.valueOf(value));
            return this;
        }
        public Options level(int value) { return put("level", value); }
        public Options width(int value) { return put("width", value); }
        public Options height(int value) { return put("height", value); }
        public Options rows(int value) { return put("rows", value); }
        public Options columns(int value) { return put("columns", value); }
        public Options align(String value) { return put("align", value); }
        public Options href(String value) { return put("href", value); }
        public Options target(String value) { return put("target", value); }
        public Options rel(String value) { return put("rel", value); }
        public Options src(String value) { return put("src", value); }
        public Options alt(String value) { return put("alt", value); }
        public Options title(String value) { return put("title", value); }
        public Options caption(String value) { return put("caption", value); }
        public Options color(String value) { return put("color", value); }
        public Options highlight(String value) { return put("highlight", value); }
        public Options caption(boolean value) { return put("caption", value); }
        public Options highlight(boolean value) { return put("highlight", value); }

        public String expression() {
            return entries.entrySet().stream().map(e -> e.getKey() + ": " + e.getValue())
                    .collect(Collectors.joining(", ", "{ ", " }"));
        }
    }

    public record TableSelect<T>(T item) {}
}
