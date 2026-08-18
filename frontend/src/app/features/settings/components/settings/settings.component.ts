import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { SettingsService, MasterEntity } from '../../services/settings.service';

interface Catalog {
  id: string;
  name: string;
  endpoint: string;
}

@Component({
  selector: 'app-settings',
  standalone: true,
  imports: [CommonModule, FormsModule],
  templateUrl: './settings.component.html',
  styleUrls: ['./settings.component.css']
})
export class SettingsComponent implements OnInit {
  catalogs: Catalog[] = [
    { id: 'roles', name: 'Roles de Usuario', endpoint: 'master-roles' },
    { id: 'relationships', name: 'Parentescos', endpoint: 'master-relationships' },
    { id: 'student-statuses', name: 'Estados de Alumno', endpoint: 'master-student-statuses' },
    { id: 'contact-types', name: 'Tipos de Contacto', endpoint: 'master-contact-types' },
    { id: 'priorities', name: 'Prioridades de Contacto', endpoint: 'master-priorities' },
    { id: 'statuses', name: 'Estados Generales', endpoint: 'master-statuses' },
    { id: 'product-categories', name: 'Categorías de Productos', endpoint: 'master-product-categories' },
    { id: 'order-statuses', name: 'Estados de Pedido', endpoint: 'master-order-statuses' },
    { id: 'payment-methods', name: 'Métodos de Pago', endpoint: 'master-payment-methods' },
    { id: 'payment-statuses', name: 'Estados de Pago', endpoint: 'master-payment-statuses' }
  ];

  selectedCatalog: Catalog = this.catalogs[0];
  entities: MasterEntity[] = [];
  isLoading = false;
  
  newEntityName = '';
  editingEntityId: number | null = null;
  editingEntityName = '';

  constructor(private settingsService: SettingsService) {}

  ngOnInit(): void {
    this.loadEntities();
  }

  selectCatalog(catalog: Catalog): void {
    this.selectedCatalog = catalog;
    this.cancelEdit();
    this.newEntityName = '';
    this.loadEntities();
  }

  loadEntities(): void {
    this.isLoading = true;
    this.settingsService.getAll(this.selectedCatalog.endpoint).subscribe({
      next: (data) => {
        this.entities = data;
        this.isLoading = false;
      },
      error: (err) => {
        console.error('Error loading data', err);
        this.isLoading = false;
      }
    });
  }

  addEntity(): void {
    if (!this.newEntityName.trim()) return;
    
    this.settingsService.create(this.selectedCatalog.endpoint, { name: this.newEntityName }).subscribe({
      next: () => {
        this.newEntityName = '';
        this.loadEntities();
      },
      error: (err) => {
        console.error('Error creating', err);
        alert('Error al crear el registro.');
      }
    });
  }

  startEdit(entity: MasterEntity): void {
    if (entity.id) {
      this.editingEntityId = entity.id;
      this.editingEntityName = entity.name;
    }
  }

  cancelEdit(): void {
    this.editingEntityId = null;
    this.editingEntityName = '';
  }

  saveEdit(id: number): void {
    if (!this.editingEntityName.trim()) return;
    
    this.settingsService.update(this.selectedCatalog.endpoint, id, { name: this.editingEntityName }).subscribe({
      next: () => {
        this.cancelEdit();
        this.loadEntities();
      },
      error: (err) => {
        console.error('Error updating', err);
        alert('Error al actualizar el registro.');
      }
    });
  }

  deleteEntity(id: number | undefined): void {
    if (!id) return;
    if (confirm('¿Está seguro de eliminar este registro?')) {
      this.settingsService.delete(this.selectedCatalog.endpoint, id).subscribe({
        next: () => this.loadEntities(),
        error: (err) => {
          console.error('Error deleting', err);
          alert('No se puede eliminar. Es posible que esté en uso en otras partes del sistema.');
        }
      });
    }
  }
}
