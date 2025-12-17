import { AfterViewInit, Component, ViewChild} from '@angular/core';
import { TimesheetService } from '../services/timesheet.service';
import { TimesheetModel } from '../models/timesheet';
import { MatButtonModule } from '@angular/material/button';
import { MatTableDataSource, MatTableModule} from '@angular/material/table';
import { MatPaginator, MatPaginatorModule} from '@angular/material/paginator';
import { MatIconModule } from '@angular/material/icon';
import { AddTimesheet } from '../add-timesheet/add-timesheet';
import { MatDialog } from '@angular/material/dialog';
import { RouterModule } from '@angular/router';


@Component({
  selector: 'app-timesheet',
  standalone: true,
  imports: [MatButtonModule, MatTableModule, MatPaginatorModule,  MatIconModule, RouterModule],
  templateUrl: './timesheet.html',
  styleUrls: ['./timesheet.css', '../../styles/app-component.css']
})
export class Timesheet implements AfterViewInit{
 displayedColumns: string[] = ['EmployeeId', 'TotalWorkingDays', 'DaysWorked', 'DaysLeavePaid', 'DaysLeaveUnpaid', 'Actions'];
  dataSource = new MatTableDataSource<TimesheetModel>();
  
 
  @ViewChild(MatPaginator) paginator!: MatPaginator;
  

 constructor(private timesheetService: TimesheetService, public dialog: MatDialog) {
    this.loadTimesheet();
  }

  loadTimesheet() {
    this.timesheetService.getTimesheet().subscribe(res => {
      this.dataSource.data = res.map((timesheet: any) => {
        return {
          employeeId: timesheet.employeeId,
          totalWorkingDays: timesheet.totalWorkingDays,
          daysWorked: timesheet.daysWorked,
          daysLeavePaid: timesheet.daysLeavePaid,
          daysLeaveUnpaid: timesheet.daysLeaveUnpaid
          };
      });
    });
  }


  ngAfterViewInit() {
    this.dataSource.paginator = this.paginator;
     
  }
   

  openDialog(timesheet?: TimesheetModel): void {
    const dialogRef = this.dialog.open(AddTimesheet, {
      width: '500px',
      backdropClass: 'custom-dialog-backdrop-class',
      panelClass: 'custom-dialog-panel-class',
      data: timesheet
    });

    dialogRef.afterClosed().subscribe(res => {
      if (!res) return;

      if (res.event === 'add') {
        this.timesheetService.addTimesheet(res.data).subscribe(() => {
          this.loadTimesheet();
        });

      } else if (res.event === 'update' && timesheet) {
        this.timesheetService.updateTimesheet(timesheet.employeeId, res.data).subscribe(() => {
          this.loadTimesheet();
        });
      }
    });
  }


  deleteTimesheet(employeeId: number): void {
    this.timesheetService.deleteTimesheet(employeeId).subscribe(() => {
      this.loadTimesheet();
    });
  }

}



 
  

