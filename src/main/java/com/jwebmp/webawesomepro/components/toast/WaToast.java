package com.jwebmp.webawesomepro.components.toast;

import com.jwebmp.core.base.angular.client.annotations.references.NgImportModule;
import com.jwebmp.core.base.angular.client.annotations.references.NgImportReference;
import com.jwebmp.webawesome.components.WaElement;
import com.jwebmp.webawesome.components.WaTemplate;

/** Declarative Pro {@code wa-toast} element. */
@NgImportReference(value = "WaToastDirective", reference = "angular-awesome")
@NgImportModule("WaToastDirective")
public class WaToast<J extends WaToast<J>> extends WaElement<J> {
    public WaToast() {
        super("wa-toast");
    }

    public enum Placement { TopStart, TopCenter, TopEnd, BottomStart, BottomCenter, BottomEnd }

    public J setPlacement(Placement value) {
        return attribute("placement", value == null ? null :
                value.name().replaceAll("([a-z])([A-Z])", "$1-$2").toLowerCase(java.util.Locale.ROOT));
    }

    public J setGap(String value) { return customProperty("--gap", value); }
    public J setWidth(String value) { return customProperty("--width", value); }

    /** Returns a Promise for the created item. Messages are plain text by default. */
    public String create(String message) { return WaTemplate.call(this, "create", WaTemplate.literal(message)); }
}
