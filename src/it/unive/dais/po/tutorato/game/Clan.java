package it.unive.dais.po.tutorato.game;

import java.util.List;

public class Clan<CharacterType extends Character> {
    CharacterType[] players;
    String name;
    Clan(CharacterType[] players, String name) {
        System.out.println("Creating Clan: " + name);
        this.players = players;
        this.name = name;
    }

    static void main() {
        PlayableCharacter ac = new PlayableCharacter("Alessio Campanelli", 90);
        PlayableCharacter pf = new PlayableCharacter("Pietro Ferrara", 1800);
        NonPlayableCharacter af = new NonPlayableCharacter("Alessandra Raffaeta", 1800, 12, new String[] {"Ciao", "Benvenuti a lezione"});
        NonPlayableCharacter mp = new NonPlayableCharacter("Marcello Pelillo", 1800, 12, new String[] {"Ciao", "Benvenuti a lezione"});

        Clan<PlayableCharacter> poGang = new Clan<> (new PlayableCharacter[] {ac, pf}, "PO gang");
        Clan<NonPlayableCharacter> asdGroup = new Clan<> (new NonPlayableCharacter[] {af, mp}, "ASD group");
        Clan<Character> mixed = new Clan<> (new Character[] {ac, pf, af, mp}, "Mixed");
        // Clan<Integer> gildaDeiNumeriPrimi = new Clan<> (List.of(2, 3, 5, 7, 11), "Primes");

        // Clan<Character> genericClan = poGang;

//        NonPlayableCharacter[] npcs = new NonPlayableCharacter[] {af, mp};
//        Object[] objs = npcs;
//        objs[0] = 0;

    }
}


