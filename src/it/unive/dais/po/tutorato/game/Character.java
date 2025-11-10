package it.unive.dais.po.tutorato.game;

import static java.lang.Math.max;

public class Character extends Entity {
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

    public void damage(int dmg) {
        setHp(max(getHp() - dmg, 0));
    }


}
