package it.unive.dais.po.tutorato.game;

import it.unive.dais.po.tutorato.Rectangle;

import java.util.List;
import java.util.Objects;

import static java.lang.Math.floor;
import static java.lang.Math.max;

public class PlayableCharacter extends Character {
    private int xp;

    public PlayableCharacter(String nome, int maxHp) {
        super(nome, maxHp, 1);
        this.xp = 0;
    }

    public void setMaxHp(int maxHp) {
        this.maxHp = maxHp;
    }

    public int getXp() {
        return xp;
    }

    public void addXp(int xp) {
        this.xp += xp;
        if (this.xp >= this.level * 4000){
            this.levelUp();
        }
    }

    private void levelUp() {
        this.level++;
        this.maxHp *= 1.5;
    }

    public void receiveDamage(int dmg, double multiplier) {
        setHp((int) max(floor(getHp() - dmg * multiplier), 0));
    }

    @Override
    public String toString() {
        String tmp = super.toString();
        return "[PC] " + tmp + ". Its current xp is "  + getXp();
    }

    @Override
    public boolean equals(Object o) {
        if (!(o instanceof PlayableCharacter that)) return false;
        if (!super.equals(o)) return false;
        return xp == that.xp;
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(xp);
    }

    static void main() {
        PlayableCharacter pc = new PlayableCharacter("Alessio Campanelli", 90);
        NonPlayableCharacter npc = new NonPlayableCharacter("Pietro Ferrara", 1800, 20, new String[] {"Ciao", "Benvenuti a lezione"});

        Entity e = new NonPlayableCharacter("Alessandra Raffaeta", 103332342, 23423, new String[] {"Lezione di ASD"});
        e.spawn();

        // Istanziare = new Classe(...);
        System.out.println(pc.getHp());
        Attackable a = pc; // Tipo dinamico: Playable Character, Tipo statico: Attackable (alias di pc)
        a.receiveDamage(10);
        System.out.println(pc.getHp());

        npc.spawn();
        // System.out.println(npc.getNextDialog());
        // System.out.println(npc.getNextDialog());

        // pc.damage(10, 0.75);

        npc.attack(pc, 1000);


        System.out.println(pc.toString());
        System.out.println(npc.toString());


        Character.fight(pc, npc);
    }
}

