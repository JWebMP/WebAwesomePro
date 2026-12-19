# Dependencies & Integration Map

## Maven Dependency Tree (Simplified)

```
com.jwebmp.plugins:web-awesome-pro:2.0.3-SNAPSHOT [JAR]
├── com.jwebmp.client:jwebmp-client [transitive]
├── com.jwebmp.plugins:web-awesome [transitive]
├── com.jwebmp.plugins:font-awesome-pro [optional]
└── com.jwebmp.core:jwebmp-testlib [test scope]
```

## Guiced Injection Tree

```
com.jwebmp.webawesomepro:WebAwesomeProInclusionModule [Guiced SPI]
  └── Registered Bindings:
      - IPageConfigurator → WebAwesomeProPageConfigurator
      - Module scan includes: com.jwebmp.webawesomepro
```

## Angular Module Dependencies

```
Generated standalone host
  angular-awesome@3.16.0 (standard and Pro)
  @angular/forms (as needed)
  One external Web Awesome Pro 3.16.0 distribution
```

## Service Provider Interfaces (SPI)

The project declares two SPI implementations in `module-info.java`:

```java
provides IPageConfigurator with WebAwesomeProPageConfigurator;
provides IGuiceScanModuleInclusions with WebAwesomeProInclusionModule;
```

These are discovered automatically by Guiced at runtime, enabling zero-configuration integration.
