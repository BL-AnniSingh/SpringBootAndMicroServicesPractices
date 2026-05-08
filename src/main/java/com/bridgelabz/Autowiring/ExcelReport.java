package com.bridgelabz.Autowiring;

import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

@Component(value ="excel")
//@Primary
public class ExcelReport implements Report{
    public ExcelReport(){
        System.out.println("Inside ExcelReport CONSTRUCTOR...");
    }


    @Override
    public void generateReport() {
        System.out.println("Generating Excel Report...");
    }
}
