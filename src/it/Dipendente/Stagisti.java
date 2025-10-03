package it.Dipendente;

public class Stagisti extends Dipendente{
    private double RimborsoSpese;

    public Stagisti(String nome, String codiceFiscale, double rimborsoSpese) {
        super(nome, codiceFiscale, 0);
        this.RimborsoSpese = rimborsoSpese;
    }

    public double getRimborsoSpese() {
        return RimborsoSpese;
    }
}
