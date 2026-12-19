# Web Awesome Pro 3.16 for JWebMP

The [matrix](compatibility-3.16.md) lists all 99 tags and distinguishes the 20 Pro wrappers. Use the standard plugin for WaPage, WaAmbiance, WaTimeline and WaTimelineItem. Supply one licensed 3.16.0 runtime through the standard page configurator. Never commit the distribution, kit credentials or private npm tokens. The [browser project](../src/test/angular/README.md) uses the published Angular library and serves local assets without bundling them.

## Editing and forms

```java
var article = new WaRichTextEditor<>().setName("article").setLabel("Article")
        .setValue("<p>Opening</p>").setDefaultValue("<p>Reset</p>")
        .setRequired(true).setMinLength(3).setMaxLength(2000).setWithCount(true)
        .setToolbarPlacement(RichTextEditorToolbarPlacement.Bottom)
        .setHeadingLevels("1 2 3").setLinkTarget("_blank").setLinkRel("noopener noreferrer")
        .setContentMinHeight("12rem").setContentMaxHeight("35rem")
        .onSelectionChange("trackSelection()").onBlur("touched = true");
var markdown = new WaRichTextEditor<>().setFormat(RichTextEditorFormat.Markdown)
        .bindTwoWayValue("draft").bindTextColors("swatches")
        .bindImageProvider("pickImage").bindEmbedProvider("resolveEmbed")
        .bindSuggestions("mentions").onSuggestionsError("failed = $event.detail.request.query");
var model = new WaRichTextEditor<>().setName("copy").bindNgModel("copy");
var reactive = new WaRichTextEditor<>().bindFormControl("body");
var named = new WaRichTextEditor<>().setFormControlName("body");
```

Use one value owner per editor. Use named under a formGroup. Direct binding supports a writable signal. Angular forms own validation and disabled state when a FormControl is present. Native submission needs a name. Disabled controls are omitted. Readonly leaves the content visible. Length limits use plain text. Set a custom validity message with setCustomValidity and clear it with the empty string. Use resetValidity separately from form reset. A programmatic write must stay silent. Avoid feeding valueChange back through another input handler.

## Typed fields on the Angular host

```ts
import { signal } from '@angular/core';
import { FormControl } from '@angular/forms';
import type { RichTextEditorSwatch, RichTextEditorSuggestionSource,
  RichTextEditorImage, RichTextEditorEmbed } from 'angular-awesome';

// Component fields
draft = signal('**Start**');
copy = '<p>Start</p>';
body = new FormControl('<p>Start</p>');
swatches: RichTextEditorSwatch[] = [{ color: '#12426a', label: 'Ocean' }];
pickImage = async (file?: File): Promise<RichTextEditorImage | null> =>
  file ? { src: '/approved/cover.png', alt: file.name } : null;
resolveEmbed = async (input: string): Promise<RichTextEditorEmbed | null> =>
  input === 'intro' ? { src: '/approved/intro', title: 'Introduction' } : null;
mentions: RichTextEditorSuggestionSource[] = [{
  trigger: '@',
  dataSource: async ({ query, signal }) => signal.aborted ? [] :
    [{ label: 'Alex', value: 'alex' }].filter(person => person.label.startsWith(query))
}];
```

These are host members for the JWebMP fields hook. Import the types with NgImportReference when generating the class. Keep promises and AbortSignal in the browser. EditorTypes supplies Java transfer models. Use text insertion for untrusted text, sanitize HTML before storage and redisplay, and validate link schemes, file content and embed origins. Native editing filters unsupported markup. It cannot replace application authorization or sanitization.

## Tables and custom actions

```java
article.addTableAction(new WaDropdownItem<>("Review").setValue("review"))
       .onTableSelect("review($any($event).detail.item.value)");
var heading = article.runCommandWithOptions("heading", new EditorTypes.Options().level(2));
var table = article.insertTable(2, 3);
var action = new DivSimple<>("Heading").setTag("button")
        .addAttribute("type", "button").addAttribute("(click)", heading);
article.addAction(action);
```

The table-actions slot sends waSelect. selectTableRow(), selectTableColumn() and resetTableColumnWidths() generate native commands. Attach command expressions to buttons in the same view as the editor. Use getSelection(), selectedText(), isActive(), dirty(), canUndo(), undo() and redo() for custom control state. Use setWithoutMarkdownShortcuts or setWithoutSmartPunctuation to opt out. Keep accessible names on controls, preserve keyboard focus and scope CSS to parts such as content and table-menu. Group lazy editors in WaDialog.addLazyContent. Destroying the Angular view also tears down its forms bindings.

## Other Pro wrappers

WaVideo.setAspectRatio("4 / 3") sets --aspect-ratio. Style ::part(body) and ::part(player). Use ::part(video-wrapper) in place of ::part(base). WaToast and WaToastItemElement render native elements. The existing WaToastItem is a service data object. Keep WaToastContainer for the programmatic service. Date input and date picker event setters now generate Angular event bindings. The standard module migration guidance covers legacy attributes.
