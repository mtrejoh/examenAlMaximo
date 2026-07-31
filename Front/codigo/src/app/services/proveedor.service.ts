import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';
import { getApiUrl } from '../config/api-config';
import { HttpParams } from '@angular/common/http';

export interface Proveedor {
  id?: number;
  nombre?: string;
  descripcion?: string;
}

@Injectable({
  providedIn: 'root',
})
export class ProveedorService {
  constructor(private readonly http: HttpClient) {}

  getProveedor(): Observable<Proveedor[]> {
    return this.http.get<Proveedor[]>(getApiUrl('proveedor'));
  }

  addProveedor(proveedor: Record<string, unknown>): Observable<any> {
    return this.http.post<any>(getApiUrl('proveedor'), proveedor);
  }

  updProveedor(proveedor: Record<string, unknown>): Observable<any> {
    return this.http.put<any>(getApiUrl('proveedor'), proveedor);
  }

  delProveedor(proveedor: Record<string, unknown>): Observable<any> {
    return this.http.delete<void>(`${getApiUrl('proveedor')}/${proveedor['id']}`);
  }
}
