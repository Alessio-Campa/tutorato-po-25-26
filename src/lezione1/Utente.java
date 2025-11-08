package lezione1;

public class Utente {
    private String password;

    Utente(String password) {
        this.password = password;
    }

    public void meet(Utente u) {
        System.out.println(u.password);
    }

    static void main() {
        Utente utente1 = new Utente("123");
        Utente utente2 = new Utente("5678");

        utente2.meet(utente1);
    }
}
