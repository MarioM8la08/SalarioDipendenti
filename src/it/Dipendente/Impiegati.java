package it.Dipendente;

public class Impiegati extends Dipendente {
    private Integer oreStraordinarie;
    private Double pagaOraria;

    public Impiegati(String nome, String codiceFiscale, double stipendioBase, Integer oreStraordinarie, Double pagaOraria) {
        super(nome, codiceFiscale, stipendioBase);
        this.oreStraordinarie = oreStraordinarie;
        this.pagaOraria = pagaOraria;
    }

    public double getOreStraordinarie() {
        return oreStraordinarie;
    }

    public double getPagaOraria() {
        return pagaOraria;
    }
}
