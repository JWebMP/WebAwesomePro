# Web Awesome Pro 3.15 examples

## Rich text editor

```java
var draft = new WaRichTextEditor<>()
        .setName("draft")
        .setSize(Size.M)
        .setFormat(RichTextEditorFormat.Markdown)
        .setDefaultValue("# Untitled\n")
        .setRequired(true)
        .setMinLength(4)
        .bindFormControl("draftControl")
        .bindTextColors("textSwatches")
        .bindImageProvider("uploadImage")
        .bindEmbedProvider("resolveEmbed")
        .bindSuggestions("mentions")
        .onSuggestionsError("report($event.detail.error, $event.detail.request)")
        .setWithLabel(true)
        .addLabelSlot(new DivSimple<>("Draft"));

var heading = new WaButton<>().setSize(Size.S).setText("Heading");
heading.addAttribute("(click)", draft.runCommand("heading", "{ level: 2 }"));
draft.addAction(heading);
```

Set up `draftControl` as an Angular `FormControl`. In a template-driven form,
give the editor a name and call `bindNgModel("draftMarkdown")`. To bind both
directions outside a form, call `bindTwoWayValue("draftMarkdown")`. Use
`RichTextEditorFormat.Html` when the backing model stores HTML.

On the Angular host, define `textSwatches` as an array of CSS colors or labeled
swatches. Supply functions for the two providers and a client array for
suggestions.

```typescript
textSwatches = [{ color: 'rebeccapurple', label: 'Purple' }];
uploadImage = async (file?: File) =>
  file ? { src: await this.upload(file), alt: file.name } : null;
resolveEmbed = async (input: string) => this.resolveAllowedEmbed(input);
mentions = [{
  trigger: '@',
  dataSource: ({ query, signal }: RichTextEditorSuggestionRequest) =>
    this.searchPeople(query, signal)
}];
```

`RichTextEditorSuggestionRequest` comes from `angular-awesome`. The application
owns the upload, embed resolution, and search functions. Their results stay in
client properties.

## Calendar customization

```java
var calendar = new WaDatePicker<>()
        .setSize(DatePickerSize.M)
        .addDaySlot("2027-01-01", new DivSimple<>("1 · Holiday"));
```

In CSS, use `wa-date-picker::part(date-picker)` for the picker wrapper and
`wa-date-input::part(date-picker__date-picker)` when styling the picker inside
a date input.
