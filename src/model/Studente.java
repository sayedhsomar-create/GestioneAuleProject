package model;

public class Studente implements Comparable<Studente> {
    private int id;
    private String nome;
    private String cognome;
    private String codFiscale;
    private int corsoIscritto;

    public Studente(int id, String nome, String cognome, String codFiscale, int corsoIscritto) {
        this.id = id;
        this.nome = nome;
        this.cognome = cognome;
        this.codFiscale = codFiscale;
        this.corsoIscritto = corsoIscritto;
    }

    public int getId() { return id; }
    public String getNome() { return nome; }
    public String getCognome() { return cognome; }
    public String getCodFiscale() { return codFiscale; }
    public int getCorsoIscritto() { return corsoIscritto; }

    @Override
    public int compareTo(Studente other) {
        return this.id - other.id;
    }
}
