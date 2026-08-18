import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { RouterModule } from '@angular/router';
import { ProgramService } from '../../services/program.service';
import { Program } from '../../models/program.model';

@Component({
  selector: 'app-program-list',
  standalone: true,
  imports: [CommonModule, RouterModule],
  templateUrl: './program-list.component.html',
  styleUrls: ['./program-list.component.css']
})
export class ProgramListComponent implements OnInit {
  programs: Program[] = [];
  isLoading = true;

  constructor(private programService: ProgramService) {}

  ngOnInit(): void {
    this.loadPrograms();
  }

  loadPrograms(): void {
    this.isLoading = true;
    this.programService.getPrograms().subscribe({
      next: (data) => {
        this.programs = data;
        this.isLoading = false;
      },
      error: (err) => {
        console.error('Error loading programs', err);
        this.isLoading = false;
      }
    });
  }

  deleteProgram(id: number | undefined): void {
    if (!id) return;
    if (confirm('¿Está seguro de eliminar este programa?')) {
      this.programService.deleteProgram(id).subscribe({
        next: () => {
          this.loadPrograms();
        },
        error: (err) => {
          console.error('Error deleting program', err);
          alert('Hubo un error al eliminar el programa.');
        }
      });
    }
  }
}
