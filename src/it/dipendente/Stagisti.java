package it.dipendente;

/**
 * Modello per gli stagisti.
 * Estende {@link Dipendente} e rappresenta lavoratori che non hanno uno stipendio base
 * ma percepiscono un rimborso spese mensile. La durata del tirocinio può essere espressa in mesi.
 */
public class Stagisti extends Dipendente{
    // Importo del rimborso spese mensile riconosciuto allo stagista
    private double RimborsoSpese;

    // Durata del tirocinio in mesi (opzionale, non influisce sul calcolo della busta paga)
    private Integer durataMesi;

    /**
     * Costruttore minimo: specifica solo il rimborso spese; lo stipendio base è fissato a 0.
     * @param nome nome e cognome
     * @param codiceFiscale codice fiscale univoco
     * @param rimborsoSpese importo del rimborso spese mensile
     */
    public Stagisti(String nome, String codiceFiscale, double rimborsoSpese) {
        super(nome, codiceFiscale, 0);
        this.RimborsoSpese = rimborsoSpese;
    }

    /**
     * Costruttore esteso che include anche la durata del tirocinio in mesi.
     * @param nome nome e cognome
     * @param codiceFiscale codice fiscale univoco
     * @param rimborsoSpese importo del rimborso spese mensile
     * @param durataMesi durata del contratto di stage in mesi
     */
    public Stagisti(String nome, String codiceFiscale, double rimborsoSpese, Integer durataMesi) {
        this(nome, codiceFiscale, rimborsoSpese);
        this.durataMesi = durataMesi;
    }

    /**
     * @return rimborso spese mensile
     */
    public double getRimborsoSpese() {
        return RimborsoSpese;
    }

    /**
     * @return durata del tirocinio in mesi (può essere null se non valorizzata)
     */
    public Integer getDurataMesi() {
        return durataMesi;
    }
}
