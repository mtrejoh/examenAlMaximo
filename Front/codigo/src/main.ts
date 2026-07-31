import { bootstrapApplication } from '@angular/platform-browser';
import { importProvidersFrom } from '@angular/core';
import { provideBrowserGlobalErrorListeners } from '@angular/core';
import { HttpClientModule } from '@angular/common/http';
import { App } from './app/app';
import { appRoutingProviders } from './app/app-routing-module';

bootstrapApplication(App, {
  providers: [
    provideBrowserGlobalErrorListeners(),
    importProvidersFrom(HttpClientModule),
    ...appRoutingProviders,
  ],
})
  .catch(err => console.error(err));
