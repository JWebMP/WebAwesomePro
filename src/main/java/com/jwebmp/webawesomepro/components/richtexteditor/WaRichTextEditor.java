package com.jwebmp.webawesomepro.components.richtexteditor;

import com.jwebmp.core.base.angular.client.annotations.references.NgImportModule;
import com.jwebmp.core.base.angular.client.annotations.references.NgImportReference;
import com.jwebmp.core.base.angular.client.services.interfaces.AnnotationUtils;
import com.jwebmp.core.base.interfaces.IComponentHierarchyBase;
import com.jwebmp.webawesome.components.Size;
import com.jwebmp.webawesome.components.WaElement;
import com.jwebmp.webawesome.components.WaTemplate;

/** Web Awesome Pro HTML or Markdown editor with Angular forms, toolbar commands, and async providers. */
@NgImportReference(value = "WaRichTextEditorDirective", reference = "angular-awesome")
@NgImportModule("WaRichTextEditorDirective")
public class WaRichTextEditor<J extends WaRichTextEditor<J>> extends WaElement<J> {
    public WaRichTextEditor() {
        super("wa-rich-text-editor");
    }

    public J setFormat(RichTextEditorFormat value) {
        return attribute("format", value);
    }

    public J setLabel(String value) {
        return attribute("label", value);
    }

    public J setHint(String value) {
        return attribute("hint", value);
    }

    public J setWithLabel(Boolean value) {
        return reflectedInput("with-label", "withLabel", value);
    }

    public J setWithHint(Boolean value) {
        return reflectedInput("with-hint", "withHint", value);
    }

    public J setPlaceholder(String value) {
        return attribute("placeholder", value);
    }

    public J setSize(Size value) {
        return attribute("size", value);
    }

    public J setAppearance(RichTextEditorAppearance value) {
        return attribute("appearance", value);
    }

    public J setDisabled(Boolean value) {
        return booleanAttribute("disabled", value);
    }

    public J setReadOnly(Boolean value) {
        return booleanAttribute("readonly", value);
    }

    public J setRequired(Boolean value) {
        return booleanAttribute("required", value);
    }

    public J setWithCount(Boolean value) {
        return reflectedInput("with-count", "withCount", value);
    }

    public J setToolbar(String value) {
        return attribute("toolbar", value);
    }

    public J setToolbarPlacement(RichTextEditorToolbarPlacement value) {
        return reflectedInput("toolbar-placement", "toolbarPlacement", value);
    }

    public J setIconLibrary(String value) {
        return reflectedInput("icon-library", "iconLibrary", value);
    }

    public J setDisabledFeatures(String value) {
        return reflectedInput("disabled-features", "disabledFeatures", value);
    }

    public J setHeadingLevels(String value) {
        return reflectedInput("heading-levels", "headingLevels", value);
    }

    public J setTextColors(String value) {
        return reflectedInput("text-colors", "textColors", value);
    }

    public J setHighlightColors(String value) {
        return reflectedInput("highlight-colors", "highlightColors", value);
    }

    public J setLinkTarget(String value) {
        return reflectedInput("link-target", "linkTarget", value);
    }

    public J setLinkRel(String value) {
        return reflectedInput("link-rel", "linkRel", value);
    }

    public J setWithoutSmartPunctuation(Boolean value) {
        return reflectedInput("without-smart-punctuation", "withoutSmartPunctuation", value);
    }

    public J setWithoutMarkdownShortcuts(Boolean value) {
        return reflectedInput("without-markdown-shortcuts", "withoutMarkdownShortcuts", value);
    }

    public J setWithoutAutolink(Boolean value) {
        return reflectedInput("without-autolink", "withoutAutolink", value);
    }

    public J setAutocapitalize(String value) {
        return attribute("autocapitalize", value);
    }

    public J setAutocorrect(String value) {
        return attribute("autocorrect", value);
    }

    public J setEnterkeyhint(String value) {
        return attribute("enterkeyhint", value);
    }

    public J setSpellcheck(Boolean value) {
        return attribute("spellcheck", value);
    }

    public J setInputmode(String value) {
        return attribute("inputmode", value);
    }

