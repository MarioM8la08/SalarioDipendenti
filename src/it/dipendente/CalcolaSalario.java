package it.dipendente;

/**
 * Servizio di calcolo che restituisce la busta paga mensile di un Dipendente.
 * Regole di business implementate:
 * - Dirigente: stipendio base + (bonus annuale / 12)
 * - Impiegati: stipendio base + (ore straordinarie * paga oraria)
 * - Stagisti: solo rimborso spese mensile
 * - Default (qualsiasi altro Dipendente): stipendio base
 */
public class CalcolaSalario {
    /**
     * Calcola lo stipendio mensile per il dipendente passato.
     * @param d dipendente di cui calcolare la busta paga (non nullo)
     * @return importo mensile in euro
     */
    public double calcolaStipendio(Dipendente d) {
        // In base al tipo concreto del dipendente applico la regola dedicata
        if (d instanceof Dirigente) {
            Dirigente dirigente = (Dirigente) d;
            // Bonus annuale ripartito su 12 mesi
            return dirigente.getStipendioBase() + dirigente.getBonusAnnuale() / 12;
        } else if(d instanceof Impiegati){
            Impiegati impiegato = (Impiegati) d;
            // Compenso straordinario: ore * paga oraria, aggiunto allo stipendio base
            return impiegato.getStipendioBase() + (impiegato.getOreStraordinarie() * impiegato.getPagaOraria());
        } else if (d instanceof Stagisti) {
            Stagisti stagista = (Stagisti) d;
            // Gli stagisti percepiscono solo un rimborso spese mensile
            return stagista.getRimborsoSpese();
        } else {
            // Caso generico: restituisco lo stipendio base
            return d.getStipendioBase();
        }
    }
}
