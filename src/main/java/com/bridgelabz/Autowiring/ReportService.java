package com.bridgelabz.Autowiring;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;

@Service
public class ReportService {

    @Autowired
    @Qualifier("excel")
    private Report report;


    @Autowired
    @Qualifier("pdf")
    private Report report1;




    public ReportService() {
        System.out.println("Inside ReportService CONSTRUCTOR...");
    }

    public void generateReport() {
        report.generateReport();
    }




}
