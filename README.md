# WebAwesome Pro – JWebMP Plugin

**License:** Apache 2  
**Java:** 25 LTS | **Build:** Maven | **Frameworks:** JWebMP, WebAwesome, Angular, Guiced

---

## Overview

WebAwesome Pro is a **JWebMP plugin module** that provides seamless Angular directive wrappers and integration for the licensed Web Awesome Pro distribution. It enables developers to compose rich, responsive layouts and component-based UIs within the JWebMP ecosystem.

### Web Awesome Pro 3.16.0

[Editor, video and toast examples](docs/webawesome-3.16-examples.md) · [Angular and browser verification](src/test/angular/README.md)

The Core plugin generates the `angular-awesome@3.16.0` dependency. For licensed npm use, call `WebAwesomeProPageConfigurator.setUseNpm(true)` to request `@web.awesome.me/webawesome-pro@3.16.0` from the configured Cloudsmith registry. Set `WEBAWESOME_NPM_TOKEN` or pass a token using `setNpmToken`. Serve the licensed browser distribution at the Core configurator’s `basePath` or use the project’s configured Web Awesome kit. Keep the runtime and styles on the same version.

`WaRichTextEditor` supports HTML and Markdown, Angular forms, direct value binding, native form reset values, plain-text validation, toolbar commands, and client-side swatches and providers. See the [Java examples](docs/webawesome-3.15-examples.md) and [editor rules](rules/generative/frontend/jwebmp/webawesomepro/rich-text-editor.rules.md). For calendar slots and CSS parts, see the [date-picker rules](rules/generative/frontend/jwebmp/webawesomepro/date-picker.rules.md).

