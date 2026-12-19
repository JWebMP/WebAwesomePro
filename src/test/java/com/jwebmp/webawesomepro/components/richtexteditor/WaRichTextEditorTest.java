package com.jwebmp.webawesomepro.components.richtexteditor;

import com.jwebmp.core.Page;
import com.jwebmp.core.base.angular.client.annotations.typescript.TsDependency;
import com.jwebmp.core.base.html.DivSimple;
import com.jwebmp.webawesome.components.Size;
import com.jwebmp.webawesomepro.WebAwesomeProPageConfigurator;
import com.jwebmp.webawesomepro.implementations.WebAwesomeProNpmrcConfigurator;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class WaRichTextEditorTest {
    @Test
    void rendersEditorPropertiesSlotsEventsAndCommands() {
        var editor = new WaRichTextEditor<>()
                .setID("editor")
                .setFormat(RichTextEditorFormat.Markdown)
                .setSize(Size.M)
                .setToolbar("")
                .setWithLabel(true)
                .addLabelSlot(new DivSimple<>("Notes"))
                .setWithHint(true)
                .addHintSlot(new DivSimple<>("Write in Markdown"))
                .addAction(new DivSimple<>("Publish"))
                .setDefaultValue("**Reset**")
                .bindValue("draft")
                .setMaxLength(42)
                .setSpellcheck(false)
                .bindTextColors("swatches")
                .bindHighlightColors("highlights")
                .bindImageProvider("upload")
                .bindEmbedProvider("resolve")
                .bindSuggestions("sources")
                .bindValidationTarget("target")
                .onSuggestionsError("report($event.detail.error, $event.detail.request.query)")
                .onSelectionChange("selection($event)")
                .setContentMinHeight("12em");

        assertTrue(editor.runCommand("heading", "{level: 2}").endsWith(".runCommand('heading', {level: 2})"));
        assertTrue(editor.getSelection().endsWith(".getSelection()"));
        assertTrue(editor.formStateRestoreCallback("state", "'restore'")
                .endsWith(".formStateRestoreCallback(state, 'restore')"));
        String html = editor.toString(true);
        assertTrue(html.contains("<wa-rich-text-editor") && html.contains("format=\"markdown\""), html);
        assertTrue(html.contains("size=\"m\"") && html.contains(" toolbar"), html);
        assertTrue(
                html.contains("slot=\"label\"") && html.contains("slot=\"hint\"") && html.contains("slot=\"actions\""),
                html);
        assertTrue(html.contains("[value]=\"draft\"") && html.contains("[defaultValue]=\"&#39;**Reset**&#39;\""), html);
        assertTrue(html.contains("[maxLength]=\"42\"") && html.contains("spellcheck=\"false\""), html);
        assertTrue(
                html.contains("[textColors]=\"swatches\"") && html.contains("[highlightColors]=\"highlights\""), html);
        assertTrue(html.contains("[imageProvider]=\"upload\"") && html.contains("[embedProvider]=\"resolve\""), html);
        assertTrue(html.contains("[suggestions]=\"sources\"") && html.contains("[validationTarget]=\"target\""), html);
        assertTrue(html.contains("(waSuggestionsError)") && html.contains("(selectionChange)"), html);
        assertTrue(html.contains("--content-min-height:12em"), html);

        html = editor.setDefaultValue(null)
                .setWithLabel(false)
                .setMaxLength(null)
                .bindValue(null)
                .bindTextColors(null)
                .setContentMinHeight(null)
                .toString(true);
        assertFalse(
                html.contains("[defaultValue]")
                        || html.contains("[value]")
                        || html.contains("with-label")
                        || html.contains("[maxLength]")
                        || html.contains("[textColors]")
                        || html.contains("--content-min-height"),
                html);
    }

    @Test
    void resolvesLicensedNpmRegistryAndVersionOnlyInNpmMode() {
        var configurator = new WebAwesomeProPageConfigurator();
        var registry = new WebAwesomeProNpmrcConfigurator();
        boolean previous = WebAwesomeProPageConfigurator.isUseNpm();
        String previousToken = WebAwesomeProPageConfigurator.getNpmToken();
        try {
            WebAwesomeProPageConfigurator.setUseNpm(false);
            var plain = configurator.configureAngular(new Page<>());
            assertTrue(
                    plain.getBody().getConfigurations(TsDependency.class, false).isEmpty());
            assertTrue(registry.lines().isEmpty());

            WebAwesomeProPageConfigurator.setUseNpm(true);
            WebAwesomeProPageConfigurator.setNpmToken("");
            var npm = configurator.configureAngular(new Page<>());
            var dependencies = npm.getBody().getConfigurations(TsDependency.class, false);
            assertTrue(dependencies.stream()
                    .anyMatch(dep -> dep.value().equals("@web.awesome.me/webawesome-pro")
                            && dep.version().equals("3.16.0")));
            assertTrue(registry.lines()
                    .contains("@web.awesome.me:registry=https://npm.cloudsmith.io/fortawesome/webawesome-pro/"));
            assertTrue(registry.lines()
                    .contains("//npm.cloudsmith.io/fortawesome/webawesome-pro/:_authToken=${WEBAWESOME_NPM_TOKEN}"));
        } finally {
            WebAwesomeProPageConfigurator.setUseNpm(previous);
            WebAwesomeProPageConfigurator.setNpmToken(previousToken);
        }
    }

    @Test
    void commandOptionsAreExpressions() {
        var editor = new WaRichTextEditor<>();
        var command = editor.runCommandWithOptions("image", new EditorTypes.Options()
                .src("/img.png").alt("Tom's").width(400).caption(true));
        assertTrue(command.contains("width: 400") && command.contains("caption: true"), command);
        assertFalse(command.contains("Tom's"));
        assertTrue(editor.reportValidity().endsWith(".reportValidity()"));
    }

    @Test void tableActionsAndCommands() {
        var editor = new WaRichTextEditor<>().addTableAction(
                new com.jwebmp.webawesome.components.button.WaDropdownItem<>("Review"))
                .onTableSelect("select($event)");
        assertTrue(editor.insertTable(2, 3).contains("rows: 2, columns: 3"));
        assertTrue(editor.selectTableColumn().contains("table-select-column"));
        assertTrue(editor.selectTableRow().contains("table-select-row"));
        assertTrue(editor.resetTableColumnWidths().contains("table-reset-column-widths"));
        assertTrue(editor.toString(true).contains("slot=\"table-actions\""));
        assertTrue(editor.toString(true).contains("(waSelect)"));
    }
}
