package it.unive.dais.po.tutorato.game;

public interface Attacker {
    default void attack(Attackable target, int dmg){
        target.receiveDamage(dmg);
    }
}
