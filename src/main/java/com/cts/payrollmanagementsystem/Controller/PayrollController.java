package com.cts.payrollmanagementsystem.Controller;

import com.cts.payrollmanagementsystem.Service.PayrollService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.Set;

@RestController
@RequestMapping("/api/payroll")
public class PayrollController {

    private final PayrollService payrollService;

    PayrollController(PayrollService payrollService){
        this.payrollService=payrollService;

    }

    @GetMapping("/net")
    public double net(@RequestParam double gross,
                      @RequestParam(defaultValue = "IN") String country) {
        return payrollService.netSalary(gross, country);
    }
    @GetMapping("/countries")
    public Set<String> countries() {
        return payrollService.supportedCountries();
    }


}
