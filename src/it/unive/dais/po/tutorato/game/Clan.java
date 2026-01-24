package it.unive.dais.po.tutorato.game;

import java.util.ArrayList;
import java.util.List;

public class Clan<CharacterType extends Character> {
    List<CharacterType> players;
    String name;

    Clan(CharacterType[] players, String name) {
        System.out.println("Creating Clan: " + name);
        this.players = List.of(players);
        this.name = name;
    }


    public static void printStats(List<?> clan) throws Exception{
        if (!clan.isEmpty()){
            throw new Exception("AAAAAA");
        }
    }

    public static void addElements(List<Integer> l, Integer... characters) {
        for(Integer c : characters){
            l.add(c);
        }
    }


    static void main() throws Exception {
        PlayableCharacter ac = new PlayableCharacter("Alessio Campanelli", 90);
        PlayableCharacter acClone = new PlayableCharacter("Alessio Campanelli", 90);

        PlayableCharacter pf = new PlayableCharacter("Pietro Ferrara", 1800);
        NonPlayableCharacter ar = new NonPlayableCharacter("Alessandra Raffaeta", 1800, 12, new String[] {"Ciao", "Benvenuti a lezione"});
        NonPlayableCharacter mp = new NonPlayableCharacter("Marcello Pelillo", 1800, 12, new String[] {"Ciao", "Benvenuti a lezione"});

        Clan<PlayableCharacter> poGang = new Clan<> (new PlayableCharacter[] {ac, pf}, "PO gang");
        Clan<NonPlayableCharacter> asdGroup = new Clan<> (new NonPlayableCharacter[] {ar, mp}, "ASD group");
        Clan<Character> mixed = new Clan<> (new Character[] {ac, pf, ar, mp}, "Mixed");
        poGang.addElements(new ArrayList<Integer>(), 1,2,3,4,5,6,7);
        // Clan<Integer> gildaDeiNumeriPrimi = new Clan<> (List.of(2, 3, 5, 7, 11), "Primes");

        // Clan<?> wildClan = poGang;

        List<Character> pcList = new ArrayList<>();
        pcList.add(ac);
        pcList.add(pf);
        System.out.println(pcList.get(0).toString());
        System.out.println(pcList.get(1).toString());

        try{
            // open file
            Clan.printStats(pcList);
        }catch(Exception e){
            System.out.println("Error encountered while printing stats");
            // throw e;
        } finally {
            // close file
            System.out.println("Gracefully terminated");
        }

        List<?> wildList = pcList;
        System.out.println(wildList.get(0).toString());
        System.out.println(wildList.get(1).toString());

        List<? extends Character> exList = pcList;
        System.out.println(exList.get(0).toString());
        exList.getLast().receiveDamage(23);
        // exList.add(ac);
        // exList.add(mp);

        List<? super Character> supList = pcList;
        System.out.println(supList.get(0).toString());
        // supList.getFirst().receiveDamage(23);
        supList.add(ac);
        supList.add(ar);
        // PE-CS = Producer Extends, Consumer Super

        System.out.println(ac == acClone);
        System.out.println(ac.equals(acClone));

        String s = ""; // "" = new String();
        int v = 1374243;
        Long val = 1374243L;

        while (v > 0){
            s += String.valueOf((char)v%10);
            v /= 10;
        }
        System.out.println(s);

        // NonPlayableCharacter[] npcs = new NonPlayableCharacter[] {af, mp};
        // Object[] objs = npcs;
        // objs[0] = 0;

        Object o1 = new PlayableCharacter(s, v);

        List<Long> ids  = pcList.stream().map(pc -> pc.getId()).toList();

    }
}


