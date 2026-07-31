import { Component, Input, Output, EventEmitter } from '@angular/core';
import { CommonModule } from '@angular/common';
import { RouterLink, RouterLinkActive } from '@angular/router';
import { Router } from '@angular/router';

@Component({
  selector: 'app-sidebar',
  standalone: true,
  imports: [CommonModule, RouterLink, RouterLinkActive],
  templateUrl: './sidebar.html',
  styleUrl: './sidebar.css',
})
export class Sidebar {
  mostrarModalSalir = false;
  
  constructor(private router: Router) {}

  @Input() collapsed = false;
  @Output() collapsedChange = new EventEmitter<boolean>();

  menu = [
    { text: 'Inicio', route: '/dashboard', icon: 'bi bi-house' },
    { text: 'Productos', route: '/productos', icon: 'bi bi-people' },
    { text: 'Proveedores', route: '/proveedores', icon: 'bi bi-person-badge' },
    { text: 'Tipos de Producto', route: '/tipoproducto', icon: 'bi bi-ticket-perforated' },
    { text: 'Distribuidores', route: '/distribuidores', icon: 'bi bi-ticket-perforated' },
  ];

  toggleSidebar() {
    this.collapsed = !this.collapsed;
    console.log(this.collapsed);
    this.collapsedChange.emit(this.collapsed);
  }

  salirMenu(event: Event): void {
    event.preventDefault();
  }

  confirmarSalir() {
    // Limpiar el rol del usuario en la sesión.
    sessionStorage.removeItem('userRole');
    this.closeModal('modalSalir', () => this.router.navigate(['/login']));
  }

  private closeModal(modalId: string, callback?: () => void): void {
    const modalEl = document.getElementById(modalId);
    if (!modalEl) {
      callback?.();
      return;
    }

    const bootstrap = (window as any).bootstrap;
    const hiddenHandler = () => {
      this.removeModalBackdrop();
      callback?.();
      modalEl.removeEventListener('hidden.bs.modal', hiddenHandler);
    };

    modalEl.addEventListener('hidden.bs.modal', hiddenHandler, { once: true });

    if (bootstrap?.Modal) {
      const instance = bootstrap.Modal.getInstance(modalEl) || new bootstrap.Modal(modalEl);
      instance.hide();
    } else {
      this.removeModalBackdrop();
      callback?.();
    }
  }

  private removeModalBackdrop(): void {
    document.body.classList.remove('modal-open');
    document.body.style.removeProperty('overflow');
    document.body.style.removeProperty('padding-right');
    // --------------------
    const backdrops = Array.from(document.querySelectorAll('.modal-backdrop'));
    backdrops.forEach((backdrop) => backdrop.remove());
  }
}
