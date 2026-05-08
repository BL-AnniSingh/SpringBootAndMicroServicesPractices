package com.bridgelabz.sbms;

public class DieselEngine implements Engine {
    @Override
    public int startEngine() {
        System.out.println("DieselEngine start");
        return 1;
    }
}
