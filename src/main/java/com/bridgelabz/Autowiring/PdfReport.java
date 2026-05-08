package com.bridgelabz.Autowiring;

import org.springframework.stereotype.Component;

@Component(value = "pdf")
public class PdfReport implements Report{

    public PdfReport() {
        System.out.println("Inside PdfReport CONSTRUCTOR...");
    }

    @Override
    public void generateReport() {
        System.out.println("Generating PDF Report");

    }
}
