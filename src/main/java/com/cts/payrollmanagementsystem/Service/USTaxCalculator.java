package com.cts.payrollmanagementsystem.Service;

import org.springframework.stereotype.Service;

@Service("US")
public class USTaxCalculator implements TaxCalculator {

    @Override
    public double calculateTax(double grossSalary){
        return grossSalary * 0.20;
    }
}
