package it.unive.dais.po.tutorato;

public class Manufacturer {
    private String name;
    private String location;
    private int netWorth;

    public Manufacturer(String name, String location, int netWorth) {
        this.name = name;
        this.location = location;
        this.netWorth = netWorth;
    }

    public String getName() {
        return name;
    }

    public String getLocation() {
        return location;
    }

    public int getNetWorth() {
        return netWorth;
    }

    public void spendMoneyOnRide(Ride r, int cost){
        if (r.manufacturer != this) {
            System.out.println("Giostra non nostra!");
            return;
        }
        netWorth -= cost;
    }

}
