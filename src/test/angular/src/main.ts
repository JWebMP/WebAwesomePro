import { bootstrapApplication } from '@angular/platform-browser';
import { FixtureComponent } from './FixtureComponent';

bootstrapApplication(FixtureComponent).then(app => {
  Object.assign(window, { fixture: app.components[0].instance, refresh: () => app.components[0].changeDetectorRef.detectChanges() });
});
