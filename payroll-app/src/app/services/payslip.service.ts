import { HttpClient } from '@angular/common/http';
import { Injectable } from '@angular/core';
import { Observable } from 'rxjs';

@Injectable({
  providedIn: 'root'
})
export class PayslipService {
  
private url: string = "http://localhost:8080/payrollApp/salary/payslips";

constructor(private httpClient: HttpClient) { }

getPayslips(): Observable<any[]> {
  return this.httpClient.get<any[]>(this.url);
}


getPayslipById(employeeId: number): Observable<any> {
    return this.httpClient.get<any>(`${this.url}/${employeeId}`);
  }
}
