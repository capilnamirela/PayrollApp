import { HttpClient } from '@angular/common/http';
import { Injectable } from '@angular/core';
import { Observable } from 'rxjs';
import { ContractModel } from '../models/contract';

@Injectable({
  providedIn: 'root'
})
export class ContractService {
  private url: string = "http://localhost:8080/payrollApp/contract";

  constructor(private httpClient: HttpClient) { }

  getContract(): Observable<any>{
    return this.httpClient.get(this.url);
  }

  getAvailableEmployeeIds(): Observable<number[]>{
    console.log(`${this.url}/available-employeeIds`);
    return this.httpClient.get<number[]>(`${this.url}/available-employeeIds`);
  }

  addContract(request: ContractModel): Observable<any>{
    return this.httpClient.post(this.url, request);
  }

  updateContract(employeeId: number, request: ContractModel): Observable<any>{
    console.log(this.url + "/" + employeeId);
    return this.httpClient.put(this.url + "/" + employeeId, request);
  }

  deleteContract(employeeId: number): Observable<any>{
    return this.httpClient.delete(this.url + "/" + employeeId);
  }
}
