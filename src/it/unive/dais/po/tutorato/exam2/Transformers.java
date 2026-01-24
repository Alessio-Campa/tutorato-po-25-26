package it.unive.dais.po.tutorato.exam2;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.function.Function;

public class Transformers {

    /*
    La prima scorre l’iterable in input ed
    applica ad ogni elemento di tipo A la funzione f,
    producendo in output una collection con tutti i risultati di tipo B.
    * */
    static <A, B> Collection<B> map1(Iterable<A> c, Function<A, B> f){
        Collection<B> result = new ArrayList<>();
        for (A a : c){
            result.add(f.apply(a));
        }
        return result;
    }

    /*
    La seconda ha un comportamento simile ma con degli iteratori: anziché consumare
    l’iteratore di input, ne produce uno nuovo in output
    che ad ogni invocazione del metodo next applica la funzione f all'elemento ritornato.
     */

    static <A, B> Iterator<B> map2(Iterator<A> it, Function<A, B> f){
        return new Iterator<>() {

            @Override
            public boolean hasNext() {
                return it.hasNext();
            }

            @Override
            public B next() {
                return f.apply(it.next());
            }
        };
    }

    static void main() {
        List<Integer> list = List.of(1, 2, 3, 4, 5, 6);
        Collection<Integer> res1 = Transformers.map1(list, a -> a * 10);
        Iterator<Integer> res2 = Transformers.map2(list.iterator(), a -> a * 10);

//        for (Integer i : res1){
//            System.out.println(i);
//        }

        while (res2.hasNext()){
            Integer res = res2.next();
            System.out.println(res);
        }
    }

}
