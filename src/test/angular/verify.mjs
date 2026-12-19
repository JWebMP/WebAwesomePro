import { chromium } from 'playwright';
import assert from 'node:assert/strict';
import path from 'node:path';
import fs from 'node:fs';

const generated = fs.readFileSync('src/FixtureComponent.html', 'utf8');
const tags = new Set(Array.from(generated.matchAll(/<(wa-[a-z-]+)(?=[ >])/g), match => match[1]));
assert.equal(tags.size, 99, 'Unexpected generated component coverage');
const component = fs.readFileSync('src/FixtureComponent.ts', 'utf8');
assert.doesNotMatch(component, /CUSTOM_ELEMENTS_SCHEMA|NO_ERRORS_SCHEMA/);
const imports = component.match(/^import .+$/gm);
assert.equal(new Set(imports).size, imports.length, 'Duplicate imports');

const pro = path.resolve(process.env.WEB_AWESOME_PRO_DIR || 'C:/Java/install-parts/webawesome');
assert.match(fs.readFileSync(path.join(pro,'llms.txt'),'utf8'), /Version 3\.16\.0/);
const manifest = JSON.parse(fs.readFileSync(path.join(pro, 'custom-elements.json'), 'utf8'));
const expected = manifest.modules.flatMap(m => m.declarations ?? []).map(d => d.tagName).filter(Boolean);
assert.deepEqual([...tags].sort(), expected.sort());
const browser = await chromium.launch({channel:'chrome'});
const page = await browser.newPage();
page.setDefaultTimeout(6000);
const errors = [];
page.on('console', msg => { if (msg.type() === 'error') errors.push(msg.text()); });
page.on('pageerror', error => errors.push(error.message));
page.on('requestfailed', request => {
  if (request.failure()?.errorText !== 'net::ERR_ABORTED') errors.push(request.url());
});
page.on('response', res => { if (res.status() >= 400) errors.push(res.url()); });
await page.addInitScript(() => addEventListener('unhandledrejection', e => console.error(String(e.reason))));
await page.route('**/*', async route => {
  const url = new URL(route.request().url());
  if (url.origin !== 'http://localhost') return route.continue();
  const file = url.pathname;
  if (file === '/sample.svg') return route.fulfill({contentType:'image/svg+xml',body:'<svg xmlns="http://www.w3.org/2000/svg" width="160" height="120"><rect width="160" height="120" fill="#e34a22"/></svg>'});
  if (file === '/part.html') return route.fulfill({contentType:'text/html',body:'<div id="one">First</div><p>Second</p><script>window.scriptRan=true</script>'});
  const licensed = file.startsWith('/wa/');
  const base = licensed ? pro : path.resolve('dist/browser');
  const resolved = path.resolve(base, licensed ? file.slice(4) : file.slice(1) || 'index.html');
  if (!resolved.startsWith(base + path.sep) || !fs.existsSync(resolved)) return route.fulfill({status:404});
  return route.fulfill({path:resolved});
});
const wait = fn => page.waitForFunction(fn);
const run = fn => page.evaluate(fn);
try {
  await page.goto('http://localhost/');
  assert.equal(await page.locator('script[src*="webawesome.loader.js"]').count(), 1);
  assert.equal(await page.locator('link[href*="styles/webawesome.css"]').count(), 1);
  await wait(() => window.fixture && document.querySelector('#editor')?.view && document.querySelector('#article')?.view);
  await wait(() => fixture.paletteReady && fixture.codeLoaded && fixture.counterFinished && fixture.tickerFinishes > 0);
  await wait(() => document.querySelector('#whole').textContent.includes('Second'));
  assert.deepEqual(await run(() => [
    palette.palette[0].color, document.querySelector('#history').children[1].dataset.waTimelinePlacement,
    partial.textContent, !!window.scriptRan, qr.imageCoverage, article.withCount, article.toolbarPlacement
  ]), ['#e34a22', 'alternate-end', 'First', false, 0.3, true, 'bottom']);
  await wait(() => {
    const c = qr.shadowRoot.querySelector('canvas');
    return c && c.getContext('2d').getImageData(c.width / 2, c.height / 2, 1, 1).data[0] === 227;
  });
  const colors = await run(() => ['wa-light', 'wa-dark'].map(mode => {
    document.documentElement.className = 'wa-theme-default ' + mode;
    return getComputedStyle(document.body).getPropertyValue('--wa-color-surface-default').trim();
  }));
  assert.ok(colors.every(Boolean) && colors[0] !== colors[1], JSON.stringify(colors));
  console.log('Palette, timeline, includes, QR canvas, themes and animation events passed');
  await page.click('#virtual-anchor');
  await wait(() => popover.anchor === fixture.virtualAnchor);
  await page.click('#show-popover');
  await wait(() => popover.open);
  await page.click('#hide-popover');
  await run(() => { fixture.anchor = 'trigger'; refresh(); });
  await wait(() => popover.getAttribute('for') === 'trigger' && popover.anchor !== fixture.virtualAnchor);
  await page.click('#clear-sticky');
  await wait(() => !document.querySelector('#page').hasAttribute('disable-sticky'));
  await run(() => { fixture.cancelShow = true; document.querySelector('#item-0').click(); });
  assert.equal(await run(() => gallery.open), false);
  await run(() => { fixture.cancelShow = false; document.querySelector('#item-0').click(); });
  await wait(() => fixture.galleryOpen);
  await run(() => { gallery.next(); gallery.zoomIn(); gallery.zoomOut(); });
  await wait(() => fixture.galleryIndex === 1 && fixture.lastIndex === 1);
  await page.keyboard.press('Escape');
  await wait(() => !fixture.galleryOpen);
  console.log('Virtual anchor, sticky layout and lightbox passed');
  assert.equal(await page.locator('#nested').count(), 0);
  await run(() => { fixture.dialogOpen = true; refresh(); });
  await wait(() => document.querySelector('#nested')?.show);
  await run(() => nested.show());
  await run(() => {
    nested.addEventListener('wa-after-hide', () => window.childClosed = true, {once:true});
    nested.open = false;
  });
  await wait(() => window.childClosed);
  assert.equal(await run(() => dialog.open && fixture.dialogOpen), true);
  await run(() => { dialog.open = false; });
  await wait(() => !document.querySelector('#nested'));
  await run(() => { fixture.dialogOpen = true; refresh(); });
  await wait(() => document.querySelector('#lazy-editor')?.view);
  await run(() => { const lazy = document.querySelector('#lazy-editor'); lazy.focus(); lazy.insertText('Signal'); });
  await wait(() => fixture.signalDraft().includes('Signal'));
  assert.equal(await run(() => fixture.lazyEdits), 1);
  await run(() => {
    window.detachedEditor = document.querySelector('#lazy-editor');
    dialog.open = false;
  });
  await wait(() => !document.querySelector('#lazy-editor'));
  await run(() => detachedEditor.dispatchEvent(new InputEvent('input', {bubbles:true})));
  assert.equal(await run(() => fixture.lazyEdits), 1, 'destroyed editor still emits input');
  await run(() => { fixture.drawerOpen = true; refresh(); });
  await wait(() => drawer.open && document.querySelector('#drawer-child')?.show);
  await run(() => document.querySelector('#drawer-child').show());
  await run(() => {
    const child = document.querySelector('#drawer-child');
    child.addEventListener('wa-after-hide', () => window.drawerChildClosed = true, {once:true});
    child.open = false;
  });
  await wait(() => window.drawerChildClosed);
  assert.equal(await run(() => fixture.drawerOpen && drawer.open && fixture.drawerCloses === 0), true);
  await run(() => { drawer.open = false; });
  await wait(() => !fixture.drawerOpen && fixture.drawerCloses === 1);
  console.log('Nested dialogs, lazy destruction and signal binding passed');
  assert.deepEqual(await run(() => [editor.textValue, editor.value, new FormData(native).get('article')]),
    ['Hello', '**Hello**', '<p>Initial</p>']);
  await run(() => {
    window.htmlEditor = document.querySelector('#reactive-editor');
    window.edits = 0;
    htmlEditor.addEventListener('input', () => window.edits++);
    fixture.control.setValue('<p>New text</p>');
  });
  await wait(() => htmlEditor.textValue === 'New text');
  assert.equal(await run(() => edits), 0);
  await run(() => { htmlEditor.focus(); htmlEditor.selectAll(); });
  await page.keyboard.insertText('Typed');
  await wait(() => fixture.control.value === '<p>Typed</p>');
  assert.equal(await run(() => edits), 1);
  await run(() => { htmlEditor.selectAll(); htmlEditor.shadowRoot.querySelector('button[data-tool="bold"]').click(); });
  await wait(() => fixture.control.value.includes('<strong>Typed</strong>'));
  assert.equal(await run(() => htmlEditor.dirty && htmlEditor.undo() && htmlEditor.redo()), true);
  await run(() => { editor.focus(); editor.selectAll(); });
  await page.keyboard.insertText('Chapter');
  await page.click('#heading');
  await wait(() => fixture.draft === '## **Chapter**');
  assert.equal(await run(() => {
    htmlEditor.focus();
    return htmlEditor.runCommand('table', { rows: 2, columns: 3 });
  }), true);
  await wait(() => fixture.control.value.includes('<table'));
  await page.locator('#reactive-editor button.table-menu').click();
  await page.locator('#reactive-editor [slot="table-actions"]').click();
  await wait(() => fixture.tableAction === 'review');
  assert.equal(await run(() => htmlEditor.runCommand('table-select-row')), true);
  assert.equal(await run(() => htmlEditor.runCommand('table-select-column')), true);
  console.log('Pro table actions and row/column selection passed');
  await run(() => {
    fixture.control.setValue('<p>Link</p>');
    htmlEditor.focus();
    htmlEditor.selectAll();
  });
  assert.deepEqual(await run(() => [
    htmlEditor.runCommand('link', {href:'/part.html', target:'_blank', rel:'noopener'}),
    htmlEditor.runCommand('color', {color:'#cc1100', highlight:'#fedcba'})
  ]), [true, true]);
  assert.match(await run(() => fixture.control.value), /href="[^"]*part.html"/);
  await run(() => { editor.focus(); editor.selectAll(); editor.deleteSelection(); });
  await page.keyboard.type('@mar');
  await page.locator('#editor .suggestion-label').filter({hasText:'mar'}).first().waitFor();
  await page.keyboard.press('Enter');
  await wait(() => editor.textValue.includes('mar'));
  assert.deepEqual(await run(async () => [
    (await editor.imageProvider(new File(['demo'], 'cover.svg'))).alt,
    (await editor.embedProvider('/part.html')).src
  ]), ['cover.svg', '/part.html']);
  console.log('Links, colors, mention menu and bound provider callbacks passed');
  await run(() => { fixture.control.setValue('<p>X</p>'); htmlEditor.blur(); refresh(); });
  await wait(() => fixture.control.invalid);
  await run(() => { fixture.control.disable(); refresh(); });
  await wait(() => !htmlEditor.validationTarget.isContentEditable);
  await run(() => { article.readonly = true; });
  await wait(() => !article.validationTarget.isContentEditable);
  assert.equal(await run(async () => {
    article.readonly = false;
    await article.updateComplete;
    article.setCustomValidity('Invalid');
    const failed = !article.checkValidity();
    article.setCustomValidity('');
    native.reset();
    return failed;
  }), true);
  await wait(() => article.textValue === 'Reset');
  await run(() => {
    const model = document.querySelector('#model-editor');
    model.focus();
    model.selectAll();
    model.insertText('Template');
  });
  await wait(() => fixture.draft.includes('Template'));
  await run(() => { article.focus(); article.selectAll(); });
  await page.keyboard.press('Control+b');
  await wait(() => article.value.includes('<strong>Reset</strong>'));
  await run(() => { article.selectAll(); article.insertText('1234567890123456'); });
  await wait(() => !article.checkValidity());
  await run(() => { article.disabled = true; });
  await wait(() => !new FormData(native).has('article'));
  console.log('Forms, editing, validation, reset, keyboard, commands and undo passed');
  await run(() => {
    fixture.control.enable();
    fixture.control.setValue('<p>Content</p><script>window.executed = true</script>');
    refresh();
  });
  await wait(() => htmlEditor.textValue === 'Content');
  assert.equal(await run(() => !!window.executed || !!htmlEditor.shadowRoot.querySelector('.ProseMirror script')), false);
  // Load only missing definitions. Do not create 99 unconfigured live controls.
  const missing = await page.evaluate(async names => {
    for (const name of names) {
      if (customElements.get(name)) continue;
      const component = name.slice(3);
      await import('/wa/components/' + component + '/' + component + '.js');
    }
    return names.filter(name => !customElements.get(name));
  }, expected);
  assert.deepEqual(missing, []);
  console.log('All 99 runtime definitions match generated tags');
  assert.deepEqual(errors, []);
} finally {
  if (errors.length) console.error(errors);
  await browser.close();
}
