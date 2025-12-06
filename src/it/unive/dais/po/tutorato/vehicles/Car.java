package it.unive.dais.po.tutorato.vehicles;

public abstract class Car extends Vehicle {
    protected String plate;
    private double consuptionPerKm;

    public Car(String model, String color, String type, String plate, double consuptionPerKm) {
        super(model, color, type);
        this.plate = plate;
        this.consuptionPerKm = consuptionPerKm;
    }

    @Override
    public void move(Integer km) {
        System.out.println("The" + model + " is driving for " + km);
    }

    public void clacson(){
        System.out.println("BEEEEP");
    }

}
