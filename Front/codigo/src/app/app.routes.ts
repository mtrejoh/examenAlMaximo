import { Distribuidor } from './services/distribuidores.service';
import { Routes } from '@angular/router';
import { Addproductos } from './pages/productos/addproductos/addproductos';
import { Productos } from './pages/productos/productos/productos';
import { Layout } from './componentes/layout/layout';
import { Dashboard } from './pages/dashboard/dashboard';
import { Lstproveedores } from './pages/proveedores/lstproveedores/lstproveedores';
import { Tiposproducto } from './pages/productos/tiposproducto/tiposproducto';
import { Lstdistribuidores } from './pages/proveedores/lstdistribuidores/lstdistribuidores';

export const routes: Routes = [
  {
    path: '',
    component: Layout,
    children: [
      { path: 'dashboard', component: Dashboard },
      { path: 'productos', component: Productos },
      { path: 'productos/add', component: Addproductos },
      { path: 'productos/editar/:id', component: Addproductos },
      { path: 'proveedores', component: Lstproveedores },
      { path: 'tipoproducto', component: Tiposproducto },
      { path: 'distribuidores', component: Lstdistribuidores },
      { path: '', redirectTo: 'dashboard', pathMatch: 'full' },
    ],
  },
  { path: '**', redirectTo: 'dashboard' },
];
