import { Component, OnInit, signal, inject } from '@angular/core';
import { CommonModule } from '@angular/common';
import { Router, ActivatedRoute } from '@angular/router';
import { TipoProductosService, TipoProducto } from '../../../services/tpproductos.service';
import { ReactiveFormsModule, FormBuilder, Validators } from '@angular/forms';


@Component({
  selector: 'app-tiposproducto',
  standalone: true,
  imports: [CommonModule, ReactiveFormsModule],
  templateUrl: './tiposproducto.html',
  styleUrl: './tiposproducto.css',
})
export class Tiposproducto  implements OnInit {
  tiposProducto = signal<TipoProducto[]>([]);
  isLoading = signal(false);
  errorMessage = '';
  mostrarTpProducto = signal(false);
  mdlEliminaProducto = signal(false);
  tipoProductoDel: TipoProducto | null = null;
  private readonly formBuilder = inject(FormBuilder);

  constructor(
    private readonly tipoProductosService: TipoProductosService,
    private readonly router: Router,
    private readonly activatedRoute: ActivatedRoute,
  ) {}

  tpProductoForm = this.formBuilder.group({
    id: [null as number | null], // Oculto, solo sirve para la edición
    nombre: [null as string | null, [Validators.required]],
    descripcion: [null as string | null, [Validators.required]],
    activo: 0,
  });

  ngOnInit(): void {
    this.cargarTiposProductos();
  }

  cargarTiposProductos(): void {
    this.isLoading.set(true);
    this.errorMessage = '';

    this.tipoProductosService.getTipoProductos().subscribe({
      next: (data) => {
        this.tiposProducto.set(data || []);
        this.isLoading.set(false);
        console.log(data);
      },
      error: () => {
        this.errorMessage = 'No se pudo conectar con el servicio tiposProducto.';
        this.isLoading.set(false);
      },
    });
  }

  agregar(): void {
   this.agregarTp();
  }

  agregarTp(): void {
    this.tpProductoForm.patchValue({
      nombre: '',
      descripcion: '',
      activo: 0,
    });
    this.mostrarTpProducto.set(true);
  }

  editar(tipoProducto: TipoProducto): void {
    this.tpProductoForm.patchValue({
      id: tipoProducto.id,
      nombre: tipoProducto.nombre,
      descripcion: tipoProducto.descripcion,
      activo: tipoProducto.activo,
    });
    this.mostrarTpProducto.set(true);
  }

  addModalTpProducto(): void {
    const formValue = this.tpProductoForm.value;
    const data = {
      id: formValue.id,
      nombre: formValue.nombre,
      descripcion: formValue.descripcion,
      activo: formValue.activo,
    };

    const request = formValue.id
      ? this.tipoProductosService.updTpProducto(data)
      : this.tipoProductosService.addTpProducto(data);

    request.subscribe({
      next: (response: unknown) => {
        this.cerrarModalTpProducto();
        this.cargarTiposProductos();
        console.log('tipo de producto guardado', response);
      },
      error: (error: unknown) => {
        this.cerrarModalTpProducto();
        this.errorMessage = 'Ocurrio un error al guardar los datos';
        console.error('Error guardando el tipo de producto:', error);
      },
    });
  }
  addTpProducto(): void {
    console.log('Agregar Tipo de producto');
  }

  cerrarModalTpProducto(): void {
    this.mostrarTpProducto.set(false);
  }

  eliminar(producto: TipoProducto): void {
    this.tipoProductoDel = producto;
    this.mdlEliminaProducto.set(true);
  }
  closeMdlDelProducto(): void {
    this.mdlEliminaProducto.set(false);
  }

  delProducto(): void {
    if (!this.tipoProductoDel) {
      return;
    }

    this.tipoProductosService.delTpProducto(this.tipoProductoDel).subscribe({
      next: (data) => {
        this.isLoading.set(false);
        console.log(data);
        this.mdlEliminaProducto.set(false);
        this.cargarTiposProductos();
      },
      error: () => {
        this.errorMessage = 'No se pudo conectar con el servicio tiposProducto.';
        this.isLoading.set(false);
      },
    });
  }
}
