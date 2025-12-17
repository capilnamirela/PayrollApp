import { HttpClient } from '@angular/common/http';
import { Injectable } from '@angular/core';
import { Observable } from 'rxjs';
import { BankAccountModel } from '../models/bankAccount';

@Injectable({
  providedIn: 'root'
})
export class BankAccountService {
  private url: string = "http://localhost:8080/payrollApp/bankAccount";

  constructor(private httpClient: HttpClient) { }

  getBankAccount(): Observable<any>{
    return this.httpClient.get(this.url);
  }

  getAvailableEmployeeIds(): Observable<number[]>{
    console.log(`${this.url}/available-employeeIds`);
    return this.httpClient.get<number[]>(`${this.url}/available-employeeIds`);
  }

  addBankAccount(request: BankAccountModel): Observable<any>{
    return this.httpClient.post(this.url, request);
  }

  updateBankAccount(employeeId: number, request: BankAccountModel): Observable<any>{
    console.log(this.url + "/" + employeeId);
    return this.httpClient.put(this.url + "/" + employeeId, request);
  }

  deleteBankAccount(employeeId: number): Observable<any>{
    return this.httpClient.delete(this.url + "/" + employeeId);
  }
}
