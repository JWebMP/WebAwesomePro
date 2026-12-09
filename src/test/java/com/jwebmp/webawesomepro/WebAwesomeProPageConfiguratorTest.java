package com.jwebmp.webawesomepro;

import com.jwebmp.core.Page;
import com.jwebmp.core.base.angular.client.annotations.typescript.TsDependency;
import com.jwebmp.webawesome.components.WebAwesomePageConfigurator;
import com.jwebmp.webawesomepro.implementations.WebAwesomeProNpmrcConfigurator;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Tests the licensed (private registry) npm wiring of Web Awesome Pro.
 */
class WebAwesomeProPageConfiguratorTest {
    private boolean previousUseNpm;
    private String previousToken;

    @BeforeEach
    void remember() {
        previousUseNpm = WebAwesomeProPageConfigurator.isUseNpm();
        previousToken = WebAwesomeProPageConfigurator.getNpmToken();
    }

    @AfterEach
    void restore() {
        WebAwesomeProPageConfigurator.setUseNpm(previousUseNpm);
        WebAwesomeProPageConfigurator.setNpmToken(previousToken);
    }

    @Test
    void explicitTokenIsWrittenToTheScopedRegistryAuthLine() {
        WebAwesomeProPageConfigurator.setUseNpm(true);
        WebAwesomeProPageConfigurator.setNpmToken("test-token-123");

        var lines = new WebAwesomeProNpmrcConfigurator().lines();
        assertEquals(2, lines.size());
        assertTrue(lines.contains("//npm.cloudsmith.io/fortawesome/webawesome-pro/:_authToken=test-token-123"), lines.toString());
        assertTrue(lines.contains("@web.awesome.me:registry=https://npm.cloudsmith.io/fortawesome/webawesome-pro/"));
    }

    @Test
    void noRegistryOrTokenLinesAreEmittedUnlessNpmModeIsOn() {
        WebAwesomeProPageConfigurator.setUseNpm(false);
        WebAwesomeProPageConfigurator.setNpmToken("must-not-leak");
        assertTrue(new WebAwesomeProNpmrcConfigurator().lines().isEmpty());
    }

    @Test
    void proDependencyIsPinnedToTheSameVersionAsTheFreeLibrary() {
        WebAwesomeProPageConfigurator.setUseNpm(true);
        var page = new WebAwesomeProPageConfigurator().configureAngular(new Page<>());
        var deps = page.getBody().getConfigurations(TsDependency.class, false);
        assertEquals(1, deps.stream().filter(d -> d.value().equals("@web.awesome.me/webawesome-pro")).count());
        assertTrue(deps.stream().anyMatch(d -> d.version().equals(WebAwesomePageConfigurator.WEB_AWESOME_VERSION)));
    }

    @Test
    void configureAndEnabledDoNotDependOnNpmMode() {
        WebAwesomeProPageConfigurator.setUseNpm(false);
        var configurator = new WebAwesomeProPageConfigurator();
        assertTrue(configurator.enabled());
        Page<?> page = new Page<>();
        assertSame(page, configurator.configure(page));
    }
}
