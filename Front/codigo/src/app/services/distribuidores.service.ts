import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';
import { getApiUrl } from '../config/api-config';
import { HttpParams } from '@angular/common/http';

export interface Distribuidor {
  idproducto?: string;
  id?: string;
  idtipo?: string;
  clave?: string;
  producto?: string;
  proveedor?: string;
  nomprovedor?: string;
  nomproducto?: string;
  precio?: string;
  activo?: string;
}

@Injectable({
  providedIn: 'root',
})
export class DistribuidoresService {
  constructor(private readonly http: HttpClient) {}

  getDistribuidor(idproducto: number): Observable<Distribuidor[]> {
    // Convierte el objeto 'producto' a HttpParams
    let params = new HttpParams();
    params = params.append('id', idproducto);
    
    return this.http.get<Distribuidor[]>(getApiUrl('distribuidor'), { params });
  }

  addDistribuidor(distribuidor: Partial<Distribuidor>): Observable<any> {
    return this.http.post<any>(getApiUrl('distribuidor'), distribuidor);
  }

  updDistribuidor(distribuidor: Distribuidor): Observable<any> {
    return this.http.put<any>(getApiUrl('distribuidor'), distribuidor);
  }
  
  delDistribuidor(distribuidor: Record<string, unknown>): Observable<any> {
    return this.http.delete<void>(`${getApiUrl('distribuidor')}/${distribuidor['id']}`);
  }
}
