import { Component, Inject, OnInit, ChangeDetectorRef } from '@angular/core';
import { FormGroup, FormControl, Validators, ReactiveFormsModule } from '@angular/forms';
import { MAT_DIALOG_DATA, MatDialogRef } from '@angular/material/dialog';
import { MatButtonModule } from '@angular/material/button';
import { MatInputModule } from '@angular/material/input';
import { MatDividerModule } from '@angular/material/divider';
import { MatSelectModule } from '@angular/material/select';
import { MatOptionModule } from '@angular/material/core';
import { CommonModule } from '@angular/common';

import { ContractModel } from '../models/contract';
import { ContractService } from '../services/contract.service';
import { FormErrorComponent } from '../form-error/form-error';



@Component({
  selector: 'app-add-contract',
  standalone: true,
  imports: [MatButtonModule, MatInputModule, ReactiveFormsModule, MatDividerModule,
     MatSelectModule, MatOptionModule, FormErrorComponent,  CommonModule],
  templateUrl: './add-contract.html',
  styleUrls: ['./add-contract.css', '../../styles/add-component.css'],
})
export class AddContract implements OnInit {

  addingContract: FormGroup;
  availableEmployeeIds: number[] = [];
  loadingIds: boolean = true;

  constructor(
    public dialogRef: MatDialogRef<AddContract>,
    @Inject(MAT_DIALOG_DATA) public data: ContractModel | null,
    private contractService: ContractService,
    private cdr: ChangeDetectorRef
  ) {
    this.addingContract = new FormGroup({
      employeeId: new FormControl(data?.employeeId?? '',  Validators.required),
      contractType: new FormControl(data?.contractType?? '', Validators.required),
      startDate: new FormControl(data?.startDate?? '', Validators.required),
      endDate: new FormControl(data?.endDate?? '', Validators.required)
      });

      if(data){
        this.addingContract.get('employeeId')?.disable();
        this.loadingIds = false;
      }
  }

  ngOnInit(): void {
       if (!this.data) {
          this.contractService.getAvailableEmployeeIds().subscribe({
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
    if (this.addingContract.invalid) return;

    const contractData = this.addingContract.value;
    
    this.dialogRef.close({
      event: this.data ? 'update' : 'add',
      data: contractData
    });
  }

  onCancel(): void {
    this.dialogRef.close({ event: 'cancel' });
  }
}
