package com.cts.payrollmanagementsystem.Service;

import org.springframework.stereotype.Service;

import java.time.Clock;
import java.time.LocalDateTime;

@Service
public class GreetingService {

    private final Clock clock;

    GreetingService(Clock clock) {
        this.clock = clock;
    }
    public String greet(String name){
    return "Hello "+name+" to the Payroll management system";
    }

public String currentTime(){
    return "Server time: " + LocalDateTime.now(clock);
}

}
