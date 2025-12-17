import { Component, Inject, OnInit, ChangeDetectorRef } from '@angular/core';
import { FormGroup, FormControl, Validators, ReactiveFormsModule } from '@angular/forms';
import { MAT_DIALOG_DATA, MatDialogRef } from '@angular/material/dialog';
import { MatButtonModule } from '@angular/material/button';
import { MatInputModule } from '@angular/material/input';
import { MatDividerModule } from '@angular/material/divider';
import { MatSelectModule } from '@angular/material/select';
import { MatOptionModule } from '@angular/material/core';
import { CommonModule } from '@angular/common';

import { EmploymentModel } from '../models/employment';
import { EmploymentService } from '../services/employment.service';
import { FormErrorComponent } from '../form-error/form-error';

@Component({
  selector: 'app-add-employment',
  standalone: true,
  imports: [
    CommonModule,
    MatButtonModule,
    MatInputModule,
    ReactiveFormsModule,
    MatDividerModule,
    MatSelectModule,
    MatOptionModule,
    FormErrorComponent
  ],
  templateUrl: './add-employment.html',
  styleUrls: ['./add-employment.css', '../../styles/add-component.css']
})
export class AddEmployment implements OnInit {

  addingEmployment: FormGroup;
  availableEmployeeIds: number[] = [];
  loadingIds: boolean = true;

  constructor(
    public dialogRef: MatDialogRef<AddEmployment>,
    @Inject(MAT_DIALOG_DATA) public data: EmploymentModel | null,
    private employmentService: EmploymentService,
    private cdr: ChangeDetectorRef
  ) {
    this.addingEmployment = new FormGroup({
      employeeId: new FormControl(data?.employeeId ?? '', Validators.required),
      hireDate: new FormControl(data?.hireDate ?? '', Validators.required),
      department: new FormControl(data?.department ?? '', Validators.required),
      jobTitle: new FormControl(data?.jobTitle ?? '', Validators.required)
    });

    // Dacă e UPDATE, blocăm EmployeeId
    if (data) {
      this.addingEmployment.get('employeeId')?.disable();
      this.loadingIds = false;
    }
  }
    ngOnInit(): void {
       if (!this.data) { // doar pentru ADD
          this.employmentService.getAvailableEmployeeIds().subscribe({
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
      if (this.addingEmployment.invalid) return;

      const employmentData = this.addingEmployment.value;

      this.dialogRef.close({
         event: this.data ? 'update' : 'add',
         data: employmentData
      });
    }

   onCancel(): void {
      this.dialogRef.close({ event: 'cancel' });
    }
}