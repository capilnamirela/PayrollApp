export interface PayslipModel {
    EmployeeId:string;
    FirstNameLastName: string;
    TotalWorkingDaysInMonth: number;
    DaysWorked: number;
    DaysLeavePaid: number;
    DaysLeaveUnpaid: number;
    AmountLeaveDays: number;
    AmountWorkedDays: number;
    OtherBenefits: number;
    MealVouchers: number;
    GrossIncome: number;
    CAS: number;
    CASS: number;
    NoOfMinorChildren: number;
    TaxDeduction: number;
    Tax: number;
    NetIncome: number;
}
