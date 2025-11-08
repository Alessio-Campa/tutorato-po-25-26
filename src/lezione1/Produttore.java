package lezione1;

public class Produttore {
    String nome;
    String sedeCentrale;
    Giostra[] catalogo = {null, null};

    public Produttore(String nome, String sedeCentrale) {
        this.nome = nome;
        this.sedeCentrale = sedeCentrale;
    }

    public void addGiostra(Giostra giostra){
        this.catalogo[0] = giostra;
    }

    void printName(){
        System.out.println(nome);
    }

}
