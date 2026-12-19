package com.jwebmp.webawesomepro.components.toast;

import com.jwebmp.core.base.angular.client.annotations.references.NgImportModule;
import com.jwebmp.core.base.angular.client.annotations.references.NgImportReference;
import com.jwebmp.core.base.interfaces.IComponentHierarchyBase;
import com.jwebmp.webawesome.components.WaElement;
import com.jwebmp.webawesome.components.Size;
import com.jwebmp.webawesome.components.Variant;
import com.jwebmp.webawesome.components.WaTemplate;

/** Declarative Pro {@code wa-toast-item} element. */
@NgImportReference(value = "WaToastItemDirective", reference = "angular-awesome")
@NgImportModule("WaToastItemDirective")
public class WaToastItemElement<J extends WaToastItemElement<J>> extends WaElement<J> {
    public WaToastItemElement() {
        super("wa-toast-item");
    }

    public J setVariant(Variant value) { return attribute("variant", value); }
    public J setSize(Size value) { return attribute("size", value); }
    public J setDuration(Integer milliseconds) { return attribute("duration", milliseconds); }
    public J setPadding(String value) { return styleInput("padding", value); }
    public J addIcon(IComponentHierarchyBase<?, ?> icon) {
        booleanAttribute("with-icon", true);
        bindInput("withIcon", "true");
        return addSlot("icon", icon);
    }
    public J onShow(String handler) { return event("waShow", handler); }
    public J onAfterShow(String handler) { return event("waAfterShow", handler); }
    public J onHide(String handler) { return event("waHide", handler); }
    public J onAfterHide(String handler) { return event("waAfterHide", handler); }
    public String startTimer() { return WaTemplate.call(this, "startTimer"); }
    public String stopTimer() { return WaTemplate.call(this, "stopTimer"); }
    public String hide() { return WaTemplate.call(this, "hide"); }
    public String timeLeft() { return clientElement() + ".timeLeft"; }
}
