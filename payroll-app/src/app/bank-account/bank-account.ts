import { AfterViewInit, Component, ViewChild} from '@angular/core';
import { BankAccountService } from '../services/bankAccount.service';
import { BankAccountModel } from '../models/bankAccount';
import { MatButtonModule } from '@angular/material/button';
import { MatTableDataSource, MatTableModule} from '@angular/material/table';
import { MatPaginator, MatPaginatorModule} from '@angular/material/paginator';
import { MatIconModule } from '@angular/material/icon';
import { AddBankAccount } from '../add-bank-account/add-bank-account';
import { MatDialog } from '@angular/material/dialog';
import { RouterModule } from '@angular/router';


@Component({
  selector: 'app-bank-account',
  standalone: true,
  imports: [MatButtonModule, MatTableModule, MatPaginatorModule,  MatIconModule, RouterModule],
  templateUrl: './bank-account.html',
  styleUrls: ['./bank-account.css','../../styles/app-component.css']
})
export class BankAccount implements AfterViewInit{
 displayedColumns: string[] = ['EmployeeId', 'Iban', 'BankName',  'Actions'];
  dataSource = new MatTableDataSource<BankAccountModel>();
  
 
  @ViewChild(MatPaginator) paginator!: MatPaginator;
  

 constructor(private bankAccountService: BankAccountService, public dialog: MatDialog) {
    this.loadBankAccount();
  }

  loadBankAccount() {
    this.bankAccountService.getBankAccount().subscribe(res => {
      this.dataSource.data = res.map((bankAccount: any) => {
        return {
          employeeId: bankAccount.employeeId,
          iban: bankAccount.iban,
          bankName: bankAccount.bankName,
          };
      });
    });
  }


  ngAfterViewInit() {
    this.dataSource.paginator = this.paginator;
     
  }
   

  openDialog(bankAccount?: BankAccountModel): void {
    const dialogRef = this.dialog.open(AddBankAccount, {
      width: '500px',
      backdropClass: 'custom-dialog-backdrop-class',
      panelClass: 'custom-dialog-panel-class',
      data: bankAccount
    });

    dialogRef.afterClosed().subscribe(res => {
      if (!res) return;

      if (res.event === 'add') {
        this.bankAccountService.addBankAccount(res.data).subscribe(() => {
          this.loadBankAccount();
        });

      } else if (res.event === 'update' && bankAccount) {
        this.bankAccountService.updateBankAccount(bankAccount.employeeId, res.data).subscribe(() => {
          this.loadBankAccount();
        });
      }
    });
  }


  deleteBankAccount(employeeId: number): void {
    this.bankAccountService.deleteBankAccount(employeeId).subscribe(() => {
      this.loadBankAccount();
    });
  }

}



 
  

