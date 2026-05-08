package com.bridgelabz.bs;

import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;

@Configuration
@ComponentScan  //if i do not use this annotation it will not scan all the classes which annotated to component
public class AppConfig {
    public AppConfig(){
        System.out.println("AppConfig constructor get called..");
    }
}

/*Application Starts
       ↓
Spring Container Created
       ↓
Reads AppConfig
       ↓
@ComponentScan Found
       ↓
Scans Package
       ↓
Finds @Component Classes
       ↓
Creates Objects (Beans)
       ↓
Stores Beans in IOC Container*/
