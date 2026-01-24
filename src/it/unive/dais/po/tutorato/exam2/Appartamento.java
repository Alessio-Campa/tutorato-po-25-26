package it.unive.dais.po.tutorato.exam2;

/*
Si implementi poi una classe Appartamento che contiene una collezione di stanze
inizializzata tramite costruttore, e il valore di tale appartamento. Oltra al valore, questa classe
deve esporre esternamente solo la superficie e il volume totali dell’appartamento.
* */

import java.util.ArrayList;
import java.util.Collection;

public class Appartamento {
    private double valore;
    private Collection<Stanza> stanze;

    Appartamento(Collection<Stanza> stanze, double valore) {
        if (valore < 0){
            throw new IllegalArgumentException("valore < 0");
        }
        if (stanze == null || stanze.isEmpty()){
            throw new IllegalArgumentException("Nessuna stanza");
        }
        this.stanze = stanze;
        this.valore = valore;
    }

    public double area() {
        double tot = 0;
        for (Stanza stanza : stanze) {
            tot += stanza.area();
        }
        return tot;
    }

    public double volume() {
        double tot = 0;
        for (Stanza stanza : stanze) {
            tot += stanza.volume();
        }
        return tot;
    }

    public double getValore() {
        return valore;
    }
}
