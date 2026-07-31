import { DistribuidoresService, Distribuidor } from './../../../services/distribuidores.service';
import { Component, OnInit, signal, inject } from '@angular/core';
import { CommonModule } from '@angular/common';
import { Router, ActivatedRoute } from '@angular/router';
import { ProductosService, Producto } from '../../../services/productos.service';
import { ReactiveFormsModule, FormBuilder, Validators } from '@angular/forms';
import { ProveedorService, Proveedor } from '../../../services/proveedor.service';
import { TipoProductosService, TipoProducto } from '../../../services/tpproductos.service';

@Component({
  selector: 'app-lstdistribuidores',
  standalone: true,
  imports: [CommonModule, ReactiveFormsModule],
  templateUrl: './lstdistribuidores.html',
  styleUrl: './lstdistribuidores.css',
})
export class Lstdistribuidores {
  distribuidor = signal<Distribuidor[]>([]);
  productos = signal<Producto[]>([]);
  proveedores = signal<Proveedor[]>([]);
  tiposProducto = signal<TipoProducto[]>([]);
  filteredProductos = signal<Producto[]>([]);
  isLoading = signal(false);
  errorMessage = '';
  verAddProveedor = signal(false);
  mdlBuscaProducto = signal(false);
  mdlEliminaProducto = signal(false);
  mdlAddProveedor = signal(false);
  productoSel: any;
  distribuidorSel: any;
  private readonly formBuilder = inject(FormBuilder);

  searchForm = this.formBuilder.group({
    clave: [''],
    nombre: [''],
    tipoProducto: [''],
    activo: [0],
  });

  proveedoresForm = this.formBuilder.group({
    id: [null as string | null], // Oculto, solo sirve para la edición
    producto: [null as string | null],
    proveedor: [null as string | null],
    precio: [null as string | null],
    nombre: [null as string | null, [Validators.required]],
    clave: [null as string | null, [Validators.required]],
    activo: 0,
  });

