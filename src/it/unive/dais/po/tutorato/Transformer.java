package it.unive.dais.po.tutorato;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.function.Function;

public class Transformer {

    /** @TESTO: "[...] scorre l'iterable in input e applica ad ogni elemento di tipo A la funzione f, producendo in output una Collection con tutti i risultati di tipo B"
     *  @ANALISI: La funzione prende due tipi generici (A e B), e due parametri: una collezione iterabile di oggetti di tipo A, e una funzione che trasforma oggetti di tipo A in oggetti di tipo B
     *  Dobbiamo ritornare una nuova collection di oggetti di tipo B.
     *  A noi non interessa cosa fa f o come è implementata, dobbiamo solamente applicarla (assumiamo che i tipi sono giusti altrimenti non compilerebbe il codice)
     *  @ESEMPIO: data una lista di stringhe (A), ritornare una collection in cui per ogni stringa abbiamo la sua lunghezza
     *      map1({"a", "bbb", "", "ccccc"}, s -> s.length()) -> {1, 3, 0, 5}
     * */
    public static <A,B> Collection<B> map1(Iterable<A> it, Function<A, B> f){
        // Creiamo la collection in cui salvare l'output.
        // Dato che Collection è un'interfaccia non possiamo fare new Collection, ma dobbiamo fare new di una classe che implementa Collection.
        // La più comoda è ArrayList.
        Collection<B> result = new ArrayList<>();

        // scorriamo l'iterable. In pratica: per ogni elemento a di tipo A appartenente alla collection it.
        for (A a : it) { // dal testo: "... scorre l'iterable in input ..."

            // applichiamo la funzione f ad a (f.apply(a)) e aggiungiamo il risultato alla Collection di output.
            result.add(f.apply(a)); // dal testo: "... applica ad ogni elemento di tipo A la funzione f ..."
        }
        return result; // dal testo: "...producendo in output una Collection con tutti i risultati di tipo B"
    }

    /** @TESTO: "[...] anziché consumare l’iteratore di input, ne produce uno nuovo in output che ad ogni invocazione del metodo next applica la funzione f al prossimo elemento."
     *  @ANALISI: La funzione prende due tipi generici (A e B), e due parametri: un iteratore di oggetti di tipo A, e una funzione che trasforma oggetti di tipo A in oggetti di tipo B
     *  Dobbiamo ritornare una nuova collection di oggetti di tipo B.
     *  A noi non interessa cosa fa f o come è implementata, dobbiamo solamente applicarla (assumiamo che i tipi sono giusti altrimenti non compilerebbe il codice)
     *  Dato che dobbiamo ritornare un iteratore e dobbiamo implementarci il nostro metodo next() che applica f, dobbiamo creare una classe anonima facendo return new Iterator<> {...}.
     *  Creando la classe anonima, dobbiamo implementare sia next che hasNext.
     *  @ESEMPIO: data una lista di stringhe (A), ritornare un iteratore che ad ogni chiamata next esegue f sull'elemento originale e ritorna il risultato
     *      map2({"a", "bbb", "", "ccccc"}, s -> s.length()) -> Iterator.of({f("a"), f("bbb), ...})
     * */
    public static <A,B> Iterator<B> map2(Iterator<A> it, Function<A, B> f){
        // ritorno l'iteratore con la mia implementazione
        // Nota: non serve specificare <B> perché viene inferito dalla dichiarazione del metodo
        return new Iterator<>() { // dal testo: "... ne produce uno nuovo [Iterator] in output ..."

            @Override
            public boolean hasNext() {
                // se it in input ha un next allora anche il nostro output si comporta allo stesso modo
                return it.hasNext();
            }

            @Override
            public B next() {
                // prima di ritornare next, applico la funzione f che me lo trasforma in tipo B
                return f.apply(it.next()); // dal testo: "... ad ogni invocazione del metodo next applica la funzione f al prossimo elemento."
            }
        };
    }
}
