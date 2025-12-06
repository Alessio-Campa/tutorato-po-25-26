package it.unive.dais.po.tutorato.vehicles;

public class Bicycle extends Vehicle{
    public Bicycle(String model, String color) {
        super(model, color, "BIKE");
    }

    @Override
    public void move(Integer km) {
        System.out.println("The Bicycle is pedaling for " + km);
    }

    @Override
    public void info() {
        super.info();
        System.out.println("\t---DETAILS---");
    }

    public void ringbell() {
        System.out.println("DRIN");
    }
}
