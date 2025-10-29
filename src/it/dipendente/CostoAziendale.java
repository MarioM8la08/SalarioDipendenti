package it.dipendente;

/**
 * Utilità per calcolare il costo aziendale mensile complessivo dei dipendenti.
 * Scorre la lista e somma la retribuzione mensile di ciascuno applicando
 * le stesse regole di CalcolaSalario.
 */
public class CostoAziendale {
    /**
     * Somma i costi mensili di tutti i dipendenti presenti in lista.
     * @param lista contenitore dei dipendenti
     * @return costo totale mensile in euro
     */
    public static double calcolaCostoAziendale(ListaDipendenti lista) {
        double costoTotale = 0.0;

        // Per ogni dipendente applico la regola specifica in base al tipo concreto
        for (Dipendente d : lista.getDipendenti()) {
            if (d instanceof Dirigente) {
                Dirigente dirigente = (Dirigente) d;
                // Stipendio base + quota mensile del bonus annuale
                costoTotale += dirigente.getStipendioBase() + dirigente.getBonusAnnuale() / 12;
            }
            else if (d instanceof Impiegati) {
                Impiegati impiegato = (Impiegati) d;
                // Stipendio base + compenso per lo straordinario del mese
                costoTotale += impiegato.getStipendioBase() + (impiegato.getOreStraordinarie() * impiegato.getPagaOraria());
            } else if (d instanceof Stagisti) {
                Stagisti stagista = (Stagisti) d;
                // Gli stagisti contribuiscono col solo rimborso spese mensile
                costoTotale += stagista.getRimborsoSpese();
            }
        }

        return costoTotale;
    }
}
