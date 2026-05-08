package com.bridgelabz.Autowiring;

import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.stereotype.Component;

@Configuration
@ComponentScan
public class AppConfig {
    public AppConfig() {
        System.out.println("AppConfig constructor get called");
    }


}
