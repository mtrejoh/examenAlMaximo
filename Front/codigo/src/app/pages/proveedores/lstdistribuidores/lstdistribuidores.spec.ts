import { ComponentFixture, TestBed } from '@angular/core/testing';

import { Lstdistribuidores } from './lstdistribuidores';

describe('Lstdistribuidores', () => {
  let component: Lstdistribuidores;
  let fixture: ComponentFixture<Lstdistribuidores>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      declarations: [Lstdistribuidores],
    }).compileComponents();

    fixture = TestBed.createComponent(Lstdistribuidores);
    component = fixture.componentInstance;
    await fixture.whenStable();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
