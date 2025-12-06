package it.unive.dais.po.tutorato.vehicles;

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
}
