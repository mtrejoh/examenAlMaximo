import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';
import { getApiUrl } from '../config/api-config';
import { HttpParams } from '@angular/common/http';

export interface Producto {
  idproducto?: number;
  id?: number;
  idtipo?: number;
  clave?: string;
  producto?: string;
  nombre?: string;
  precio?: number;
  activo?: number;
}

@Injectable({
  providedIn: 'root',
})
export class ProductosService {
  constructor(private readonly http: HttpClient) {}

  getProductos(): Observable<Producto[]> {
    return this.http.get<Producto[]>(getApiUrl('productos'));
  }

  getBusProductos(producto: any): Observable<Producto[]> {
    // Convierte el objeto 'producto' a HttpParams
    let params = new HttpParams();
    Object.keys(producto).forEach((key) => {
      if (producto[key] !== null && producto[key] !== undefined) {
        params = params.set(key, producto[key]);
      }
    });
    return this.http.get<Producto[]>(getApiUrl('productosbus'), { params });
  }

  addProducto(producto: Record<string, unknown>): Observable<any> {
    return this.http.post<any>(getApiUrl('productos'), producto);
  }

  updProducto(producto: Record<string, unknown>): Observable<any> {
    return this.http.put<any>(getApiUrl('productos'), producto);
  }

  delProducto(producto: Record<string, unknown>): Observable<any> {
    return this.http.delete<void>(`${getApiUrl('productos')}/${producto['id']}`);
  }
}
