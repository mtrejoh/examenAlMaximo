import { ComponentFixture, TestBed } from '@angular/core/testing';

import { Tiposproducto } from './tiposproducto';

describe('Tiposproducto', () => {
  let component: Tiposproducto;
  let fixture: ComponentFixture<Tiposproducto>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      declarations: [Tiposproducto],
    }).compileComponents();

    fixture = TestBed.createComponent(Tiposproducto);
    component = fixture.componentInstance;
    await fixture.whenStable();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
