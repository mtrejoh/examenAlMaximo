import { Component } from '@angular/core';
import { RouterLink } from '@angular/router';

@Component({
  selector: 'app-dashboard',
  standalone: true,
  imports: [RouterLink],
  templateUrl: './dashboard.html',
  styleUrl: './dashboard.css',
})
export class Dashboard {
  imgCarrito: string = 'carrito.jpg';
  imgTipoProductos: string = 'tipoproducto.jpg';
  imgProveedor: string = 'proveedores.jpg';
}