    public J setForm(String value) {
        return attribute("form", value);
    }

    public J addLabelSlot(IComponentHierarchyBase<?, ?> content) {
        return addSlot("label", content);
    }

    public J addHintSlot(IComponentHierarchyBase<?, ?> content) {
        return addSlot("hint", content);
    }

    public J addAction(IComponentHierarchyBase<?, ?> content) {
        return addSlot("actions", content);
    }

    public J setContentMinHeight(String value) {
        return styleInput("contentMinHeight", value);
    }

    public J setContentMaxHeight(String value) {
        return styleInput("contentMaxHeight", value);
    }

    public J setShowDuration(String value) {
        return styleInput("showDuration", value);
    }

    public J setHideDuration(String value) {
        return styleInput("hideDuration", value);
    }

    public J setShadowColor(String value) {
        return styleInput("shadowColor", value);
    }

    public J setShadowSize(String value) {
        return styleInput("shadowSize", value);
    }

    public J onInput(String expression) {
        return event("waInput", expression);
    }

    public J onChange(String expression) {
        return event("waChange", expression);
    }

    public J onFocus(String expression) {
        return event("waFocus", expression);
    }

    public J onBlur(String expression) {
        return event("waBlur", expression);
    }

    public J onSelectionChange(String expression) {
        return event("selectionChange", expression);
    }

    public J onInvalid(String expression) {
        return event("waInvalid", expression);
    }

    public J onSuggestionsError(String expression) {
        return event("waSuggestionsError", expression);
    }

    public J onValueChange(String expression) {
        return event("valueChange", expression);
    }

    public J bindValue(String expression) {
        return bindInput("value", expression);
    }

    public J bindDefaultValue(String expression) {
        return bindInput("defaultValue", expression);
    }

    public J bindMinLength(String expression) {
        return bindInput("minLength", expression);
    }

    public J bindMaxLength(String expression) {
        return bindInput("maxLength", expression);
    }

    public J bindTextColors(String expression) {
        return bindInput("textColors", expression);
    }

    public J bindHighlightColors(String expression) {
        return bindInput("highlightColors", expression);
    }

    public J bindImageProvider(String expression) {
        return bindInput("imageProvider", expression);
    }

    public J bindEmbedProvider(String expression) {
        return bindInput("embedProvider", expression);
    }

    public J bindSuggestions(String expression) {
        return bindInput("suggestions", expression);
    }

    public J bindValidationTarget(String expression) {
        return bindInput("validationTarget", expression);
    }

    /** Sets the live HTML or Markdown value. Use setDefaultValue for the native form reset value. */
    public J setValue(String value) {
        return bindValue(value == null ? null : WaTemplate.literal(value));
    }

    /** Sets the value restored by native form reset. An empty string specifies a blank reset value. */
    public J setDefaultValue(String value) {
        return bindDefaultValue(value == null ? null : WaTemplate.literal(value));
    }

    /** Validates plain text length through the editor, including in Angular forms. */
    public J setMinLength(Integer value) {
        return bindMinLength(value == null ? null : value.toString());
    }

    /** Validates plain text length through the editor, including in Angular forms. */
    public J setMaxLength(Integer value) {
        return bindMaxLength(value == null ? null : value.toString());
    }

    /** Uses the directive's ControlValueAccessor with a FormControl instance. */
    public J bindFormControl(String expression) {
        if (expression != null) {
            useFormsModule("ReactiveFormsModule");
        }
        return bindInput("formControl", expression);
    }

    /** Uses the directive's ControlValueAccessor with a named control in a form group. */
    public J setFormControlName(String name) {
        if (name != null) {
            useFormsModule("ReactiveFormsModule");
        }
        return attribute("formControlName", name);
    }

    /** Uses the directive's ControlValueAccessor with a template-driven model. */
    public J bindNgModel(String expression) {
        if (expression != null) {
            useFormsModule("FormsModule");
        }
        return attribute("[(ngModel)]", expression);
    }

    /** Binds both the live value input and its valueChange output. */
    public J bindTwoWayValue(String expression) {
        return attribute("[(value)]", expression);
    }

