package com.jwebmp.webawesomepro.components.richtexteditor;

import com.jwebmp.core.base.angular.client.annotations.angular.NgComponent;
import com.jwebmp.core.base.angular.client.annotations.references.NgImportReference;
import com.jwebmp.core.base.angular.client.services.interfaces.AnnotationUtils;
import com.jwebmp.core.base.angular.client.services.interfaces.INgComponent;
import com.jwebmp.core.base.angular.implementations.configurations.ConfigureImportReferences;
import com.jwebmp.core.base.html.DivSimple;
import com.jwebmp.webawesome.components.codehighlighter.WaCodeHighlighter;
import com.jwebmp.webawesome.components.counter.CounterUnit;
import com.jwebmp.webawesome.components.counter.WaCounter;
import com.jwebmp.webawesome.components.dialog.WaDialog;
import com.jwebmp.webawesome.components.drawer.WaDrawer;
import com.jwebmp.webawesome.components.lightbox.WaLightbox;
import com.jwebmp.webawesome.components.lightbox.WaLightboxItem;
import com.jwebmp.webawesome.components.numberticker.WaNumberTicker;
import com.jwebmp.webawesome.components.page.WaPage;
import com.jwebmp.webawesome.components.popover.WaPopover;
import com.jwebmp.webawesome.components.textarea.WaTextArea;
import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class WebAwesomeAngularFixtureTest {
    @Test
    void generatesCompilableAngularImportsAndBindings() throws IOException {
        var component = new FixtureComponent();
        new ConfigureImportReferences().onComponentConfigured(null, component);
        var ts = component.renderClassTs().toString();
        var html = component.toString(true);
        for (String directive : List.of(
                "WaCodeHighlighterDirective",
                "WaCounterDirective",
                "WaLightboxDirective",
                "WaLightboxItemDirective",
                "WaNumberTickerDirective",
                "WaRichTextEditorDirective",
                "FormsModule",
                "ReactiveFormsModule")) {
            assertTrue(ts.contains(directive), ts);
        }
        assertTrue(html.contains("[formControl]=\"control\""), html);
        assertTrue(html.contains("formControlName=\"body\""), html);
        assertTrue(html.contains("[(ngModel)]=\"draft\""), html);
        assertTrue(html.contains("[(value)]=\"draft\""), html);
        assertTrue(html.contains(".next()") && html.contains(".restart()") && html.contains(".runCommand("), html);

        // Reuse the exact generated sources in the Angular compilation and browser smoke test.
        var fixtureDirectory = System.getProperty("webawesome.angularFixtureDirectory");
        if (fixtureDirectory != null) {
            var output = Files.createDirectories(Path.of(fixtureDirectory));
            String filename = AnnotationUtils.getTsFilename(FixtureComponent.class);
            Files.writeString(output.resolve(filename + ".ts"), ts);
            Files.writeString(output.resolve(filename + ".html"), html);
            Files.writeString(output.resolve(filename + ".scss"), "");
        }
    }

    @NgComponent("app-wa-fixture")
    @NgImportReference(value = "FormControl", reference = "@angular/forms")
    @NgImportReference(value = "FormGroup", reference = "@angular/forms")
    @NgImportReference(value = "WaLightboxHideDetail", reference = "angular-awesome")
    @NgImportReference(value = "WaLightboxItemChangeDetail", reference = "angular-awesome")
    public static class FixtureComponent extends DivSimple<FixtureComponent> implements INgComponent<FixtureComponent> {
        public FixtureComponent() {
            add(new WaCodeHighlighter<>()
                    .setID("source")
                    .setLanguage("html")
                    .setCode("<b title=\"quote\">Tom's & {{text}}</b>\n\\")
                    .setKeywordColor("rebeccapurple")
                    .onLoad("codeLoaded = true"));
            add(new WaCounter<>()
                    .setID("counter")
                    .setDuration(850)
                    .setLargestUnit(CounterUnit.Seconds)
                    .bindValueFormatter("unitFormatter")
                    .addFinished(new DivSimple<>("Finished"))
                    .onFinish("counterFinished = true"));
            add(new WaCounter<>().setID("date-counter").bindDate("date").setPaused(true));

            var gallery = new WaLightbox<>()
                    .setID("gallery")
                    .setWithThumbnails(true)
                    .setLoop(true)
                    .onShow("beforeShow($event)")
                    .onHide("beforeHide($event)")
                    .onItemChange("onItemChange($event)");
            for (int index = 0; index < 2; index++) {
                var item = new WaLightboxItem<>()
                        .setID("item-" + index)
                        .setSrc("/sample.svg")
                        .setWidth(1600)
                        .setHeight(1200);
                item.add(new DivSimple<>("Open image " + index));
                gallery.add(item);
            }
            var actions = new DivSimple<>();
            actions.add(button("next", gallery.next()))
                    .add(button("previous", gallery.previous()))
                    .add(button("zoom-in", gallery.zoomIn()))
                    .add(button("zoom-out", gallery.zoomOut()));
            gallery.addAction(actions);
            add(gallery);

            var ticker = new WaNumberTicker<>()
                    .setID("ticker")
                    .setValue(24)
                    .setStartValue(2)
                    .setDuration(250)
                    .setEager(true)
                    .bindValueFormatter("numberFormatter")
                    .onFinish("tickerFinishes = tickerFinishes + 1");
            add(ticker).add(button("restart", ticker.restart()));

            add(button("trigger", null).addAttribute("#trigger", ""));
            var popover =
                    new WaPopover<>().setID("popover").setForElement("trigger").bindAnchor("anchor");
            popover.add(new DivSimple<>("Popover content"));
            add(popover);
            add(button("element-anchor", "anchor = trigger"));
            add(button("virtual-anchor", "anchor = virtualAnchor"));
            add(button("show-popover", popover.showExpression()));
            add(button("hide-popover", popover.hideExpression()));
            add(button("reposition-popover", popover.repositionExpression()));

            var textarea = new WaTextArea<>().setID("textarea").setRows(2);
            add(textarea).add(button("scroll", textarea.scrollPosition("{ top: 20, left: 10 }")));
            add(button("read-offsets", "offsets = " + textarea.scrollPosition()));
            add(new WaDialog<>("Dialog").setID("dialog").setBackdropColor("red"));
            add(new WaDrawer<>().setID("drawer").bindBackdropColor("backdrop"));
            add(new WaPage<>().setID("page").bindDisableSticky("stickySections"));
            add(button("clear-sticky", "stickySections = null"));

            // Keep the editor templates type-checked even when the licensed runtime is unavailable.
            var editors = new DivSimple<>().setTag("ng-template");
            var editor = new WaRichTextEditor<>()
                    .setID("editor")
                    .setFormat(RichTextEditorFormat.Markdown)
                    .bindTwoWayValue("draft")
                    .setDefaultValue("**Reset**")
                    .setMinLength(4)
                    .setRequired(true)
                    .bindTextColors("swatches")
                    .bindImageProvider("imageProvider")
                    .bindEmbedProvider("embedProvider")
                    .bindSuggestions("suggestions")
                    .onSuggestionsError("suggestionError = $event.detail.request.query");
            editors.add(editor).add(button("heading", editor.runCommand("heading", "{ level: 2 }")));
            editors.add(new WaRichTextEditor<>()
                    .setID("reactive-editor")
                    .bindFormControl("control")
                    .setMinLength(3));
            editors.add(new WaRichTextEditor<>()
                    .setID("model-editor")
                    .setName("draft")
                    .bindNgModel("draft"));
            var form = new DivSimple<>().setTag("form").addAttribute("[formGroup]", "form");
            form.add(new WaRichTextEditor<>().setFormControlName("body"));
            editors.add(form);
            add(editors);
        }

        private static DivSimple<?> button(String id, String expression) {
            var button = new DivSimple<>(id).setTag("button").setID(id);
            if (expression != null) {
                button.addAttribute("(click)", expression);
            }
            return button;
        }

        @Override
        public List<String> fields() {
            return List.of("""
                    codeLoaded = false;
                    counterFinished = false;
                    tickerFinishes = 0;
                    cancelShow = false;
                    cancelHide = false;
                    lastHideSource?: Element;
                    lastIndex = -1;
                    date = new Date('2035-03-02T12:00:00Z');
                    unitFormatter = (value: number) => String(value).padStart(2, '0');
                    numberFormatter = (value: number) => 'N=' + Math.round(value);
                    anchor: Element | { getBoundingClientRect(): DOMRect } | null = null;
                    virtualAnchor = { getBoundingClientRect: () => new DOMRect(300, 200, 0, 0) };
                    offsets?: { top: number; left: number };
                    backdrop = 'green';
                    stickySections: string | null = 'banner';
                    draft = '**Hello**';
                    control = new FormControl('<p>Angular</p>');
                    form = new FormGroup({body: new FormControl('')});
                    swatches = [{color: 'red', label: 'Red'}];
                    imageProvider = async (file?: File) => file ? {src: '/sample.svg', alt: file.name} : null;
                    embedProvider = async (input: string) => ({src: input, title: 'Video'});
                    suggestions = [{trigger: '@', dataSource: ({query}: {query: string}) => [{label: query}]}];
                    suggestionError = '';
                    """);
        }

        @Override
        public List<String> methods() {
            return List.of("""
                    beforeShow(event: Event) { if (this.cancelShow) event.preventDefault(); }
                    beforeHide(event: Event & {detail: WaLightboxHideDetail}) {
                      this.lastHideSource = event.detail.source;
                      if (this.cancelHide) event.preventDefault();
                    }
                    onItemChange(event: Event & {detail: WaLightboxItemChangeDetail}) { this.lastIndex = event.detail.index; }
                    """);
        }
    }
}
