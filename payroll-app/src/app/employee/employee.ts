import { AfterViewInit, Component, ViewChild} from '@angular/core';
import { EmployeeService } from '../services/employee.service';
import { EmployeeModel } from '../models/employee';
import { MatButtonModule } from '@angular/material/button';
import { MatTableDataSource, MatTableModule} from '@angular/material/table';
import { MatPaginator, MatPaginatorModule} from '@angular/material/paginator';
import { MatIconModule } from '@angular/material/icon';
import { AddEmployee } from '../add-employee/add-employee';
import { MatDialog } from '@angular/material/dialog';
import { RouterModule } from '@angular/router';


@Component({
  selector: 'app-employee',
  standalone: true,
  imports: [MatButtonModule, MatTableModule, MatPaginatorModule,  MatIconModule, RouterModule],
  templateUrl: './employee.html',
  styleUrls: ['./employee.css', '../../styles/app-component.css'],
})
export class Employee implements AfterViewInit{
 displayedColumns: string[] = ['EmployeeId', 'FirstName', 'LastName', 'NationalId', 'Address', 'MinorChildren', 'Actions'];
  dataSource = new MatTableDataSource<EmployeeModel>();
  
 
  @ViewChild(MatPaginator) paginator!: MatPaginator;
  
 constructor(private employeeService: EmployeeService, public dialog: MatDialog) {
    this.loadEmployees();
  }

  loadEmployees() {
    this.employeeService.getEmployee().subscribe(res => {
      this.dataSource.data = res.map((employee: any) => {
        return {
          employeeId: employee.employeeId,
          firstName: employee.firstName,
          lastName: employee.lastName,
          nationalId: employee.nationalId,
          address: employee.address,
          minorChildren: employee.minorChildren
        };
      });
    });
  }

  ngAfterViewInit() {
    this.dataSource.paginator = this.paginator;     
  }  

  openDialog(employee?: EmployeeModel): void {
    const dialogRef = this.dialog.open(AddEmployee, {
      width: '500px',
      backdropClass: 'custom-dialog-backdrop-class',
      panelClass: 'custom-dialog-panel-class',
      data: employee
    });

    dialogRef.afterClosed().subscribe(res => {
      if (!res) return;

      if (res.event === 'add') {
        this.employeeService.addEmployee(res.data).subscribe(() => {
          this.loadEmployees();
        });

      } else if (res.event === 'update' && employee) {
        this.employeeService.updateEmployee(employee.employeeId, res.data).subscribe(() => {
          this.loadEmployees();
        });
      }
    });
  }


  deleteEmployee(employeeId: number): void {
    this.employeeService.deleteEmployee(employeeId).subscribe(() => {
      this.loadEmployees();
    });
  }

}



 
  
