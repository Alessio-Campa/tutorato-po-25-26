package it.unive.dais.po.tutorato.vehicles;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public abstract class Vehicle {
    protected final String model;
    private String color;
    private final String type;

    public Vehicle(String model, String color, String type) {
        this.model = model;
        this.color = color;
        this.type = type;
    }

    public void info(){
        System.out.println(type + " info:");
        System.out.println("\tModel: " + model);
        System.out.println("\tColor: " + color);
    }

    public abstract void move(Integer km);

    public String getModel() {
        return model;
    }

    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        this.color = color;
    }

    public static void getRandom(){ // should return Vehicle but no bothering to write
        // return random vehicle
    }

    static void main() {
        // Tipo statico ci dice cosa possiamo fare (se compila o meno)
        // Tipo dinamico ci dice come possiamo farlo (cosa fa a runtime)

        Car toyota = new MotorCar("Toyota", "Red", "AA000AA", 1000, 1000, 0.6);
        Bicycle bike = new Bicycle("IDK", "Yellow");

        toyota.move(123);
        toyota.clacson();

        // Wildcard cosa usare?: PECS! (pettorali). Producer Extends, Consumer Super
        List<Vehicle> garage = new ArrayList<>();
        garage.add(toyota);
        garage.add(bike);

        List<Bicycle> bikes = new ArrayList<>();
        bikes.add(bike);
        bikes.add(bike);
        bikes.add(bike);

        // Bicycle[] bikesArray = {bike, bike, bike}; // ARRAY di bici
        // Vehicle[] garageArray = bikesArray; // ARRAY di veicoli
        // garageArray[0] = toyota;

        // List<Vehicle> vs = bikes; // invarianza

        List<Object> objs = new ArrayList<>();
        objs.add(bike);
        objs.add(toyota);
        objs.add(13);
        objs.add("Ciao");

        Garage.printGarage(bikes);
        Garage.printGarage(garage);

        Garage.addStuff(objs);
    }
}
