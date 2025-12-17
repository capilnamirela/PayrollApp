import { HttpClient } from '@angular/common/http';
import { Injectable } from '@angular/core';
import { Observable } from 'rxjs';
import { EmploymentModel } from '../models/employment';

@Injectable({
  providedIn: 'root'
})
export class EmploymentService {
  [x: string]: any;
  private url: string = "http://localhost:8080/payrollApp/employment";

  constructor(private httpClient: HttpClient) { }

  getEmployment(): Observable<any>{
    return this.httpClient.get(this.url);
  }

  getAvailableEmployeeIds(): Observable<number[]>{
    console.log(`${this.url}/available-employeeIds`);
    return this.httpClient.get<number[]>(`${this.url}/available-employeeIds`);
  }

  addEmployment(request: EmploymentModel): Observable<any>{
    return this.httpClient.post(this.url, request);
  }

  updateEmployment(employeeId: number, request: EmploymentModel): Observable<any>{
    console.log(this.url + "/" + employeeId);
    return this.httpClient.put(this.url + "/" + employeeId, request);
  }

  deleteEmployment(employeeId: number): Observable<any>{
    return this.httpClient.delete(this.url + "/" + employeeId);
  }
}
