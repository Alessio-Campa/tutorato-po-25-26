package it.unive.dais.po.tutorato.vehicles;

public class Bicycle extends Vehicle{
    static int id = 0;
    public Bicycle(String model, String color) {
        super(model, color, "BIKE");
    }

    static {
        id = 100;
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

    static Bicycle produce () {
        id++;
        System.out.println(id);
        return new Bicycle("Bicycle", "Red");
    }

    public void ringbell() {
        System.out.println("DRIN");
    }

    static void main() {
        Bicycle b = Bicycle.produce();
        b.ringbell();
    }
}
