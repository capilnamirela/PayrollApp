import { Component, Inject, OnInit, ChangeDetectorRef } from '@angular/core';
import { FormGroup, FormControl, Validators, ReactiveFormsModule, AbstractControl, ValidationErrors } from '@angular/forms';
import { MAT_DIALOG_DATA, MatDialogRef } from '@angular/material/dialog';
import { MatButtonModule } from '@angular/material/button';
import { MatInputModule } from '@angular/material/input';
import { MatDividerModule } from '@angular/material/divider';
import { MatSelectModule } from '@angular/material/select';
import { MatOptionModule } from '@angular/material/core';
import { CommonModule } from '@angular/common';

import { TimesheetModel } from '../models/timesheet';
import { TimesheetService } from '../services/timesheet.service';
import { FormErrorComponent } from '../form-error/form-error';


@Component({
  selector: 'app-add-employee',
  standalone: true,
  imports: [MatButtonModule, MatInputModule, ReactiveFormsModule, MatDividerModule, FormErrorComponent,
    MatSelectModule, MatOptionModule, CommonModule ],
  templateUrl: './add-timesheet.html',
  styleUrls: ['./add-timesheet.css','../../styles/add-component.css'],
})
export class AddTimesheet implements OnInit{

  addingTimesheet: FormGroup;
  availableEmployeeIds: number[] = [];
  loadingIds: boolean = true;


  constructor(
    public dialogRef: MatDialogRef<AddTimesheet>,
    @Inject(MAT_DIALOG_DATA) public data: TimesheetModel | null,
    private timesheetService: TimesheetService,
    private cdr: ChangeDetectorRef
   ) {    
    this.addingTimesheet = new FormGroup({
      employeeId: new FormControl(data?.employeeId??'', Validators.required),
      totalWorkingDays: new FormControl(data?.totalWorkingDays??'', [Validators.required, Validators.min(0)]),
      daysWorked: new FormControl(data?.daysWorked??'', [Validators.required, Validators.min(0)]),
      daysLeavePaid: new FormControl(data?.daysLeavePaid??'', [Validators.required, Validators.min(0)]),
      daysLeaveUnpaid: new FormControl(data?.daysLeaveUnpaid??'', [Validators.required, Validators.min(0)])
      }, {validators: workingDaysValidator});
    
      if (data) {
      this.addingTimesheet.get('employeeId')?.disable();
      this.loadingIds = false;
    }


     function workingDaysValidator(control: AbstractControl): ValidationErrors | null {
        const total = control.get('totalWorkingDays')?.value;
        const worked = control.get('daysWorked')?.value;
        const paid = control.get('daysLeavePaid')?.value;
        const unpaid = control.get('daysLeaveUnpaid')?.value;

        if (total == null || worked == null || paid == null || unpaid == null) {
            return null;
        }

        return worked + paid + unpaid <= total
            ? null
        : { totalMismatch: true };
      }
  }  

  ngOnInit(): void {
    if (!this.data) { 
      this.timesheetService.getAvailableEmployeeIds().subscribe({
          next: ids => {
          this.availableEmployeeIds = ids;
          this.loadingIds = false;
          this.cdr.detectChanges();
          },
          error: err => {
          console.error('Error fetching IDs:', err);
          this.loadingIds = false;
          this.cdr.detectChanges();
          }
          });
       } else {
         this.loadingIds = false;
        }
    }

 
  onSubmit(): void {
    if (this.addingTimesheet.invalid) return;

    const timesheetData = this.addingTimesheet.value;
    
    this.dialogRef.close({
      event: this.data ? 'update' : 'add',
      data: timesheetData
    });
  }

  onCancel(): void {
    this.dialogRef.close({ event: 'cancel' });
  }
}
