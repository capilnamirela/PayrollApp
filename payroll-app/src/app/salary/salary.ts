import { AfterViewInit, Component, ViewChild} from '@angular/core';
import { SalaryService } from '../services/salary.service';
import { SalaryModel } from '../models/salary';
import { MatButtonModule } from '@angular/material/button';
import { MatTableDataSource, MatTableModule} from '@angular/material/table';
import { MatPaginator, MatPaginatorModule} from '@angular/material/paginator';
import { MatIconModule } from '@angular/material/icon';
import { AddSalary } from '../add-salary/add-salary';
import { MatDialog } from '@angular/material/dialog';
import { Router, RouterModule } from '@angular/router';


@Component({
  selector: 'app-salary',
  standalone: true,
  imports: [MatButtonModule, MatTableModule, MatPaginatorModule,  MatIconModule, RouterModule],
  templateUrl: './salary.html',
  styleUrls: ['./salary.css','../../styles/app-component.css']
})
export class Salary implements AfterViewInit{
 displayedColumns: string[] = ['EmployeeId', 'BaseSalary', 'OtherBenefits', 
  'MealVouchers', 'ValidFrom', 'ValidTo',  'Actions'];
  dataSource = new MatTableDataSource<SalaryModel>();
  
 
  @ViewChild(MatPaginator) paginator!: MatPaginator;
  

 constructor(private salaryService: SalaryService, public dialog: MatDialog, private router:Router) {
    this.loadSalary();
  }

  loadSalary() {
    this.salaryService.getSalary().subscribe(res => {
      this.dataSource.data = res.map((salary: any) => {
        return {
          employeeId: salary.employeeId,
          baseSalary: salary.baseSalary,
          otherBenefits: salary.otherBenefits,
          mealVouchers: salary.mealVouchers,
          validFrom: salary.validFrom,
          validTo: salary.validTo
          };
      });
    });
  }

  openPayslip(employeeId: number) {
  this.router.navigate(['/payrollApp/salary/payslips', employeeId]);
}

  ngAfterViewInit() {
    this.dataSource.paginator = this.paginator;
     
  }
   

  openDialog(salary?: SalaryModel): void {
    const dialogRef = this.dialog.open(AddSalary, {
      width: '500px',
      backdropClass: 'custom-dialog-backdrop-class',
      panelClass: 'custom-dialog-panel-class',
      data: salary
    });

    dialogRef.afterClosed().subscribe(res => {
      if (!res) return;

      if (res.event === 'add') {
        this.salaryService.addSalary(res.data).subscribe(() => {
          this.loadSalary();
        });

      } else if (res.event === 'update' && salary) {
        this.salaryService.updateSalary(salary.employeeId, res.data).subscribe(() => {
          this.loadSalary();
        });
      }
    });
  }


  deleteSalary(employeeId: number): void {
    this.salaryService.deleteSalary(employeeId).subscribe(() => {
      this.loadSalary();
    });
  }

}



 
  
