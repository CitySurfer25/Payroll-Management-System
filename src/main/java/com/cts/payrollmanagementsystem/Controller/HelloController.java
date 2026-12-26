package com.cts.payrollmanagementsystem.Controller;

import com.cts.payrollmanagementsystem.Service.GreetingService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")

public class HelloController {

    private final GreetingService greetingService;

    public HelloController(GreetingService greetingService) {
        this.greetingService = greetingService;
    }

    @GetMapping("/hello")

    public String hello() {
        return "payroll is running";
    }

    @GetMapping("/hii")
    public String sayHi() {
        return "User says hi";
    }

    @GetMapping("/hello/{name}")
    public String sayName(@PathVariable String name) {
        return greetingService.greet(name);
    }

    @GetMapping("/time")
    public String time()
    {
        return greetingService.currentTime();

    }
}
