import { DistribuidoresService, Distribuidor } from './../../../services/distribuidores.service';
import { Component, OnInit, signal, inject } from '@angular/core';
import { CommonModule } from '@angular/common';
import { ProveedorService, Proveedor } from '../../../services/proveedor.service';
import { ReactiveFormsModule, FormBuilder, Validators } from '@angular/forms';

@Component({
  selector: 'app-lstproveedores',
  standalone: true,
  imports: [CommonModule, ReactiveFormsModule],
  templateUrl: './lstproveedores.html',
  styleUrl: './lstproveedores.css',
})
export class Lstproveedores {
  proveedores = signal<Proveedor[]>([]);
  mdlAddProveedor = signal(false);
  mdlEliminaProveedor = signal(false);
  isLoading = signal(false);
  errorMessage = '';
  proveedorSel: any;
  titulo = signal('Agregar Proveedor');
  private readonly formBuilder = inject(FormBuilder);

  constructor(private readonly proveedorService: ProveedorService) {
    this.cargarProveedores();
  }

  proveedoresForm = this.formBuilder.group({
    id: [null as number | null], // Oculto, solo sirve para la edición
    nombre: [null as string | null, [Validators.required]],
    descripcion: [null as string | null, [Validators.required]],
  });

  cargarProveedores(): void {
    this.isLoading.set(true);
    this.errorMessage = '';

    this.proveedorService.getProveedor().subscribe({
      next: (data) => {
        this.proveedores.set(data || []);
        this.isLoading.set(false);
      },
      error: () => {
        this.errorMessage = 'No se pudo conectar con el servicio proveedores.';
        this.isLoading.set(false);
      },
    });
  }

  openMdlProveedor(): void {
    this.titulo.set('Alta de Proveedor');
    this.proveedoresForm.patchValue({
      id: 0,
      nombre: '',
      descripcion: '',
    });
    this.mdlAddProveedor.set(true);
  }
  closeMdlProveedor(): void {
    this.mdlAddProveedor.set(false);
  }

  addModalTpProducto(): void {
    const formValue = this.proveedoresForm.value;
    const data = {
      id: formValue.id,
      nombre: formValue.nombre,
      descripcion: formValue.descripcion,
    };

    const request = formValue.id
      ? this.proveedorService.addProveedor(data)
      : this.proveedorService.updProveedor(data);

    request.subscribe({
      next: (response: unknown) => {
        this.closeMdlProveedor();
        this.cargarProveedores();
      },
      error: (error: unknown) => {
        this.closeMdlProveedor();
        this.errorMessage = 'Ocurrio un error al guardar los datos';
        console.error('Error guardando el tipo de producto:', error);
      },
    });
  }

  openMdlEditProveedor(proveedor: Proveedor): void {
    console.log(proveedor);
    if (proveedor.id !== 0) {
      this.titulo.set('Editar informacion de Proveedor');
    }
    this.proveedoresForm.patchValue({
      id: proveedor.id,
      nombre: proveedor.nombre,
      descripcion: proveedor.descripcion,
    });

    this.mdlAddProveedor.set(true);
  }

  openMdlDelProveedor(proveedor: Proveedor): void {
    this.proveedorSel = proveedor;
    this.mdlEliminaProveedor.set(true);
  }

  closeMdlDelProveedor(): void {
    this.mdlEliminaProveedor.set(false);
  }

  eliminaProveedor(): void {
    this.isLoading.set(true);
    this.errorMessage = '';
    this.mdlEliminaProveedor.set(false);
    this.proveedorService.delProveedor(this.proveedorSel).subscribe({
      next: (data) => {
        this.isLoading.set(false);
        this.cargarProveedores();
      },
      error: () => {
        this.errorMessage = 'No se pudo conectar con el servicio productos.';
        this.isLoading.set(false);
      },
    });
  }
}
