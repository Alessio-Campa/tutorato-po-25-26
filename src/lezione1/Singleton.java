package lezione1;

public class Singleton {
    public int num = 0;
    private static Singleton instance = null;

    private Singleton() {
    }

    public static Singleton getInstance() { // factory method
        if (instance == null){
            instance = new Singleton();
        }
        return instance;
    }

    public static void main(String[] args) {
        Singleton singleton = Singleton.getInstance();
        Singleton singleton1 = Singleton.getInstance();
        singleton.num = 1;

        System.out.println(singleton1.num);
        System.out.println(singleton.num);
    }

}
