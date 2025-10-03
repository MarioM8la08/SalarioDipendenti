package it.Dipendente;

public class Dipendente {
    private String nome;
    private String codiceFiscale;
    private double stipendioBase;

    public Dipendente(String nome, String codiceFiscale, double stipendioBase) {
        this.nome = nome;
        this.codiceFiscale = codiceFiscale;
        this.stipendioBase = stipendioBase;
    }

    public double getStipendioBase() {
        return stipendioBase;
    }

    public String getNome() {
        return nome;
    }

    public String getCodiceFiscale() {
        return  codiceFiscale;
    }
}