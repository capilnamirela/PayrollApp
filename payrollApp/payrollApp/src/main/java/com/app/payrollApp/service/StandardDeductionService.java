package com.app.payrollApp.service;

public class StandardDeductionService {

    public static final Integer MINIMUM_WAGE = 4050;

    public static Double StandardDeduction(Integer grossIncome) {
        if ((grossIncome - MINIMUM_WAGE) <= 0) {
            return 20.00;
        }
        if ((grossIncome - MINIMUM_WAGE > 0) && (grossIncome - MINIMUM_WAGE <= 50)) {
            return 19.50;
        }
        if ((grossIncome - MINIMUM_WAGE > 50) && (grossIncome - MINIMUM_WAGE <= 100)) {
            return 19.00;
        }
        if ((grossIncome - MINIMUM_WAGE > 100) && (grossIncome - MINIMUM_WAGE <= 150)) {
            return 18.50;
        }
        if ((grossIncome - MINIMUM_WAGE > 150) && (grossIncome - MINIMUM_WAGE <= 200)) {
            return 18.00;
        }
        if ((grossIncome - MINIMUM_WAGE > 200) && (grossIncome - MINIMUM_WAGE <= 250)) {
            return 17.50;
        }
        if ((grossIncome - MINIMUM_WAGE > 250) && (grossIncome - MINIMUM_WAGE <= 300)) {
            return 17.00;
        }
        if ((grossIncome - MINIMUM_WAGE > 300) && (grossIncome - MINIMUM_WAGE <= 350)) {
            return 16.50;
        }
        if ((grossIncome - MINIMUM_WAGE > 350) && (grossIncome - MINIMUM_WAGE <= 400)) {
            return 16.00;
        }
        if ((grossIncome - MINIMUM_WAGE > 400) && (grossIncome - MINIMUM_WAGE <= 450)) {
            return 15.50;
        }
        if ((grossIncome - MINIMUM_WAGE > 450) && (grossIncome - MINIMUM_WAGE <= 500)) {
            return 15.00;
        }
        if ((grossIncome - MINIMUM_WAGE > 500) && (grossIncome - MINIMUM_WAGE <= 550)) {
            return 14.50;
        }
        if ((grossIncome - MINIMUM_WAGE > 550) && (grossIncome - MINIMUM_WAGE <= 600)) {
            return 14.00;
        }
        if ((grossIncome - MINIMUM_WAGE > 600) && (grossIncome - MINIMUM_WAGE <= 650)) {
            return 13.50;
        }
        if ((grossIncome - MINIMUM_WAGE > 650) && (grossIncome - MINIMUM_WAGE <= 700)) {
            return 13.00;
        }
        if ((grossIncome - MINIMUM_WAGE > 700) && (grossIncome - MINIMUM_WAGE <= 750)) {
            return 12.50;
        }
        if ((grossIncome - MINIMUM_WAGE > 750) && (grossIncome - MINIMUM_WAGE <= 800)) {
            return 12.00;
        }
        if ((grossIncome - MINIMUM_WAGE > 800) && (grossIncome - MINIMUM_WAGE <= 850)) {
            return 11.50;
        }
        if ((grossIncome - MINIMUM_WAGE > 850) && (grossIncome - MINIMUM_WAGE <= 900)) {
            return 11.00;
        }
        if ((grossIncome - MINIMUM_WAGE > 900) && (grossIncome - MINIMUM_WAGE <= 950)) {
            return 10.50;
        }
        if ((grossIncome - MINIMUM_WAGE > 950) && (grossIncome - MINIMUM_WAGE <= 1000)) {
            return 10.00;
        }
        if ((grossIncome - MINIMUM_WAGE > 1000) && (grossIncome - MINIMUM_WAGE <= 1050)) {
            return 9.50;
        }
        if ((grossIncome - MINIMUM_WAGE > 1050) && (grossIncome - MINIMUM_WAGE <= 1100)) {
            return 9.00;
        }
        if ((grossIncome - MINIMUM_WAGE > 1100) && (grossIncome - MINIMUM_WAGE<= 1150)) {
            return 8.50;
        }
        if ((grossIncome - MINIMUM_WAGE > 1150) && (grossIncome - MINIMUM_WAGE <= 1200)) {
            return 8.00;
        }
        if ((grossIncome - MINIMUM_WAGE > 1200) && (grossIncome - MINIMUM_WAGE <= 1250)) {
            return 7.50;
        }
        if ((grossIncome - MINIMUM_WAGE > 1250) && (grossIncome - MINIMUM_WAGE <= 1300)) {
            return 7.00;
        }
        if ((grossIncome - MINIMUM_WAGE > 1300) && (grossIncome - MINIMUM_WAGE <= 1350)) {
            return 6.50;
        }
        if ((grossIncome - MINIMUM_WAGE > 1350) && (grossIncome - MINIMUM_WAGE <= 1400)) {
            return 6.00;
        }
        if ((grossIncome - MINIMUM_WAGE > 1400) && (grossIncome - MINIMUM_WAGE <= 1450)) {
            return 5.50;
        }
        if ((grossIncome - MINIMUM_WAGE > 1450) && (grossIncome - MINIMUM_WAGE <= 1500)) {
            return 5.00;
        }
        if ((grossIncome - MINIMUM_WAGE > 1500) && (grossIncome - MINIMUM_WAGE <= 1550)) {
            return 4.50;
        }
        if ((grossIncome - MINIMUM_WAGE > 1550) && (grossIncome - MINIMUM_WAGE <= 1600)) {
            return 4.00;
        }
        if ((grossIncome - MINIMUM_WAGE > 1600) && (grossIncome - MINIMUM_WAGE <= 1650)) {
            return 3.50;
        }
        if ((grossIncome - MINIMUM_WAGE > 1650) && (grossIncome - MINIMUM_WAGE <= 1700)) {
            return 3.00;
        }
        if ((grossIncome - MINIMUM_WAGE > 1700) && (grossIncome - MINIMUM_WAGE <= 1750)) {
            return 2.50;
        }
        if ((grossIncome - MINIMUM_WAGE > 1750) && (grossIncome - MINIMUM_WAGE <= 1800)) {
            return 2.00;
        }
        if ((grossIncome - MINIMUM_WAGE > 1800) && (grossIncome - MINIMUM_WAGE <= 1850)) {
            return 1.50;
        }
        if ((grossIncome - MINIMUM_WAGE > 1850) && (grossIncome - MINIMUM_WAGE <= 1900)) {
            return 1.00;
        }
        if ((grossIncome - MINIMUM_WAGE > 1900) && (grossIncome - MINIMUM_WAGE <= 1950)) {
            return 0.50;
        }
        if ((grossIncome - MINIMUM_WAGE > 1950) && (grossIncome - MINIMUM_WAGE <= 2000)) {
            return 0.00;
        }
        return 0.00;
    }
}





