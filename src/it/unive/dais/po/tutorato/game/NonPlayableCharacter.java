package it.unive.dais.po.tutorato.game;

import static java.lang.Math.floor;
import static java.lang.Math.max;

public class NonPlayableCharacter extends Character { // NPC
    private String[] dialogs;
    private int currDialog = 0;

    public NonPlayableCharacter(String nome, int maxHp, int level, String[] dialogs) {
        super(nome, maxHp, level);
        this.dialogs = dialogs;
    }

    public String getNextDialog() {
        return dialogs[currDialog++];
    }


    @Override
    public String toString() {
        String tmp = super.toString();
        return "[NPC] " + tmp;
    }


}
