package model;

public class Corso implements Comparable<Corso> {
    private int id;
    private String titolo;
    private String codice;
    private int numPartecipanti;

    public Corso(int id, String titolo, String codice, int numPartecipanti) {
        this.id = id;
        this.titolo = titolo;
        this.codice = codice;
        this.numPartecipanti = numPartecipanti;
    }

    public int getId() { return id; }
    public String getTitolo() { return titolo; }
    public String getCodice() { return codice; }
    public int getNumPartecipanti() { return numPartecipanti; }

    @Override
    public int compareTo(Corso other) {
        return this.id - other.id;
    }
}
