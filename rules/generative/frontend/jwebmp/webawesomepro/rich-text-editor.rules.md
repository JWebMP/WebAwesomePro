# Rich text editor

Use `WaRichTextEditor` (`wa-rich-text-editor`) with Web Awesome Pro 3.16.0 and `WaRichTextEditorDirective` from `angular-awesome`.

- Use `RichTextEditorFormat.Html` or `Markdown`. Choose `bindFormControl`, `setFormControlName`, `bindNgModel`, or `bindTwoWayValue` for the live value. For unidirectional or literal values, use `bindValue` or `setValue`. Forms helpers register the matching Angular forms module for the host component.
- Use `setDefaultValue` or `bindDefaultValue` for native form reset. The default slot can supply initial content when there is no reset value. In Markdown mode, use Markdown for the live and reset values. Angular reactive forms use their own reset values when reset through the Angular control.
- Set `required` and use `setMinLength` / `setMaxLength` or the matching binders for validation of plain-text length. `bindValidationTarget` accepts an `HTMLElement`. Use the directive’s Angular validity state or the native `wa-invalid` event to surface errors.
- Use `addLabelSlot`, `addHintSlot`, and `addAction`. Set `with-label` and `with-hint` for slotted labels and hints when rendering on the server. Use an empty toolbar string to hide the toolbar. Use `Size.M` for a shorthand medium size.
- Pass CSS color lists as text or use `bindTextColors` and `bindHighlightColors` with arrays of colors or `{ color, label }` swatches.
- `bindImageProvider` takes an async function of an optional `File` resolving to a URL, `{src, alt?}`, or null to cancel. `bindEmbedProvider` takes the user input and resolves to a URL, `{src, title?, width?, height?}`, null to reject, or undefined to use Web Awesome’s built-in resolver. `bindSuggestions` accepts sources with `trigger`, `dataSource({ trigger, query, signal })`, and an optional `formatter`. `onSuggestionsError` receives a custom event with `detail.error` and `detail.request` (`trigger` and `query`).
- Command helpers produce Angular expressions for the native editor in the same template. `runCommand` takes a command name and an optional Angular options object. The API includes `isActive`, selection and text queries, `insertHtml`, `insertText`, `deleteSelection`, `selectAll`, `undo`, `redo`, `focus`, `blur`, `setCustomValidity`, `resetValidity`, and form-state restoration.
- Use `--content-min-height`, `--content-max-height`, `--show-duration`, `--hide-duration`, `--shadow-color`, and `--shadow-size` for styling. Common parts include `rich-text-editor`, `toolbar`, `toolbar-button`, `content`, `count`, and `suggestion-menu`.

## 3.16 table menu

Pass a WaDropdownItem to addTableAction. Handle waSelect with onTableSelect and read $any($event).detail.item. Use insertTable, selectTableRow, selectTableColumn and resetTableColumnWidths from the editor in the same view. Bind native providers as functions. Test reset and validity after updateComplete.
