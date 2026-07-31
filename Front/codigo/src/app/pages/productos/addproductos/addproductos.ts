import { Component, OnInit, signal } from '@angular/core';
import { CommonModule } from '@angular/common';
import { ReactiveFormsModule, FormBuilder, FormGroup, Validators } from '@angular/forms';
import { Router } from '@angular/router';
import { ProductosService, Producto } from '../../../services/productos.service';
import { TipoProductosService, TipoProducto } from '../../../services/tpproductos.service';

@Component({
  selector: 'app-addproductos',
  standalone: true,
  imports: [CommonModule, ReactiveFormsModule],
  templateUrl: './addproductos.html',
  styleUrl: './addproductos.css',
})
export class Addproductos implements OnInit {
  productoForm: FormGroup;
  isSubmitting = false;
  successMessage = '';
  errorMessage = '';
  tpproductos = signal<TipoProducto[]>([]);

  productoState: Producto | null = null;

  // Datos del producto
  idProducto = 0;
  titulo = 'Nuevo Producto';

  constructor(
    private readonly fb: FormBuilder,
    private readonly productosService: ProductosService,
    private tipoProducto: TipoProductosService,
    private readonly router: Router,
  ) {
    this.productoForm = this.fb.group({
      idtipo: [null, [Validators.required, Validators.min(1)]],
      clave: ['', [Validators.required, Validators.maxLength(10)]],
      producto: ['', [Validators.required, Validators.maxLength(80)]],
      precio: [0, [Validators.required, Validators.min(0)]],
      activo: [1],
    });
    // Llamamos al metodo para cargar los tipos de Productos
    this.cargarTpProductos();
  }

  ngOnInit(): void {
    const state =
      (window.history.state as {
        producto?: any[string];
        [key: string]: any;
      }) || {};

    this.productoState = state.producto ?? null;
    if (this.productoState?.clave !== undefined && this.productoState?.producto !== '') {
      this.cargarDatos();
    } else {
      this.limpiarDatos();
    }
  }

  limpiarDatos() {
    this.idProducto = 0;
    this.titulo = 'Nuevo Producto';
    this.productoForm.patchValue({
      idtipo: 0,
      nombre: '',
      clave: '',
      producto: '',
      precio: 0,
      activo: '1',
    });
  }

  cargarDatos() {
    this.idProducto = this.productoState?.id || 0;
    this.titulo = 'Modificar Producto';
    this.productoForm.patchValue({
      idtipo: this.productoState?.idtipo,
      nombre: this.productoState?.nombre,
      clave: this.productoState?.clave,
      producto: this.productoState?.producto,
      precio: this.productoState?.precio,
      activo: this.productoState?.activo,
    });
  }

  cargarTpProductos(): void {
    this.errorMessage = '';

    this.tipoProducto.getTipoProductos().subscribe({
      next: (data) => {
        this.tpproductos.set(data);
      },
      error: () => {
        this.errorMessage = 'No se pudo conectar con el servicio Tipo de productos.';
      },
    });
  }

  onSubmit(): void {
    if (this.productoForm.invalid) {
      this.productoForm.markAllAsTouched();
      return;
    }

    this.isSubmitting = true;
    this.successMessage = '';
    this.errorMessage = '';

    const payload = {
      id: this.idProducto,
      clave: this.productoForm.value.clave,
      tipo: this.productoForm.value.idtipo,
      producto: this.productoForm.value.producto,
      precio: Number(this.productoForm.value.precio),
      activo: this.productoForm.value.activo,
    };
    if (this.idProducto == 0) {
      this.productosService.addProducto(payload).subscribe(() => {});
    } else {
      this.productosService.updProducto(payload).subscribe(() => {});
    }
    setTimeout(() => this.router.navigate(['/productos']), 1000);
  }

  cancel(): void {
    this.router.navigate(['/productos']);
  }
}
