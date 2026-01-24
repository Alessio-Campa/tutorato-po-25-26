package it.unive.dais.po.tutorato.exam2;

/*
Si implementi una classe MercatoImmobiliare che contiene una collezione di appartamenti
inizialmente vuota.
Tale classe deve fornire un metodo che permette di aggiungere appartamenti al MercatoImmobiliare,
---
e un metodo che, dato un Appartamento, ritorna il suo valore.
Tale valore deve essere calcolato moltiplicando la superficie dell’appartamento
per il valore medio degli appartamenti nel MercatoImmobiliare per metro quadro.
---
Ad esempio, se in MercatoImmobiliare c’e’ un Appartamento di valore 100 e superficie 100
metri quadri, e un Appartamento di valore 150 e superficie 75 metri quadri, il valore medio
per metro quadro sara’ di 1,5 (ovvero la media tra 1 - valore per metro quadro del primo
appartemento - e 2 - valore per metro quadro del secondo appartamento). Passando quindi
un appartamento di superficie 200, il metodo deve ritornare 300.
* */

import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.List;

public class MercatoImmobiliare {
    private Collection<Appartamento> appartamenti;

    public MercatoImmobiliare() {
        appartamenti = new ArrayList<>();
    }

    public void vendi(Appartamento ap) {
        this.appartamenti.add(ap);
    }

    public double getValore(Appartamento ap) {
        double total = 0;
        for (Appartamento apm : appartamenti) {
            total += apm.getValore() / apm.area();
        }
        double avergeValue = total / appartamenti.size();
        return ap.area() * avergeValue;
    }

    public Collection<Appartamento> getFilteredAppartamenti(double minSize) {
        Collection<Appartamento> appartamenti = new ArrayList<>();
        for (Appartamento ap : appartamenti) {
            if  (ap.area() >= minSize)
                appartamenti.add(ap);
        }
        return appartamenti;
    }

}
