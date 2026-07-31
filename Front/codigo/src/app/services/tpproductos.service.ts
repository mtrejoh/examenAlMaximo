import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';
import { getApiUrl } from '../config/api-config';

export interface TipoProducto {
  id: number;
  nombre: string;
  descripcion: string;
  activo: number;
}

@Injectable({
  providedIn: 'root',
})
export class TipoProductosService {
  constructor(private readonly http: HttpClient) {}

  getTipoProductos(): Observable<TipoProducto[]> {
    return this.http.get<TipoProducto[]>(getApiUrl('tpproductos'));
  }

  addTpProducto(tpProducto: Partial<TipoProducto> | Record<string, any>): Observable<TipoProducto> {
     return this.http.post<any>(getApiUrl('tpproductos'), tpProducto);
  }


  updTpProducto(tpProducto: Partial<TipoProducto> | Record<string, unknown>): Observable<any> {
    return this.http.put<any>(getApiUrl('tpproductos'), tpProducto);
  }

  delTpProducto(tpProducto: TipoProducto | Record<string, unknown>): Observable<any> {
    return this.http.delete<void>(`${getApiUrl('tpproductos')}/${tpProducto['id']}`);
  }
}