### Quick Links
- 🏗️ **[Architecture Docs](docs/architecture/README.md)** – C4 diagrams, sequences, ERD
- 📚 **[WebAwesome Docs](https://webawesome.com/)** – Official WebAwesome documentation
- 🔗 **[JWebMP Home](https://jwebmp.com/)** – JWebMP framework documentation

---

## Key Features

- ✅ **Angular Directive Wrappers** for WebAwesome components
- ✅ **JWebMP Plugin Integration** via IPageConfigurator and Guiced SPI
- ✅ **Slot Projection** with ng-content attribute selectors
- ✅ **Input/Output Bindings** following Angular conventions
- ✅ **Native Method Access** via @ViewChild and directive APIs
- ✅ **CSS Custom Properties** binding for styling
- ✅ **Comprehensive Documentation** (docs-as-code, C4 architecture, guides)

---

[Read the 3.16 verification report](docs/verification-3.16.md)

## Getting Started

### Prerequisites
- Java 25 LTS
- Maven 3.9+
- Node.js (for Angular development)

### Build
```bash
# Clone the repository
git clone https://github.com/JWebMP/WebAwesomePro.git
cd webawesome-pro

# Build and test
mvn clean install

# Run tests with coverage
mvn test jacoco:report
```

### Key Commands
- **Build:** `mvn clean install`
- **Test:** `mvn test`
- **Coverage:** `mvn jacoco:report`
- **Package:** `mvn package`

---

## Architecture at a Glance

```
┌──────────────────────────────────────────┐
│  Developer Applications                  │
│  (Using Angular + WebAwesome Components) │
└──────────────┬───────────────────────────┘
               │ imports
┌──────────────▼───────────────────────────┐
│  WebAwesome Pro Plugin (this repo)      │
│  ├─ Angular Directives & Wrappers      │
│  ├─ JWebMP Plugin Metadata              │
│  └─ Guiced Integration                │
└──────────────┬─────────┬────────┬────────┘
               │         │        │
      ┌────────▼─┐  ┌───▼──┐  ┌──▼────────┐
      │ WebAwesome  │ JWebMP │ Guiced  │
      │   Library   │  Core  │    DI     │
      └────────────┘  └──────┘  └─────────┘
```

See **[Architecture Docs](docs/architecture/README.md)** for detailed C4, sequence, and ERD diagrams.

---

## Documentation Structure

### Architecture & Diagrams
- **docs/architecture/c4-context.md** – System context and external dependencies
- **docs/architecture/c4-container.md** – Major components and communication
- **docs/architecture/c4-component-layout.md** – wa-page component deep dive
- **docs/architecture/sequence-page-load.md** – Full page initialization flow
- **docs/architecture/sequence-nav-toggle.md** – Mobile navigation interaction
- **docs/architecture/erd-domain.md** – Core data model
- **docs/architecture/dependencies.md** – Maven, Guiced, Angular dependency tree

---

## Component Documentation

WebAwesome Pro provides comprehensive Java wrappers for WebAwesome components.

### Available Components

See the [99-tag ownership matrix](docs/compatibility-3.16.md). WaPage belongs to the standard module. The Pro module supplies the editor, chart family, data grid, video, toasts and premium form controls.

### Component Usage

See the source code in [src/main/java/](src/main/java/) and tests in [src/test/java/](src/test/java/) for comprehensive examples of how to use each component with JWebMP's CRTP fluent API.

---

## Glossary & Terminology

This project uses **enforced Prompt Language Alignment** for AI systems. Use these canonical terms in all code, prompts, and documentation:

| Concept | Canonical Term |
|---------|---|
| Button Component | `WaButton` |
| Input Component | `WaInput` |
| Page Layout | `WaPage` |
| Horizontal Layout | `WaCluster` |
| Vertical Layout | `WaStack` |
| Icon Button | `WaIconButton` |


---

## Standards & Constraints

### Code Standards
- **Java Version:** Java 25 LTS (enforced)
- **Build Tool:** Apache Maven
- **Module System:** JPMS module descriptors required (module-info.java)
- **Logging:** Log4j2 + Lombok `@Log4j2` annotation
- **Fluent APIs:** CRTP pattern (Curiously Recurring Template Pattern), no @Builder

### Angular/TypeScript
- **Strict Mode:** `strict: true` in tsconfig.json
- **Directives:** `@Input/@Output/@HostListener` for property/event binding
- **Slots:** `ng-content select="[slotAttribute]"` for content projection
- **Type Safety:** Full TypeScript type annotations, no `any`

### Documentation
- **Forward-Only:** Remove legacy docs; never keep compatibility stubs
- **Modularity:** Component-specific documentation in docs/ directory
- **Docs-as-Code:** Mermaid/PlantUML diagrams in version control

---

## Testing & Quality

- **Framework:** Java Micro Harness + JUnit 5
- **Coverage Goal:** ≥ 80% (Jacoco)
- **Browser Testing:** BrowserStack (optional, for cross-browser validation)
- **CI/CD:** GitHub Actions (build, test, coverage on push/PR)

---

## Contributing

### Before Writing Code
1. Check **[Architecture Docs](docs/architecture/README.md)** for system design
2. Review existing source code in **src/main/java/** for patterns
3. Review existing tests in **src/test/java/** for examples

### Commit Requirements
- ✅ All tests pass (`mvn clean test`)
- ✅ Code compiles with JPMS enabled
- ✅ Coverage ≥ 80% (Jacoco)
- ✅ Reciprocal links updated and validated
- ✅ Architecture diagrams in sync (if applicable)
- ✅ Javadoc present for public APIs
- ✅ Canonical terminology used (WaButton, WaInput, etc.)

See **[.github/copilot-instructions.md](.github/copilot-instructions.md)** for GitHub Copilot workspace rules.

---

## Resources

- **WebAwesome Documentation:** https://www.webawesome.io/
- **JWebMP Documentation:** https://github.com/JWebMP
- **Guiced Documentation:** https://github.com/GuicedEE
- **Angular Documentation:** https://angular.io/

---

## License

This project is licensed under the **Apache License 2.0**. See [LICENSE](LICENSE) for details.

---

## Support

For questions or issues:
1. Consult **[Architecture Docs](docs/architecture/README.md)** for system design
2. Review existing source code in **src/main/java/** for patterns
3. Check existing tests in **src/test/java/** for examples
4. Open an issue on GitHub with detailed context

---

**Last Updated:** December 2, 2025  
