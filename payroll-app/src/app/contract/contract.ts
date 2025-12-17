import { AfterViewInit, Component, ViewChild} from '@angular/core';
import { ContractService } from '../services/contract.service';
import { ContractModel } from '../models/contract';
import { MatButtonModule } from '@angular/material/button';
import { MatTableDataSource, MatTableModule} from '@angular/material/table';
import { MatPaginator, MatPaginatorModule} from '@angular/material/paginator';
import { MatIconModule } from '@angular/material/icon';
import { AddContract } from '../add-contract/add-contract';
import { MatDialog } from '@angular/material/dialog';
import { RouterModule } from '@angular/router';


@Component({
  selector: 'app-contract',
  standalone: true,
  imports: [MatButtonModule, MatTableModule, MatPaginatorModule,  MatIconModule, RouterModule],
  templateUrl: './contract.html',
  styleUrls: ['./contract.css','../../styles/app-component.css']
})
export class Contract implements AfterViewInit{
 displayedColumns: string[] = ['EmployeeId', 'ContractType', 'StartDate', 'EndDate',  'Actions'];
  dataSource = new MatTableDataSource<ContractModel>();
  
 
  @ViewChild(MatPaginator) paginator!: MatPaginator;
  

 constructor(private contractService: ContractService, public dialog: MatDialog) {
    this.loadContract();
  }

  loadContract() {
    this.contractService.getContract().subscribe(res => {
      this.dataSource.data = res.map((contract: any) => {
        return {
          employeeId: contract.employeeId,
          contractType: contract.contractType,
          startDate: contract.startDate,
          endDate: contract.endDate
          };
      });
    });
  }


  ngAfterViewInit() {
    this.dataSource.paginator = this.paginator;
     
  }
   

  openDialog(contract?: ContractModel): void {
    const dialogRef = this.dialog.open(AddContract, {
      width: '500px',
      backdropClass: 'custom-dialog-backdrop-class',
      panelClass: 'custom-dialog-panel-class',
      data: contract
    });

    dialogRef.afterClosed().subscribe(res => {
      if (!res) return;

      if (res.event === 'add') {
        this.contractService.addContract(res.data).subscribe(() => {
          this.loadContract();
        });

      } else if (res.event === 'update' && contract) {
        this.contractService.updateContract(contract.employeeId, res.data).subscribe(() => {
          this.loadContract();
        });
      }
    });
  }


  deleteContract(employeeId: number): void {
    this.contractService.deleteContract(employeeId).subscribe(() => {
      this.loadContract();
    });
  }

}



 
  
