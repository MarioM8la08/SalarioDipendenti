package it.dipendente;

/**
 * Rappresenta un dipendente generico dell'azienda.
 * Contiene attributi comuni a tutte le categorie contrattuali:
 * - nome
 * - codice fiscale
 * - stipendio base mensile (per gli stagisti sarà 0, poiché percepiscono rimborso spese)
 */
public class Dipendente {
    // Dati anagrafici e retributivi di base
    private String nome;
    private String codiceFiscale;
    private double stipendioBase;

    /**
     * Costruttore base per un dipendente.
     * @param nome nome e cognome del dipendente
     * @param codiceFiscale codice fiscale univoco
     * @param stipendioBase retribuzione base mensile
     */
    public Dipendente(String nome, String codiceFiscale, double stipendioBase) {
        this.nome = nome;
        this.codiceFiscale = codiceFiscale;
        this.stipendioBase = stipendioBase;
    }

    /**
     * @return lo stipendio base mensile
     */
    public double getStipendioBase() {
        return stipendioBase;
    }

    /**
     * @return il nome completo
     */
    public String getNome() {
        return nome;
    }

    /**
     * @return il codice fiscale
     */
    public String getCodiceFiscale() {
        return  codiceFiscale;
    }
}