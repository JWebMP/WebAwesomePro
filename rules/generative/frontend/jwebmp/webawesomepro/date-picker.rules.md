# Date picker and date input in Web Awesome 3.15

Use `WaDatePicker.addDaySlot("2027-01-01", component)` for the `day-2027-01-01` slot. It replaces the day label and takes precedence over a `dayContent` callback on that day. `header` replaces the entire date-picker header, and `previous-icon`, `next-icon`, and `footer` remain available.

Target the picker wrapper with `wa-date-picker::part(date-picker)` and the date input’s calendar wrapper with `wa-date-input::part(date-picker__date-picker)`. The corresponding `base` and `date-picker__base` parts are deprecated. The date input also forwards calendar parts under the `date-picker__` prefix, including `date-picker__grid` and `date-picker__day-selected`.