  constructor(
    private readonly tipoProductosService: TipoProductosService,
    private readonly productosService: ProductosService,
    private readonly distribuidorService: DistribuidoresService,
    private readonly proveedorService: ProveedorService,
  ) {
    this.cargarProveedores();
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

  cargarProveedores(): void {
    this.isLoading.set(true);
    this.errorMessage = '';

    this.proveedorService.getProveedor().subscribe({
      next: (data) => {
        this.proveedores.set(data || []);
        this.isLoading.set(false);
        console.log(data);
      },
      error: () => {
        this.errorMessage = 'No se pudo conectar con el servicio proveedores.';
        this.isLoading.set(false);
      },
    });
  }

  filtroProductos(): void {
    this.verAddProveedor.set(false);
    const value = this.searchForm.value;

    const claveFilter = value.clave?.toString().trim().toLowerCase() || '';
    const nombreFilter = value.nombre?.toString().trim().toLowerCase() || '';
    const tipoFilter = value.tipoProducto?.toString().trim().toLowerCase() || '';
    const isActivoFilter = value.activo === 1 ? 1 : 0;

    // Creamos el objeto de filtros
    const filtros = {
      clave: claveFilter,
      nombre: nombreFilter,
      tipo: tipoFilter,
      activo: isActivoFilter,
    };
    this.productoSel = null;
    this.productosService.getBusProductos(filtros).subscribe({
     
      next: (data) => {
        this.productos.set(data || []);
        if (data.length > 1) {
          this.mdlBuscaProducto.set(true);
        } else {
          this.productoSel = data.length ? data[0] : null;
          console.log( this.productoSel);
          this.distribuidor.set([]);
          if (data.length > 0) {
            this.cargaDistribuidores();
          } else {
            this.errorMessage = 's';
          }
        }
        this.isLoading.set(false);
      },
      error: () => {
        this.errorMessage = 'No se pudo conectar con el servicio productos.';
        this.isLoading.set(false);
      },
    });
  }

  /** Operaciones del Model en caso de que existan mas de dos productos */
  closeMdlProductos(): void {
    this.mdlBuscaProducto.set(false);
  }
  selMdlProductos(producto: any): void {
    this.mdlBuscaProducto.set(false);
    this.productoSel = producto;
    console.log( this.productoSel);
    this.cargaDistribuidores();
  }

  /** Limpieza de los filtros*/
  clearFilters(): void {
    this.verAddProveedor.set(false);
    this.searchForm.reset({ clave: '', nombre: '', tipoProducto: '', activo: 0 });
    this.filteredProductos.set(this.productos());
  }

  cargaDistribuidores(): void {

    this.isLoading.set(true);
    this.errorMessage = '';
    const idproducto = this.productoSel?.id ?? 0;
    this.distribuidorService.getDistribuidor(idproducto).subscribe({
      next: (data) => {
        this.distribuidor.set(data || []);
        this.verAddProveedor.set(true);
        this.isLoading.set(false);
      },
      error: () => {
        this.verAddProveedor.set(false);
        this.errorMessage = 'No se pudo conectar con el servicio productos.';
        this.isLoading.set(false);
      },
    });
  }

  openMdlProveedor(): void {
    this.proveedoresForm.patchValue({
      id: '0',
      producto: '',
      proveedor: '',
      precio: '',
      nombre: '',
      clave: '',
      activo: 0,
    });
    this.mdlAddProveedor.set(true);
  }
  closeMdlProveedor(): void {
    this.mdlAddProveedor.set(false);
  }

  guardaProveedorProducto(): void {
    const formValue = this.proveedoresForm.value;
    const data = {
      id: formValue.id ? String(formValue.id) : '',
      nombre: formValue.nombre ?? '',
      clave: formValue.clave ?? '',
      producto: this.productoSel?.id ? String(this.productoSel.id) : '',
      proveedor: formValue.proveedor ? String(formValue.proveedor) : '',
      precio: formValue.precio ? String(formValue.precio) : '',
      activo: formValue.activo ? '1' : '0',
    } as Distribuidor;

    const request = formValue.id
      ? this.distribuidorService.updDistribuidor(data)
      : this.distribuidorService.addDistribuidor(data);

    request.subscribe({
      next: (response: unknown) => {
        this.closeMdlProveedor();
        console.log('tipo de producto guardado', response);
        this.cargaDistribuidores();
      },
      error: (error: unknown) => {
        this.closeMdlProveedor();
        this.errorMessage = 'Ocurrio un error al guardar los datos';
        console.error('Error guardando el tipo de producto:', error);
      },
    });
  }

  editProveedorDis(datDistribuidor: Distribuidor): void {
    console.log(datDistribuidor);
    this.proveedoresForm.patchValue({
      id: datDistribuidor?.id,
      producto: datDistribuidor?.idtipo,
      proveedor: datDistribuidor?.proveedor,
      precio: datDistribuidor?.precio,
      clave: datDistribuidor?.clave,
      activo: datDistribuidor?.activo ? 1 : 0,
    });
    this.mdlAddProveedor.set(true);
  }

  /** Eliminacion de Distribuidor */
  showMdlProdProveedor(datDistribuidor: Distribuidor): void {
    this.distribuidorSel = datDistribuidor;
    this.mdlEliminaProducto.set(true);
  }

  closeMdlProdProveedor(): void {
    this.mdlEliminaProducto.set(false);
  }

  delProdProveedor(): void {
    console.log( this.distribuidorSel);
    if (!this.distribuidorSel) {
      return;
    }

    this.distribuidorService.delDistribuidor(this.distribuidorSel).subscribe({
      next: (data) => {
        this.isLoading.set(false);
        console.log(data);
        this.mdlEliminaProducto.set(false);
        this.cargaDistribuidores();
      },
      error: () => {
        this.errorMessage = 'No se pudo conectar con el servicio tiposProducto.';
        this.isLoading.set(false);
      },
    });
  }
}
