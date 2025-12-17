import { HttpClient } from '@angular/common/http';
import { Injectable } from '@angular/core';
import { Observable } from 'rxjs';
import { SalaryModel } from '../models/salary';

@Injectable({
  providedIn: 'root'
})
export class SalaryService {
  private url: string = "http://localhost:8080/payrollApp/salary";

  constructor(private httpClient: HttpClient) { }

  getSalary(): Observable<any>{
    return this.httpClient.get(this.url);
  }

  getAvailableEmployeeIds(): Observable<number[]>{
    console.log(`${this.url}/available-employeeIds`);
    return this.httpClient.get<number[]>(`${this.url}/available-employeeIds`);
  }

  addSalary(request: SalaryModel): Observable<any>{
    return this.httpClient.post(this.url, request);
  }

  updateSalary(employeeId: number, request: SalaryModel): Observable<any>{
    console.log(this.url + "/" + employeeId);
    return this.httpClient.put(this.url + "/" + employeeId, request);
  }

  deleteSalary(employeeId: number): Observable<any>{
    return this.httpClient.delete(this.url + "/" + employeeId);
  }
}
