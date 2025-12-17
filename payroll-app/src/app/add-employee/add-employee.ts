import { Component, Inject } from '@angular/core';
import { FormGroup, FormControl, Validators, ReactiveFormsModule } from '@angular/forms';
import { MatButtonModule } from '@angular/material/button';
import { MatInputModule } from '@angular/material/input';
import { MAT_DIALOG_DATA, MatDialogRef } from '@angular/material/dialog';
import { EmployeeModel } from '../models/employee';
import { MatDividerModule } from '@angular/material/divider';

import {FormErrorComponent} from '../form-error/form-error';

@Component({
  selector: 'app-add-employee',
  standalone: true,
  imports: [MatButtonModule, MatInputModule, ReactiveFormsModule, MatDividerModule, FormErrorComponent],
  templateUrl: './add-employee.html',
  styleUrls: ['./add-employee.css', '../../styles/add-component.css'],
})
export class AddEmployee{

  addingEmployee: FormGroup;

  constructor(
    public dialogRef: MatDialogRef<AddEmployee>,
    @Inject(MAT_DIALOG_DATA) public data: EmployeeModel | null
  ) {
    this.addingEmployee = new FormGroup({
      employeeId: new FormControl({value: data?.employeeId ?? '', disabled: !!data}, Validators.required),
      firstName: new FormControl(data?.firstName?? '', Validators.required),
      lastName: new FormControl(data?.lastName?? '', Validators.required),
      nationalId: new FormControl(data?.nationalId?? '', [Validators.required, Validators.maxLength(13), Validators.minLength(13)]),
      address: new FormControl(data?.address?? '', Validators.required),
      minorChildren: new FormControl(data?.minorChildren?? 0, [Validators.required, Validators.min(0)])
    });
  }

  
  onSubmit(): void {
    if (this.addingEmployee.invalid) return;

    const employeeData = this.addingEmployee.value;


    this.dialogRef.close({
      event: this.data ? 'update' : 'add',
      data: employeeData
    });
  }

  onCancel(): void {
    this.dialogRef.close({ event: 'cancel' });
  }
}
