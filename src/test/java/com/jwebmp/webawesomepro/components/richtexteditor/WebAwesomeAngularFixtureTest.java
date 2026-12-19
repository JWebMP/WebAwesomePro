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
                "WaAmbianceDirective",
                "WaTimelineDirective",
                "WaTimelineItemDirective",
                "WaToastDirective",
                "WaToastItemDirective",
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
    @NgImportReference(value = "signal", reference = "@angular/core")
    @NgImportReference(value = "FormControl", reference = "@angular/forms")
    @NgImportReference(value = "FormGroup", reference = "@angular/forms")
    @NgImportReference(value = "WaLightboxHideDetail", reference = "angular-awesome")
    @NgImportReference(value = "WaLightboxItemChangeDetail", reference = "angular-awesome")
    public static class FixtureComponent extends DivSimple<FixtureComponent> implements INgComponent<FixtureComponent> {
        public FixtureComponent() {
            // Angular checks this entire template even though these unconfigured examples stay inert.
            var catalogue = new DivSimple<>().setTag("ng-template");
            catalogue.add(new com.jwebmp.webawesome.components.accordion.WaAccordion<>());
            catalogue.add(new com.jwebmp.webawesome.components.accordion.WaAccordionItem<>());
            catalogue.add(new com.jwebmp.webawesome.components.ambiance.WaAmbiance<>());
            catalogue.add(new com.jwebmp.webawesome.components.animatedimage.WaAnimatedImage<>());
            catalogue.add(new com.jwebmp.webawesome.components.animation.WaAnimation<>());
            catalogue.add(new com.jwebmp.webawesome.components.avatar.WaAvatar<>());
            catalogue.add(new com.jwebmp.webawesome.components.badge.WaBadge<>());
            catalogue.add(new com.jwebmp.webawesomepro.components.chart.WaBarChart<>());
            catalogue.add(new com.jwebmp.webawesome.components.breadcrumb.WaBreadcrumbs<>());
            catalogue.add(new com.jwebmp.webawesome.components.breadcrumb.WaBreadcrumbItem<>());
            catalogue.add(new com.jwebmp.webawesomepro.components.chart.WaBubbleChart<>());
            catalogue.add(new com.jwebmp.webawesome.components.button.WaButton<>());
            catalogue.add(new com.jwebmp.webawesome.components.button.WaButtonGroup<>());
            catalogue.add(new com.jwebmp.webawesome.components.callout.WaCallout<>());
            catalogue.add(new com.jwebmp.webawesome.components.card.WaCard<>());
            catalogue.add(new com.jwebmp.webawesome.components.carousel.WaCarousel<>());
            catalogue.add(new com.jwebmp.webawesome.components.carousel.WaCarouselItem<>());
            catalogue.add(new com.jwebmp.webawesomepro.components.chart.WaChart<>());
            catalogue.add(new com.jwebmp.webawesome.components.checkbox.WaCheckbox<>());
            catalogue.add(new com.jwebmp.webawesome.components.checkbox.WaCheckboxGroup<>());
            catalogue.add(new com.jwebmp.webawesome.components.codehighlighter.WaCodeHighlighter<>());
            catalogue.add(new com.jwebmp.webawesome.components.colorpicker.WaColorPicker<>());
            catalogue.add(new com.jwebmp.webawesomepro.components.combobox.WaCombobox<>());
            catalogue.add(new com.jwebmp.webawesome.components.comparison.WaComparison<>());
            catalogue.add(new com.jwebmp.webawesome.components.copybutton.WaCopyButton<>());
            catalogue.add(new com.jwebmp.webawesome.components.counter.WaCounter<>());
            catalogue.add(new com.jwebmp.webawesomepro.components.datagrid.WaDataGrid<>());
            catalogue.add(new com.jwebmp.webawesomepro.components.dateinput.WaDateInput<>());
            catalogue.add(new com.jwebmp.webawesomepro.components.datepicker.WaDatePicker<>());
            catalogue.add(new com.jwebmp.webawesome.components.details.WaDetails<>());
            catalogue.add(new com.jwebmp.webawesome.components.dialog.WaDialog<>("catalogue-dialog"));
            catalogue.add(new com.jwebmp.webawesome.components.divider.WaDivider<>());
            catalogue.add(new com.jwebmp.webawesomepro.components.chart.WaDoughnutChart<>());
            catalogue.add(new com.jwebmp.webawesome.components.drawer.WaDrawer<>());
            catalogue.add(new com.jwebmp.webawesome.components.button.WaDropDown<>());
            catalogue.add(new com.jwebmp.webawesome.components.button.WaDropdownItem<>());
            catalogue.add(new com.jwebmp.webawesomepro.components.fileinput.WaFileInput<>());
            catalogue.add(new com.jwebmp.webawesome.components.formatbytes.WaFormatBytes<>());
            catalogue.add(new com.jwebmp.webawesome.components.formatdate.WaFormatDate<>());
            catalogue.add(new com.jwebmp.webawesome.components.formatnumber.WaFormatNumber<>());
            catalogue.add(new com.jwebmp.webawesome.components.icon.WaIcon<>());
            catalogue.add(new com.jwebmp.webawesome.components.include.WaInclude<>());
            catalogue.add(new com.jwebmp.webawesome.components.input.WaInput<>());
            catalogue.add(new com.jwebmp.webawesome.components.observer.WaIntersectionObserver<>());
            catalogue.add(new com.jwebmp.webawesome.components.knowndate.WaKnownDate<>());
            catalogue.add(new com.jwebmp.webawesome.components.lightbox.WaLightbox<>());
            catalogue.add(new com.jwebmp.webawesome.components.lightbox.WaLightboxItem<>());
            catalogue.add(new com.jwebmp.webawesomepro.components.chart.WaLineChart<>());
            catalogue.add(new com.jwebmp.webawesome.components.markdown.WaMarkdown<>());
            catalogue.add(new com.jwebmp.webawesome.components.observer.WaMutationObserver<>());
            catalogue.add(new com.jwebmp.webawesome.components.numberinput.WaNumberInput<>());
            catalogue.add(new com.jwebmp.webawesome.components.numberticker.WaNumberTicker<>());
            catalogue.add(new com.jwebmp.webawesome.components.select.WaSelectOption<>());
            catalogue.add(new com.jwebmp.webawesome.components.otpinput.WaOtpInput<>());
            catalogue.add(new com.jwebmp.webawesome.components.page.WaPage<>());
            catalogue.add(new com.jwebmp.webawesome.components.pagination.WaPagination<>());
            catalogue.add(new com.jwebmp.webawesomepro.components.chart.WaPieChart<>());
            catalogue.add(new com.jwebmp.webawesomepro.components.chart.WaPolarAreaChart<>());
            catalogue.add(new com.jwebmp.webawesome.components.popover.WaPopover<>());
            catalogue.add(new com.jwebmp.webawesome.components.popup.WaPopup<>());
            catalogue.add(new com.jwebmp.webawesome.components.progressbar.WaProgressBar<>());
            catalogue.add(new com.jwebmp.webawesome.components.progressring.WaProgressRing<>());
            catalogue.add(new com.jwebmp.webawesome.components.qrcode.WaQRCode<>());
            catalogue.add(new com.jwebmp.webawesomepro.components.chart.WaRadarChart<>());
            catalogue.add(new com.jwebmp.webawesome.components.radio.WaRadio<>());
            catalogue.add(new com.jwebmp.webawesome.components.radio.WaRadioGroup<>());
            catalogue.add(new com.jwebmp.webawesome.components.randomcontent.WaRandomContent<>());
            catalogue.add(new com.jwebmp.webawesome.components.rating.WaRating<>());
            catalogue.add(new com.jwebmp.webawesome.components.relativetime.WaRelativeTime<>());
            catalogue.add(new com.jwebmp.webawesome.components.observer.WaResizeObserver<>());
            catalogue.add(new com.jwebmp.webawesomepro.components.richtexteditor.WaRichTextEditor<>());
            catalogue.add(new com.jwebmp.webawesomepro.components.chart.WaScatterChart<>());
            catalogue.add(new com.jwebmp.webawesome.components.scroller.WaScroller<>());
            catalogue.add(new com.jwebmp.webawesome.components.select.WaSelect<>());
            catalogue.add(new com.jwebmp.webawesome.components.skeleton.WaSkeleton<>());
            catalogue.add(new com.jwebmp.webawesome.components.range.WaRange<>());
            catalogue.add(new com.jwebmp.webawesomepro.components.chart.WaSparkline<>());
            catalogue.add(new com.jwebmp.webawesome.components.spinner.WaSpinner<>());
            catalogue.add(new com.jwebmp.webawesome.components.splitpanel.WaSplitPanel<>());
            catalogue.add(new com.jwebmp.webawesome.components.step.WaStep<>());
            catalogue.add(new com.jwebmp.webawesome.components.stepper.WaStepper<>());
            catalogue.add(new com.jwebmp.webawesome.components.waswitch.WaSwitch<>());
            catalogue.add(new com.jwebmp.webawesome.components.tabgroup.WaTab<>());
            catalogue.add(new com.jwebmp.webawesome.components.tabgroup.WaTabGroup<>());
            catalogue.add(new com.jwebmp.webawesome.components.tabgroup.WaTabPanel<>());
            catalogue.add(new com.jwebmp.webawesome.components.tag.WaTag<>());
            catalogue.add(new com.jwebmp.webawesome.components.taginput.WaTagInput<>());
            catalogue.add(new com.jwebmp.webawesome.components.textarea.WaTextArea<>());
            catalogue.add(new com.jwebmp.webawesome.components.timeinput.WaTimeInput<>());
            catalogue.add(new com.jwebmp.webawesome.components.timeline.WaTimeline<>());
            catalogue.add(new com.jwebmp.webawesome.components.timeline.WaTimelineItem<>());
            catalogue.add(new com.jwebmp.webawesomepro.components.toast.WaToast<>());
            catalogue.add(new com.jwebmp.webawesomepro.components.toast.WaToastItemElement<>());
            catalogue.add(new com.jwebmp.webawesome.components.tooltip.WaTooltip<>());
            catalogue.add(new com.jwebmp.webawesome.components.tree.WaTree<>());
            catalogue.add(new com.jwebmp.webawesome.components.tree.WaTreeItem<>());
            catalogue.add(new com.jwebmp.webawesomepro.components.video.WaVideo<>().setAspectRatio("4 / 3"));
            catalogue.add(new com.jwebmp.webawesomepro.components.video.WaVideoPlaylist<>());
            catalogue.add(new com.jwebmp.webawesome.components.zoom.WaZoomableFrame<>());
            catalogue.add(new com.jwebmp.webawesome.components.tooltip.WaTooltip<>()
                    .bindForId("null").bindHideDelay("100").bindShowDelay("150"));
            catalogue.add(new WaTextArea<>().bindValue("draft").onInput("codeLoaded = true"));
            catalogue.add(new WaRichTextEditor<>().bindTwoWayValue("signalDraft"));
            add(catalogue);

            var ambiance = new com.jwebmp.webawesome.components.ambiance.WaAmbiance<>().setID("palette")
                    .onLoad("paletteReady = true");
            ambiance.addSource(new com.jwebmp.core.base.html.Image<>("/sample.svg"));
            add(ambiance);
            var timeline = new com.jwebmp.webawesome.components.timeline.WaTimeline<>().setID("history")
                    .setLabel("History").setMarkerPlacement(com.jwebmp.webawesome.components.timeline.WaTimeline.MarkerPlacement.Alternate);
            for (int i = 0; i < 3; i++) {
                timeline.addItem(new com.jwebmp.webawesome.components.timeline.WaTimelineItem<>()
                        .addOpposite(new DivSimple<>("Day " + i)).add(new DivSimple<>("Step " + i)));
            }
            add(timeline);
            add(new com.jwebmp.webawesome.components.qrcode.WaQRCode<>().setID("qr")
                    .setValue("Test").setImage("/sample.svg").setImageBackground("white").setImageCoverage(0.3));
            add(new com.jwebmp.webawesome.components.include.WaInclude<>("/part.html#one").setID("partial"));
            add(new com.jwebmp.webawesome.components.include.WaInclude<>("/part.html#one").setID("whole").setWithoutFragment(true));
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
                    .bindTwoWayOpen("galleryOpen").bindTwoWayIndex("galleryIndex")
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
            add(button("show-popover", "$event.stopPropagation(); " + popover.showExpression()));
            add(button("hide-popover", popover.hideExpression()));
            add(button("reposition-popover", popover.repositionExpression()));

            var textarea = new WaTextArea<>().setID("textarea").setRows(2);
            add(textarea).add(button("scroll", textarea.scrollPosition("{ top: 20, left: 10 }")));
            add(button("read-offsets", "offsets = " + textarea.scrollPosition()));
            add(new WaDialog<>("Dialog").setID("dialog").setBackdropColor("red")
                    .bindTwoWayOpen("dialogOpen")
                    .addLazyContent(new DivSimple<>().add(new WaDialog<>("Nested").setID("nested"))
                            .add(new WaRichTextEditor<>().setID("lazy-editor").bindTwoWayValue("signalDraft").onInput("lazyEdits = lazyEdits + 1"))));
            add(new WaDrawer<>().setID("drawer").bindBackdropColor("backdrop")
                    .bindTwoWayOpen("drawerOpen").onAfterHide("drawerCloses = drawerCloses + 1")
                    .add(new WaDialog<>("drawer-child")));
            add(new WaPage<>().setID("page").bindDisableSticky("stickySections"));
            add(button("clear-sticky", "stickySections = null"));

            var editors = new DivSimple<>();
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
            editors.add(editor).add(button("heading", editor.runCommandWithOptions("heading", new EditorTypes.Options().level(2))));
            editors.add(new WaRichTextEditor<>()
                    .setID("reactive-editor")
                    .addTableAction(new com.jwebmp.webawesome.components.button.WaDropdownItem<>("Review").setValue("review"))
                    .onTableSelect("tableAction = $any($event).detail.item.value")
                    .bindFormControl("control")
                    .setMinLength(3));
            editors.add(new WaRichTextEditor<>()
                    .setID("model-editor")
                    .setName("draft")
                    .bindNgModel("draft"));
            var form = new DivSimple<>().setTag("form").addAttribute("[formGroup]", "form");
            form.add(new WaRichTextEditor<>().setFormControlName("body"));
            editors.add(form);
            var nativeForm = new DivSimple<>().setTag("form").setID("native").addAttribute("ngNoForm", "");
            nativeForm.add(new WaRichTextEditor<>().setName("article").setID("article").setWithCount(true)
                    .setDefaultValue("<p>Reset</p>").setValue("<p>Initial</p>").setRequired(true)
                    .setMinLength(3).setMaxLength(15).setToolbarPlacement(RichTextEditorToolbarPlacement.Bottom));
            editors.add(nativeForm);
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
                    signalDraft = signal('');
                    lazyEdits = 0;
                    tableAction = '';
                    paletteReady = false;
                    galleryOpen = false;
                    galleryIndex = 0;
                    dialogOpen = false;
                    drawerOpen = false;
                    drawerCloses = 0;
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
