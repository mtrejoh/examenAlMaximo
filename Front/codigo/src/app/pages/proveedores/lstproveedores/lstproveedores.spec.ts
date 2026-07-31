import { ComponentFixture, TestBed } from '@angular/core/testing';

import { Lstproveedores } from './lstproveedores';

describe('Lstproveedores', () => {
  let component: Lstproveedores;
  let fixture: ComponentFixture<Lstproveedores>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      declarations: [Lstproveedores],
    }).compileComponents();

    fixture = TestBed.createComponent(Lstproveedores);
    component = fixture.componentInstance;
    await fixture.whenStable();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
