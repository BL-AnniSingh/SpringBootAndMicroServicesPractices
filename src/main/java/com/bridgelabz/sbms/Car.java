package com.bridgelabz.sbms;

public class Car {
    private Engine engine;
    public Car(Engine engine) {
        this.engine = engine;
    }

    public void drive(){
        int status=engine.startEngine();
        if(status==1){
            System.out.println("Drive start");
        }
        else {
            System.out.println("can not drive");
        }
    }
}
