import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { RouterModule } from '@angular/router';
import { ParentService } from '../../services/parent.service';
import { Parent } from '../../models/parent.model';

@Component({
  selector: 'app-parent-list',
  standalone: true,
  imports: [CommonModule, RouterModule],
  templateUrl: './parent-list.component.html',
  styleUrls: ['./parent-list.component.css']
})
export class ParentListComponent implements OnInit {
  parents: Parent[] = [];
  isLoading = true;

  constructor(private parentService: ParentService) {}

  ngOnInit(): void {
    this.loadParents();
  }

  loadParents(): void {
    this.isLoading = true;
    this.parentService.getParents().subscribe({
      next: (data) => {
        this.parents = data;
        this.isLoading = false;
      },
      error: (err) => {
        console.error('Error loading parents', err);
        this.isLoading = false;
      }
    });
  }

  deleteParent(id: number | undefined): void {
    if (!id) return;
    if (confirm('¿Está seguro de eliminar este registro de apoderado?')) {
      this.parentService.deleteParent(id).subscribe({
        next: () => {
          this.loadParents();
        },
        error: (err) => {
          console.error('Error deleting parent', err);
          alert('Hubo un error al eliminar el apoderado.');
        }
      });
    }
  }
}
