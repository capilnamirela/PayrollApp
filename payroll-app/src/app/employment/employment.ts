import { AfterViewInit, Component, ViewChild} from '@angular/core';
import { EmploymentService } from '../services/employment.service';
import { EmploymentModel } from '../models/employment';
import { MatButtonModule } from '@angular/material/button';
import { MatTableDataSource, MatTableModule} from '@angular/material/table';
import { MatPaginator, MatPaginatorModule} from '@angular/material/paginator';
import { MatIconModule } from '@angular/material/icon';
import { AddEmployment } from '../add-employment/add-employment';
import { MatDialog } from '@angular/material/dialog';
import { RouterModule } from '@angular/router';


@Component({
  selector: 'app-employment',
  standalone: true,
  imports: [MatButtonModule, MatTableModule, MatPaginatorModule, MatIconModule, RouterModule],
  templateUrl: './employment.html',
  styleUrls: ['./employment.css', '../../styles/app-component.css']
})
export class Employment implements AfterViewInit{
 displayedColumns: string[] = ['EmployeeId', 'HireDate', 'Department', 'JobTitle',  'Actions'];
  dataSource = new MatTableDataSource<EmploymentModel>();
  
 
  @ViewChild(MatPaginator) paginator!: MatPaginator;
  

 constructor(private employmentService: EmploymentService, public dialog: MatDialog) {
    this.loadEmployment();
  }

  loadEmployment() {
    this.employmentService.getEmployment().subscribe(res => {
      this.dataSource.data = res.map((employment: any) => {
        return {
          employeeId: employment.employeeId,
          hireDate: employment.hireDate,
          department: employment.department,
          jobTitle: employment.jobTitle
          };
      });
    });
  }


  ngAfterViewInit() {
    this.dataSource.paginator = this.paginator;
     
  }
   

  openDialog(employment?: EmploymentModel): void {
    const dialogRef = this.dialog.open(AddEmployment, {
      width: '500px',
      backdropClass: 'custom-dialog-backdrop-class',
      panelClass: 'custom-dialog-panel-class',
      data: employment
    });

    dialogRef.afterClosed().subscribe(res => {
      if (!res) return;

      if (res.event === 'add') {
        this.employmentService.addEmployment(res.data).subscribe(() => {
          this.loadEmployment();
        });

      } else if (res.event === 'update' && employment) {
        this.employmentService.updateEmployment(employment.employeeId, res.data).subscribe(() => {
          this.loadEmployment();
        });
      }
    });
  }


  deleteEmployment(employeeId: number): void {
    this.employmentService.deleteEmployment(employeeId).subscribe(() => {
      this.loadEmployment();
    });
  }

}



 
  
