package it.unive.dais.po.tutorato.game;

abstract public class Entity {
    static private long nextId = 0;
    private final long  id;
    private final String name;

    public Entity(String name) {
        this.id = nextId++;
        this.name = name;
    }

    abstract public void spawn();

    abstract void despawn();

    public long getId() {
        return id;
    }

    public String getName() {
        return name;
    }
}
