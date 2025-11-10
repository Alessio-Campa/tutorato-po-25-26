package lezione1;

public class Giostra {
    private static int numeroGiostre = 0;

    private int id;
    private String nome;
    private Produttore produttore;
    private int maxNumeroPersone;
    private int numeroPersoneCurr = 0;
    private double prezzoBiglietto;
    private int numeroPersoneSalite = 0;
    private int bigliettiVenduti = 0;

    public Giostra(String nome,
                   Produttore produttore,
                   int maxNumeroPersone,
                   double prezzoBiglietto) {
        this(produttore, maxNumeroPersone, prezzoBiglietto);
        this.nome = nome;
        System.out.println("Costruisco la lezione1.Giostra '"+ this.nome + "' il cui produttore è " + this.produttore.nome);
    }

    public Giostra(Produttore produttore,
                   int maxNumeroPersone,
                   double prezzoBiglietto) {
        this.produttore = produttore;
        this.maxNumeroPersone = maxNumeroPersone;
        this.prezzoBiglietto = prezzoBiglietto;
        this.id = Giostra.numeroGiostre++;
        produttore.addGiostra(this);
    }

    public Giostra(Giostra g) { // copy constructor
        this(g.nome, g.produttore, g.maxNumeroPersone, g.prezzoBiglietto);
        this.id = g.id;
    }

    public double vendiBiglietto(int numeroPersone){
        this.bigliettiVenduti += numeroPersone;
        return prezzoBiglietto * numeroPersone;
    }

    public void sali(int numeroPersone){
        if (numeroPersoneCurr + numeroPersone > maxNumeroPersone){
            return;
        }
        if (numeroPersoneCurr + numeroPersone > bigliettiVenduti){
            System.out.println("Al ladro!");
            return;
        }
        this.numeroPersoneSalite += numeroPersone;
        this.numeroPersoneCurr += numeroPersone;
    }

    public void scendi(int numeroPersone){
        if (numeroPersoneCurr - numeroPersone < 0){
            return;
        }
        numeroPersoneCurr -= numeroPersone;
    }

    public double getGuadagni(){
        return bigliettiVenduti * prezzoBiglietto;
    }

    public void getStato(){
        System.out.println("Persone sulla giostra al momento: " + numeroPersoneCurr);
    }

    public String getProducerName() {
        return produttore.nome;
    }


    public static void main(String[] args) {
        Produttore zamperla = new Produttore("Zamperla", "Vicenza");
        zamperla.printName();

        Giostra tagada = new Giostra("Tagada", zamperla, 30, 3.50);
        System.out.println("ID: " + tagada.id);
        Giostra progettoSegreto = new Giostra(zamperla, 300, 50);
        System.out.println("ID: " + progettoSegreto.id);
        System.out.println("ID: " + tagada.id);

        System.out.println();
        System.out.println(Giostra.numeroGiostre);
        System.out.println();

        System.out.println("Catalogo: ");
        System.out.println(zamperla.catalogo[0].nome);

        tagada.sali(8);
        tagada.getStato();
        tagada.sali(2);
        tagada.getStato();
        tagada.scendi(10);
        tagada.getStato();
    }

}
