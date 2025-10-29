package it.dipendente;

/**
 * Modello per gli impiegati.
 * Estende {@link Dipendente} aggiungendo le informazioni relative allo
 * straordinario: numero di ore effettuate nel mese e paga oraria per tali ore.
 */
public class Impiegati extends Dipendente {
    // Numero di ore di straordinario svolte nel mese
    private Integer oreStraordinarie;
    // Compenso orario per ciascuna ora di straordinario
    private Double pagaOraria;

    /**
     * Costruisce un impiegato con i dati anagrafici, retribuzione base e dettagli straordinario.
     * @param nome nome e cognome
     * @param codiceFiscale codice fiscale univoco
     * @param stipendioBase retribuzione base mensile
     * @param oreStraordinarie ore di straordinario svolte nel mese
     * @param pagaOraria tariffa oraria per lo straordinario
     */
    public Impiegati(String nome, String codiceFiscale, double stipendioBase, Integer oreStraordinarie, Double pagaOraria) {
        super(nome, codiceFiscale, stipendioBase);
        this.oreStraordinarie = oreStraordinarie;
        this.pagaOraria = pagaOraria;
    }

    /**
     * @return ore di straordinario svolte nel mese
     */
    public double getOreStraordinarie() {
        return oreStraordinarie;
    }

    /**
     * @return paga oraria per lo straordinario
     */
    public double getPagaOraria() {
        return pagaOraria;
    }
}
