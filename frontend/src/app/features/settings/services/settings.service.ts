import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';
import { ApiConfig } from '../../../core/config/api.config';

export interface MasterEntity {
  id?: number;
  name: string;
}

@Injectable({
  providedIn: 'root'
})
export class SettingsService {
  private baseUrl = ApiConfig.baseUrl + '/master';

  constructor(private http: HttpClient) {}

  getAll(endpoint: string): Observable<MasterEntity[]> {
    return this.http.get<MasterEntity[]>(`${this.baseUrl}/${endpoint}`);
  }

  create(endpoint: string, entity: MasterEntity): Observable<MasterEntity> {
    return this.http.post<MasterEntity>(`${this.baseUrl}/${endpoint}`, entity);
  }

  update(endpoint: string, id: number, entity: MasterEntity): Observable<MasterEntity> {
    return this.http.put<MasterEntity>(`${this.baseUrl}/${endpoint}/${id}`, entity);
  }

  delete(endpoint: string, id: number): Observable<void> {
    return this.http.delete<void>(`${this.baseUrl}/${endpoint}/${id}`);
  }
}
