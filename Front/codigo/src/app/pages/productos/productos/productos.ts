import { Component, OnInit, signal, inject } from '@angular/core';
import { CommonModule } from '@angular/common';
import { Router, ActivatedRoute } from '@angular/router';
import { ProductosService, Producto } from '../../../services/productos.service';
import { TipoProductosService } from '../../../services/tpproductos.service';
import { ReactiveFormsModule, FormBuilder, Validators } from '@angular/forms';

@Component({
  selector: 'app-productos',
  standalone: true,
  imports: [CommonModule, ReactiveFormsModule],
  templateUrl: './productos.html',
  styleUrl: './productos.css',
})
export class Productos implements OnInit {
  productos = signal<Producto[]>([]);
  isLoading = signal(false);
  errorMessage = '';
  mostrarTpProducto = signal(false);
  mdlEliminaProducto = signal(false);
  productoSel: any;
  private readonly formBuilder = inject(FormBuilder);

  constructor(
    private readonly productosService: ProductosService,
    private readonly router: Router,
    private readonly activatedRoute: ActivatedRoute,
    private tipoProductoService: TipoProductosService,
  ) {}

  tpProductoForm = this.formBuilder.group({
    id: [null], // Oculto, solo sirve para la edición
    nombre: ['', [Validators.required]],
    descripcion: ['', [Validators.required]],
    activo: [null],
  });

  ngOnInit(): void {
    this.cargarProductos();
  }

  cargarProductos(): void {
    this.isLoading.set(true);
    this.errorMessage = '';

    this.productosService.getProductos().subscribe({
      next: (data) => {
        this.productos.set(data || []);
        this.isLoading.set(false);
      },
      error: () => {
        this.errorMessage = 'No se pudo conectar con el servicio productos.';
        this.isLoading.set(false);
      },
    });
  }

  agregar(): void {
    this.router.navigate(['productos/add'], { relativeTo: this.activatedRoute.root });
  }

  agregarTp(): void {
    this.tpProductoForm.patchValue({
      nombre: '',
      descripcion: '',
      activo: null,
    });
    this.mostrarTpProducto.set(true);
  }

  editar(producto: Producto): void {
    this.router.navigate(['productos/editar', producto.id], {
      relativeTo: this.activatedRoute.root,
      state: { producto },
    });
  }

  addModalTpProducto(): void {
    const formValue = this.tpProductoForm.value;
    const data = {
      nombre: formValue.nombre,
      descripcion: formValue.descripcion,
      activo: formValue.activo,
    };

    this.tipoProductoService.addTpProducto(data).subscribe({
      next: (response: unknown) => {
        this.cerrarModalTpProducto();
        this.cerrarModalTpProducto();
      },
      error: (error: unknown) => {
        this.cerrarModalTpProducto();
        this.errorMessage = 'Ocurrio un error al guardar los datos';
      },
    });
  }
  

  cerrarModalTpProducto(): void {
    this.mostrarTpProducto.set(false);
  }

  eliminar(producto: Producto): void {
    this.productoSel = producto;
    this.mdlEliminaProducto.set(true);
  }
  closeMdlDelProducto(): void {
    this.mdlEliminaProducto.set(false);
  }

  delProducto(): void {
    this.productosService.delProducto(this.productoSel).subscribe({
      next: (data) => {
        this.isLoading.set(false);
        this.mdlEliminaProducto.set(false);
        this.cargarProductos();
      },
      error: () => {
        this.errorMessage = 'No se pudo conectar con el servicio productos.';
        this.isLoading.set(false);
      },
    });
  }
}
