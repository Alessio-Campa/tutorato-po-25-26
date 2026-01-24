package it.unive.dais.po.tutorato.vehicles;

import it.unive.dais.po.tutorato.game.Entity;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

public class Garage {

    public static void printGarage(List<? extends Vehicle> garage) {
        for (Vehicle vehicle : garage) {
            vehicle.info();
            if (vehicle instanceof MotorCar car) {
                car.clacson();
            } else if (vehicle instanceof Bicycle bicycle) {
                bicycle.ringbell();
            }
        }
    }

    public static void addStuff(List<? super Vehicle> garage){
        Car toyota = new MotorCar("Toyota", "Red", "AA000AA", 1000, 1000, 0.6);

        garage.add(toyota);
    }
}
