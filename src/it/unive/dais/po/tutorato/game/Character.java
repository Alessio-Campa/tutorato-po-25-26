package it.unive.dais.po.tutorato.game;

import static java.lang.Math.max;

public class Character extends Entity implements Attacker, Attackable {
    protected int hp;
    protected int maxHp;
    protected int level;

    public Character(String name, int maxHp, int level) {
        super(name);
        this.hp = maxHp;
        this.maxHp = maxHp;
        this.level = level;
    }

    @Override
    public void spawn() {
        System.out.println("Spawning character " + getName());
    }

    @Override
    void despawn() {
        System.out.println("Despawning character " + getName());
    }

    public String getName() {
        return super.getName();
    }

    public int getHp() {
        return hp;
    }

    public void setHp(int hp) {
        this.hp = hp;
    }

    public int getMaxHp() {
        return maxHp;
    }

    public int getLevel() {
        return level;
    }

    public String toString() {
        return "This character is " + getName() + " and its id is: " + getId();
    }

    @Override
    public void receiveDamage(int dmg) {
        setHp(max(getHp() - dmg, 0));
    }

    @Override
    public void attack(Attackable target, int dmg) {
        System.err.println("Inside Generic method");
        if (target instanceof PlayableCharacter pc){
            attack(pc, dmg);
        }
        if (target instanceof NonPlayableCharacter npc){
            attack(npc, dmg);
        }
    }

    public void attack(NonPlayableCharacter target, int dmg) {
        System.err.println("Inside NPC method");
        target.receiveDamage(dmg);
    }

    public void attack(PlayableCharacter target, int dmg) {
        System.err.println("Inside PC method");
        target.receiveDamage(dmg, 2);
    }

    static void fight (Character c1, Character c2) {
        System.out.println("[0] fighting " + c1.getName() + " and " + c2.getName());
    }

    @Override
    public boolean equals(Object other) {
        if (other instanceof Character that) {

            return that.hp == this.hp &&
                    that.maxHp == this.maxHp &&
                    that.level == this.level;
        }
        return false;
    }
}
