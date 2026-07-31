import { NgModule, provideBrowserGlobalErrorListeners } from '@angular/core';
import { BrowserModule } from '@angular/platform-browser';

@NgModule({
  imports: [BrowserModule],
  providers: [provideBrowserGlobalErrorListeners()],
  declarations: [],
})
export class AppModule {}
