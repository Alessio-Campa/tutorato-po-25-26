package it.unive.dais.po.tutorato;

import lezione1.Produttore;

public class Ride {
    public Manufacturer manufacturer;
    public String name;

    public Ride(Manufacturer manufacturer, String name) {
        this.manufacturer = manufacturer;
        this.name = name;
    }

    private void doMaintenance(int cost){
        this.manufacturer.spendMoneyOnRide(this, cost);
    }

    public static void main() {
        Manufacturer zamperla = new Manufacturer("Zamperla", "Vicenza", 1234567);
        Manufacturer other = new Manufacturer("Other", "Vicenza", 1234567);
        Ride tagada = new Ride(zamperla, "Tagada");
        Ride brucoMela = new Ride(other, "Bruco Mela");


        System.out.println(tagada.manufacturer.getName());

        zamperla.spendMoneyOnRide(brucoMela, 234567);

        System.out.println(zamperla.getNetWorth());
    }
}
