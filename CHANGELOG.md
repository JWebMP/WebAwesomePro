# WebAwesome Pro – Change Log

**Format:** [Keep a Changelog](https://keepachangelog.com/en/1.0.0/)  
**Versioning:** [Semantic Versioning](https://semver.org/spec/v2.0.0-SNAPSHOT.html)  
**License:** Apache 2

---

## [3.16.0] - Unreleased

Added editor table actions, command options, value types, video aspect ratio and declarative toast wrappers. Added a combined Angular production and Chrome verification project. Both modules use angular-awesome@3.16.0. See the [migration guide](docs/webawesome-3.16-examples.md).

## [3.15.0]

### Added

- Added `WaRichTextEditor` with HTML and Markdown, Angular form and direct value binding, reset values, plain-text validation, toolbar commands, slots, swatches, and client image, embed, and suggestion providers.

### Changed

- Licensed npm mode now requests `@web.awesome.me/webawesome-pro@3.15.0` through the existing Cloudsmith configuration.
- Documented dynamic date slots and the `date-picker` and `date-picker__date-picker` replacement parts.

## [3.14.0]

### Added
- `WaCombobox` server loading through callback-bound `dataSource` or event-driven `server` mode,
  including `loading`, `filter-debounce`, status slots, request/error events, and `reload()`.

### Notes
- The private `@web.awesome.me/webawesome-pro` pin remains `^3.13.0` because 3.14 availability
  could not be authenticated in this checkout; `WEBAWESOME_NPM_TOKEN` is not set.

---

## [3.12.0]

### Changed
- Bumped the generated Pro dependency pin to `@web.awesome.me/webawesome-pro@^3.12.0`.

---

## [3.11.0]

### Added
- `wa-data-grid` (`WaDataGrid`) with typed columns, bindings, server-mode support, events, slots,
  and styling options.

### Changed
- Toast item data supports `padding`, and chart axis labels render as `x-label` and `y-label`.

---

## [3.8.0]

### Added
- `wa-date-picker` (`WaDatePicker`) – **Pro** inline calendar / form control (single/range) with
  `view`, `focused-date`, `months`, `page-by`, week numbers/outside days, `wa-focus-day` and
  `wa-view-change` events, and header/footer plus dynamic `day-YYYY-MM-DD` slots. Moved here from the
  free module now that it is licensed as Pro.
- `wa-date-input` (`WaDateInput`) – **Pro** calendar-backed date form control (single/range) with all
  documented attributes, slots (including dynamic `day-YYYY-MM-DD`), events, and CSS custom properties.
  Moved here from the free module now that it is licensed as Pro.
- `wa-toast` / `wa-toast-item` (`WaToastContainer`, `WaToastItem`, `WaToastDataService`) – **Pro** toast
  notification stack with placement, max/duration, newest-on-top, and the Angular `WaToastService`-backed
  data service for programmatic toasts. Moved here from the free module now that it is licensed as Pro.
- `wa-video` (`WaVideo`) – **Pro** video player with controls presets, poster/thumbnails, playback
  state, autoplay variants, preload, icon slots, control-bar slots, playback methods, media events,
  and the `--controls-color` / `--controls-background` / `--poster-play-button-background` custom properties.
- `wa-video-playlist` (`WaVideoPlaylist`) – **Pro** playlist wrapping `<wa-video>` children with a
  sidebar, `controls`/`icon-library`, `next()`/`previous()`/`goTo()` methods, and the `wa-video-change` event.

### Changed
- Bumped the `@web.awesome.me/webawesome-pro` dependency pin to `^3.8.0`.
- Updated the `WebAwesomePro` plugin version reference to `3.8.0`.

### Notes
- Additive release. No breaking changes.
- Size tokens remain `xs | s | m | l | xl | small | medium | large` (default `m`) for sized
  components; the long-form values are **not** deprecated.

---

## [Unreleased]

### Added (Phase 2 Documentation)
- **Component Rules Documentation (Docs-as-Code)**
  - Created `docs/rules/` directory with modular component-specific rule files
  - [Component Rules Index](docs/rules/README.md) – Master index for all component rules
  - [WaPage Rules](docs/rules/wa-page.rules.md) – Comprehensive rules for primary layout container
  - [WaPageHeader Rules](docs/rules/wa-page-header.rules.md) – Rules for header sub-component
  - Planned Phase 3 stubs: WaInput, WaSelect, WaButton, WaCluster, WaStack
  - Each rule file includes: overview, JWebMP Java class, CRTP usage patterns, Angular @Input/@Output, slot projection, styling, accessibility, cross-links to enterprise rules

- **Updated Strategic Documents**
  - [README.md](README.md) – Added "Component Rules & Documentation" section with links to rules index
  - [RULES.md](RULES.md) – Updated component wrapping rules (4.6) to reference new `docs/rules/` directory
  - [GUIDES.md](GUIDES.md) – Added quick links section referencing component rules index
  - [IMPLEMENTATION.md](IMPLEMENTATION.md) – Added "Component Rules Documentation" subsection with links

- **Reciprocal Link Closure (Forward-Only Policy)**
  - All strategic docs (PACT ↔ RULES ↔ GUIDES ↔ IMPLEMENTATION) now reference component rules
  - GLOSSARY.md validated for Prompt Language Alignment (canonical component names)
  - No broken links (all references point to existing files)

### Changed
- **CHANGELOG.md** – Created (first entry)
- **docs/rules/README.md** – New modular index replacing monolithic documentation model

### Documentation Quality
- ✅ All component rule files follow consistent template structure
- ✅ Cross-links to enterprise rules repository included
- ✅ CRTP fluent API patterns documented for each component
- ✅ Angular @Input/@Output properties documented with tables
- ✅ Accessibility features documented
- ✅ Test coverage referenced where applicable (WaPage: 13 tests, 80%+ coverage)

---

## [2.0.0-SNAPSHOT] – Phase 2 Complete

### Phase 2: WaPage Component ✅ (Complete)

**Added:**
- **WaPage Component** (18 sub-components)
  - 11 layout containers (Banner, Header, Navigation, Main, Aside, Footer, etc.)
  - 7 control components (SkipToContent, Menu, Toggle, DialogWrapper, etc.)
  - CRTP fluent API for method chaining (via Lombok `@Accessors(chain = true)`)
  - Navigation control: `showNavigation()`, `hideNavigation()`, `toggleNavigation()`
  - Property bindings: 12 setter methods + 12 Angular binding methods
  - Style bindings: 6 CSS custom property bindings (--menu-width, --main-width, --aside-width, etc.)

- **Component Test Suite** (13 comprehensive JUnit 5 tests)
  - Component initialization tests (9 tests)
  - Multi-component integration test (1 test)
  - Full demonstration test (1 test)
  - Angular property binding tests (1 test)
  - Navigation control tests (1 test)
  - Coverage: 80%+ (Jacoco)
  - All tests PASSING ✅

- **Angular Integration** (via angular-awesome library)
  - @NgImportReference and @NgImportModule annotations
  - Property binding support (12 binding methods)
  - CRTP fluent API for method chaining
  - Slot projection with semantic HTML (18 slots)

- **Documentation**
  - docs/AUDIT.md – Phase 2 implementation audit
  - Updated IMPLEMENTATION.md with WaPage details
  - Architecture diagrams updated and linked

---

## [1.0.0] – Phase 1 Complete

### Phase 1: Foundation ✅ (Complete)

**Added:**
- **Architecture Documentation**
  - C4 Context diagram (Mermaid)
  - C4 Container diagram (Mermaid)
  - C4 Component: Layout diagram (Mermaid) – WaPage focus
  - Sequence: Page Load diagram (Mermaid)
  - Sequence: Navigation Toggle diagram (Mermaid)
  - Entity Relationship Diagram (ERD) – Component hierarchy
  - Dependencies & Integration diagram

- **Strategic Documentation**
  - PACT.md – Project charter, vision, scope, phases, stakeholders
  - RULES.md – Project standards, constraints, behavioral/technical rules
  - GUIDES.md – Step-by-step development guides
  - IMPLEMENTATION.md – Code organization, module structure, status
  - GLOSSARY.md – Terminology index and Prompt Language Alignment
  - docs/PROMPT_REFERENCE.md – Configuration snapshot for AI systems

- **GitHub Copilot Workspace Configuration**
  - .github/copilot-instructions.md – Pinned constraints and STOP-gate policy
  - Mermaid MCP server registration (HTTP `https://mcp.mermaidchart.com/mcp`)

- **Project Structure**
  - src/main/java/module-info.java – JPMS module descriptor
  - WebAwesomeProPageConfigurator.java – IPageConfigurator implementation
  - WebAwesomeProInclusionModule.java – IGuiceScanModuleInclusions implementation
  - pom.xml – Maven build configuration (Java 25 LTS, parent POM)
  - flatter.pom – Flattened POM for reference

---

## Approval Record

- ✅ Phase 1 (Foundation): Blanket approval (auto-approved per project configuration)
- ✅ Phase 2 (WaPage Component): Blanket approval (auto-approved per project configuration)
- ✅ Phase 2 Documentation (Component Rules): Blanket approval (auto-approved per project configuration)

---

## Next Steps (Phase 3 & 4)

### Phase 3: Additional Enterprise Components (Next Sprint)
- [ ] Create rule files and implementations for WaInput, WaSelect, WaButton
- [ ] Create rule files and implementations for WaCluster, WaStack, WaIconButton
- [ ] Add unit tests for each component (target: 80%+ coverage)
- [ ] Update GUIDES.md with component-specific examples
- [ ] Update IMPLEMENTATION.md with new class mappings
- [ ] Document Angular property binding patterns for each component

### Phase 4: Production Release (Future)
- [ ] Complete Phase 3 implementation
- [ ] GitHub Actions CI/CD pipeline (.github/workflows/*.yml)
- [ ] Full test coverage measurement (Jacoco 80%+)
- [ ] Javadoc audit (ensure all public classes/methods are documented)
- [ ] Release to Maven Central
- [ ] Update README with usage examples and best practices
- [ ] Document breaking changes (if any) from initial design

---

**Last Updated:** December 3, 2025  
**Version:** 2.0.0-SNAPSHOT (Phase 2 Documentation Complete)  
**Status:** Ready for Phase 3 implementation

