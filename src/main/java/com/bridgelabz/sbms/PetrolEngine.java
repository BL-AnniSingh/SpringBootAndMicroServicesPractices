package com.bridgelabz.sbms;

public class PetrolEngine implements Engine {
    @Override
    public int startEngine() {
        System.out.println("PetrolEngine start");
        return 1;
    }
}
