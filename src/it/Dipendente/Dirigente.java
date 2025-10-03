package it.Dipendente;

public class Dirigente extends Dipendente {
    private double BonusAnnuale;

    public Dirigente(String nome, String codiceFiscale, double stipendioBase, double bonusAnnuale) {
        super(nome, codiceFiscale, stipendioBase);
        this.BonusAnnuale = bonusAnnuale;
    }

    public double getBonusAnnuale() {
        return BonusAnnuale;
    }
}
