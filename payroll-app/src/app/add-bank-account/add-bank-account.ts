import { Component, Inject, OnInit, ChangeDetectorRef } from '@angular/core';
import { FormGroup, FormControl, Validators, ReactiveFormsModule } from '@angular/forms';
import { MAT_DIALOG_DATA, MatDialogRef } from '@angular/material/dialog';
import { MatButtonModule } from '@angular/material/button';
import { MatInputModule } from '@angular/material/input';
import { MatDividerModule } from '@angular/material/divider';
import { MatSelectModule } from '@angular/material/select';
import { MatOptionModule } from '@angular/material/core';
import { CommonModule } from '@angular/common';

import { BankAccountModel } from '../models/bankAccount';
import { BankAccountService } from '../services/bankAccount.service';
import { FormErrorComponent } from '../form-error/form-error';


@Component({
  selector: 'app-add-bankAccount',
  standalone: true,
  imports: [MatButtonModule, MatInputModule, ReactiveFormsModule, MatDividerModule, FormErrorComponent,
    MatSelectModule, MatOptionModule, CommonModule],
  templateUrl: './add-bank-account.html',
  styleUrls: ['./add-bank-account.css','../../styles/add-component.css'],
})
export class AddBankAccount implements OnInit{

  addingBankAccount: FormGroup;
  availableEmployeeIds: number[] = [];
  loadingIds: boolean = true;


  constructor(
    public dialogRef: MatDialogRef<AddBankAccount>,
    @Inject(MAT_DIALOG_DATA) public data: BankAccountModel | null,
    private bankAccountService: BankAccountService,
    private cdr: ChangeDetectorRef

  ) {
    this.addingBankAccount = new FormGroup({
      employeeId: new FormControl(data?.employeeId?? '', Validators.required),
      iban: new FormControl(data?.iban?? '', Validators.required),
      bankName: new FormControl(data?.bankName?? '', Validators.required)
      });

      if (data) {
      this.addingBankAccount.get('employeeId')?.disable();
      this.loadingIds = false;
    }

  }

  ngOnInit(): void {
       if (!this.data) { 
          this.bankAccountService.getAvailableEmployeeIds().subscribe({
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
    if (this.addingBankAccount.invalid) return;

    const bankAccountData = this.addingBankAccount.value;
    
    this.dialogRef.close({
      event: this.data ? 'update' : 'add',
      data: bankAccountData
    });
  }

  onCancel(): void {
    this.dialogRef.close({ event: 'cancel' });
  }
}
