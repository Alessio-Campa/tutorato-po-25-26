package lezione1;

import java.awt.*;

public class Rettangolo {
    double a;
    double b;


    public Rettangolo(double a, double b) {
        this.a = a;
        this.b = b;
    }

    double sommaArea(Rettangolo other) {
        other.a *=2; // side effect

        return this.a * this.b + other.a * other.b;
    }

    static void main() {
        Rettangolo r = new Rettangolo(12, 10.5);
        Rettangolo r1 = new Rettangolo(12, 10.5);
        Rettangolo r2 = r1;

        r2.a = 3;
        r2.b = 3;

        System.out.println(r1.a);
        System.out.println(r1.b);

        r.sommaArea(r1);

        System.out.println(r1.a);
        System.out.println(r1.b);
    }
}
