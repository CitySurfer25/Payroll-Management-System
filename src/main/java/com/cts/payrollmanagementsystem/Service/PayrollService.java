package com.cts.payrollmanagementsystem.Service;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;

import java.util.Map;
import java.util.Set;

@Service
public class PayrollService {



    private final Map<String, TaxCalculator> calculators;

    public PayrollService(Map<String, TaxCalculator> calculators) {
        this.calculators = calculators;
    }


    public double netSalary(double grossSalary, String country) {
        TaxCalculator calculator = calculators.get(country.toUpperCase());
        if (calculator == null) {
            throw new IllegalArgumentException("Unsupported country: " + country);
        }
        return grossSalary - calculator.calculateTax(grossSalary);
    }

    public Set<String> supportedCountries() {
        return calculators.keySet();
    }

}
