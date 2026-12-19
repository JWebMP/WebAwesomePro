# Generated Angular integration

Use a JDK 25 Maven reactor containing the standard and Pro projects or a current standard snapshot in the local Maven repository. From the Pro repository run the following in PowerShell with Node 24 and Chrome installed. The Java test generates all three FixtureComponent files afresh. The other inputs below are static test infrastructure.

```powershell
$env:WEB_AWESOME_PRO_DIR = 'C:/Java/install-parts/webawesome'
mvn clean verify "-Dwebawesome.angularFixtureDirectory=$PWD/target/angular/src"
if ($LASTEXITCODE) { throw 'Fixture generation failed' }
Copy-Item src/test/angular/* target/angular -Recurse -Force
Set-Location target/angular
npm ci
npm audit
npm test
```

The Playwright route serves the local distribution directly to Chrome. Only the application and the public npm dependencies are built. Do not place a licensed runtime in src, assets, the npm lock, or the repository. The 99-tag inert catalogue checks imports and templates. The separate live examples check browser behavior. The base page uses a single loader and stylesheet with the same external location as a self-hosted installation.
