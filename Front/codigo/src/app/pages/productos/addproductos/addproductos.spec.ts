import { ComponentFixture, TestBed } from '@angular/core/testing';

import { Addproductos } from './addproductos';

describe('Addproductos', () => {
  let component: Addproductos;
  let fixture: ComponentFixture<Addproductos>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      declarations: [Addproductos],
    }).compileComponents();

    fixture = TestBed.createComponent(Addproductos);
    component = fixture.componentInstance;
    await fixture.whenStable();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
