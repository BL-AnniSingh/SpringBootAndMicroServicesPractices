package com.bridgelabz.sbms;

public class ElectricEngine implements Engine{
    @Override
    public int startEngine() {
        System.out.println("ElectricEngine start");
        return 1;
    }
}
