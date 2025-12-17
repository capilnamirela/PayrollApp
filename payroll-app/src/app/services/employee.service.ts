import { HttpClient } from '@angular/common/http';
import { Injectable } from '@angular/core';
import { Observable } from 'rxjs';
import { EmployeeModel } from '../models/employee';

@Injectable({
  providedIn: 'root'
})
export class EmployeeService {
  private url: string = "http://localhost:8080/payrollApp/employee";

  constructor(private httpClient: HttpClient) { }

  getEmployee(): Observable<any>{
    return this.httpClient.get(this.url);
  }

  addEmployee(request: EmployeeModel): Observable<any>{
    return this.httpClient.post(this.url, request);
  }

  updateEmployee(employeeId: number, request: EmployeeModel): Observable<any>{
    console.log(this.url + "/" + employeeId);
    return this.httpClient.put(this.url + "/" + employeeId, request);
  }

  deleteEmployee(employeeId: number): Observable<any>{
    return this.httpClient.delete(this.url + "/" + employeeId);
  }
}
