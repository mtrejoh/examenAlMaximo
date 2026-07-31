import { ComponentFixture, TestBed } from '@angular/core/testing';
import { of } from 'rxjs';

import { Productos } from './productos';
import { ProductosService } from '../../services/productos.service';

describe('Productos', () => {
  let component: Productos;
  let fixture: ComponentFixture<Productos>;

  beforeEach(async () => {
    const productosServiceSpy = jasmine.createSpyObj('ProductosService', ['getProductos']);
    productosServiceSpy.getProductos.and.returnValue(of([{ id: 1, nombre: 'Arroz', precio: 10 }]));

    await TestBed.configureTestingModule({
      declarations: [Productos],
      providers: [{ provide: ProductosService, useValue: productosServiceSpy }],
    }).compileComponents();

    fixture = TestBed.createComponent(Productos);
    component = fixture.componentInstance;
    fixture.detectChanges();
    await fixture.whenStable();
  });

  it('should create and load products', () => {
    expect(component).toBeTruthy();
    expect(component.productos.length).toBe(1);
    expect(fixture.nativeElement.textContent).toContain('Arroz');
  });
});
