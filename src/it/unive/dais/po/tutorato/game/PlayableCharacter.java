package it.unive.dais.po.tutorato.game;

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

    public void damage(int dmg, double multiplier) {
        setHp((int) max(floor(getHp() - dmg * multiplier), 0));
    }

    @Override
    public String toString() {
        String tmp = super.toString();
        return "[PC] " + tmp + ". Its current xp is "  + getXp();
    }

    static void main() {
        Character pc = new PlayableCharacter("Campa", 90);
        NonPlayableCharacter npc = new NonPlayableCharacter("Pietro Ferrara", 1800, 20, new String[] {"Ciao", "Benvenuti a lezione"});

        Entity e = new NonPlayableCharacter("Alessandra Raffaeta", 103332342, 23423, new String[] {"Lezione di ASD"});
        e.spawn();

        npc.spawn();
        System.out.println(npc.getNextDialog());
        System.out.println(npc.getNextDialog());

        // pc.damage(10, 0.75);
        pc.damage(10);

        System.out.println(pc.toString());
        System.out.println(npc.toString());
    }
}

