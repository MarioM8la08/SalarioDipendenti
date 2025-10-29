package it.dipendente;

/**
 * Modello per i dirigenti.
 * Estende {@link Dipendente} aggiungendo il concetto di bonus annuale,
 * che viene erogato come quota mensile (bonus / 12) nel calcolo della busta paga.
 */
public class Dirigente extends Dipendente {
    // Bonus annuale lordo spettante al dirigente
    private double BonusAnnuale;

    /**
     * Costruisce un dirigente con retribuzione base e bonus annuale.
     * @param nome nome e cognome
     * @param codiceFiscale codice fiscale univoco
     * @param stipendioBase retribuzione base mensile
     * @param bonusAnnuale bonus lordo annuo
     */
    public Dirigente(String nome, String codiceFiscale, double stipendioBase, double bonusAnnuale) {
        super(nome, codiceFiscale, stipendioBase);
        this.BonusAnnuale = bonusAnnuale;
    }

    /**
     * @return il bonus lordo annuo
     */
    public double getBonusAnnuale() {
        return BonusAnnuale;
    }
}
