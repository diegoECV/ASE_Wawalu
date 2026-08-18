import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';
import { ApiConfig } from '../../../core/config/api.config';

export interface DashboardMetrics {
  totalStudents: number;
  totalEnrollments: number;
  totalRevenue: number;
  openSupportTickets: number;
}

@Injectable({
  providedIn: 'root'
})
export class DashboardService {
  private apiUrl = ApiConfig.baseUrl + ApiConfig.endpoints.metrics;

  constructor(private http: HttpClient) {}

  getMetrics(): Observable<DashboardMetrics> {
    return this.http.get<DashboardMetrics>(this.apiUrl);
  }
}
