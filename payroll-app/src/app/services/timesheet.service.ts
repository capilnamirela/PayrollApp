import { HttpClient } from '@angular/common/http';
import { Injectable } from '@angular/core';
import { Observable } from 'rxjs';
import { TimesheetModel } from '../models/timesheet';

@Injectable({
  providedIn: 'root'
})
export class TimesheetService {
  private url: string = "http://localhost:8080/payrollApp/timesheet";

  constructor(private httpClient: HttpClient) { }

  getTimesheet(): Observable<any>{
    return this.httpClient.get(this.url);
  }

  getAvailableEmployeeIds(): Observable<number[]>{
    console.log(`${this.url}/available-employeeIds`);
    return this.httpClient.get<number[]>(`${this.url}/available-employeeIds`);
  }

  addTimesheet(request: TimesheetModel): Observable<any>{
    return this.httpClient.post(this.url, request);
  }

  updateTimesheet(employeeId: number, request: TimesheetModel): Observable<any>{
    console.log(this.url + "/" + employeeId);
    return this.httpClient.put(this.url + "/" + employeeId, request);
  }

  deleteTimesheet(employeeId: number): Observable<any>{
    return this.httpClient.delete(this.url + "/" + employeeId);
  }
}
