package it.unive.dais.po.tutorato.vehicles;

public class MotorCar extends Car {
    private int tankCapacity;
    private int currentTank;

    public MotorCar(String model, String color, String plate, int tankCapacity, int currentTank, double consuptionPerKm) {
        super(model, color, "MOTOR CAR", plate, consuptionPerKm);
        this.tankCapacity = tankCapacity;
        this.currentTank = currentTank;
    }

    @Override
    public void info(){
        super.info();
        System.out.println("\t---DETAILS---");
        System.out.println("\tPlate: " + plate);
        System.out.println("\tTank Capacity: " + tankCapacity);
        System.out.println("\tCurrent Gas: " + currentTank);
    }

}
