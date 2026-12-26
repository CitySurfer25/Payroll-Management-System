package com.cts.payrollmanagementsystem.Service;

import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Service;

@Service("IN")
@Primary
public class IndiaTaxCalculator implements TaxCalculator{
    @Override
    public double calculateTax(double grossSalary ){
        return grossSalary * 0.10;
    }

}
