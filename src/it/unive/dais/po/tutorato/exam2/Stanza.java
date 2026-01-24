package it.unive.dais.po.tutorato.exam2;
/*
Si implementi una classe Stanza che rappresenta una stanza rettangolare di un
appartamento, e che memorizza la lunghezza in metri dei due lati della pianta della stanza
rettangolare, e l’altezza del soffitto.
Tutti i dati devono essere
inizializzabili tramite costruttore.
Esternamente devono essere accessibili solo la superficie della stanza in metri quadri, e il suo volume in metri cubi.
* */

public class Stanza {
    private double a, b, h;

    public Stanza(double a, double b, double h) {
        if (a <= 0 || b <= 0 || h <= 0) {
            throw new IllegalArgumentException();
        }
        this.a = a;
        this.b = b;
        this.h = h;
    }

    public double area() {
        return this.a * this.b;
    }

    public double volume() {
        return this.a * this.b * this.h;
    }
}