    private void useFormsModule(String module) {
        addConfiguration(AnnotationUtils.getNgImportReference(module, "@angular/forms"));
        addConfiguration(AnnotationUtils.getNgImportModule(module));
    }

    /** Returns an Angular expression that runs the named command and returns whether it applied. */
    public String runCommand(String name) {
        return WaTemplate.call(this, "runCommand", WaTemplate.literal(name));
    }

    /** Use an Angular object expression for command options. */
    public String runCommand(String name, String optionsExpression) {
        return WaTemplate.call(this, "runCommand", WaTemplate.literal(name), optionsExpression);
    }

    public String isActive(String name) {
        return WaTemplate.call(this, "isActive", WaTemplate.literal(name));
    }

    /** Returns an Angular expression with a literal argument. */
    public String insertHtml(String value) {
        return WaTemplate.call(this, "insertHtml", WaTemplate.literal(value));
    }

    /** Returns an Angular expression with a dynamic argument. */
    public String insertHtmlExpression(String expression) {
        return WaTemplate.call(this, "insertHtml", expression);
    }

    /** Returns an Angular expression with a literal argument. */
    public String insertText(String value) {
        return WaTemplate.call(this, "insertText", WaTemplate.literal(value));
    }

    /** Returns an Angular expression with a dynamic argument. */
    public String insertTextExpression(String expression) {
        return WaTemplate.call(this, "insertText", expression);
    }

    /** Returns an Angular expression with a literal argument. */
    public String setCustomValidity(String value) {
        return WaTemplate.call(this, "setCustomValidity", WaTemplate.literal(value));
    }

    /** Returns an Angular expression with a dynamic argument. */
    public String setCustomValidityExpression(String expression) {
        return WaTemplate.call(this, "setCustomValidity", expression);
    }

    public String deleteSelection() {
        return WaTemplate.call(this, "deleteSelection");
    }

    public String selectAll() {
        return WaTemplate.call(this, "selectAll");
    }

    public String undo() {
        return WaTemplate.call(this, "undo");
    }

    public String redo() {
        return WaTemplate.call(this, "redo");
    }

    public String getSelection() {
        return WaTemplate.call(this, "getSelection");
    }

    public String focus() {
        return WaTemplate.call(this, "focus");
    }

    public String blur() {
        return WaTemplate.call(this, "blur");
    }

    public String resetValidity() {
        return WaTemplate.call(this, "resetValidity");
    }

    public String focus(String optionsExpression) {
        return WaTemplate.call(this, "focus", optionsExpression);
    }

    public String formStateRestoreCallback(String stateExpression, String reasonExpression) {
        return WaTemplate.call(this, "formStateRestoreCallback", stateExpression, reasonExpression);
    }

    public String view() {
        return clientElement() + ".view";
    }

    public String textValue() {
        return clientElement() + ".textValue";
    }

    public String selectedText() {
        return clientElement() + ".selectedText";
    }

    public String canUndo() {
        return clientElement() + ".canUndo";
    }

    public String canRedo() {
        return clientElement() + ".canRedo";
    }

    public String dirty() {
        return clientElement() + ".dirty";
    }

    public String checkValidity() { return WaTemplate.call(this, "checkValidity"); }
    public String reportValidity() { return WaTemplate.call(this, "reportValidity"); }
    public String validationMessage() { return clientElement() + ".validationMessage"; }
    public String validity() { return clientElement() + ".validity"; }
    public String runCommandWithOptions(String command, EditorTypes.Options options) {
        return runCommand(command, options.expression());
    }

    /** The selected dropdown item is available as $event.detail.item on the native event. */
    public J addTableAction(com.jwebmp.webawesome.components.button.WaDropdownItem<?> action) {
        return addSlot("table-actions", action);
    }

    public J onTableSelect(String handler) { return event("waSelect", handler); }

    public String insertTable(int rows, int columns) {
        return runCommandWithOptions("table", new EditorTypes.Options().rows(rows).columns(columns));
    }

    public String selectTableRow() { return runCommand("table-select-row"); }
    public String selectTableColumn() { return runCommand("table-select-column"); }
    public String resetTableColumnWidths() { return runCommand("table-reset-column-widths"); }
}
