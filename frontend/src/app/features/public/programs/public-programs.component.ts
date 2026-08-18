import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { ProgramService } from '../../programs/services/program.service';
import { Program } from '../../programs/models/program.model';
import { RouterModule } from '@angular/router';

@Component({
  selector: 'app-public-programs',
  standalone: true,
  imports: [CommonModule, RouterModule],
  templateUrl: './public-programs.component.html',
  styleUrls: ['./public-programs.component.css']
})
export class PublicProgramsComponent implements OnInit {
  programs: Program[] = [];
  isLoading = true;

  constructor(private programService: ProgramService) {}

  ngOnInit(): void {
    this.programService.getPrograms().subscribe({
      next: (data) => {
        this.programs = data.filter(p => p.active);
        this.isLoading = false;
      },
      error: (err) => {
        console.error('Error loading programs', err);
        this.isLoading = false;
      }
    });
  }
}
