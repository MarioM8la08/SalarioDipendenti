package it.dipendente;

/**
 * Classe di entry point per una semplice esecuzione dimostrativa.
 * Crea alcuni dipendenti di esempio, stampa la busta paga mensile di ciascuno
 * e il costo aziendale complessivo del mese.
 */
public class Salari {
    public static void main(String[] args) {
        // Inizializza il contenitore dei dipendenti
        ListaDipendenti listaDipendenti = new ListaDipendenti();
        // costanti di configurazione per l'esempio
        final double STIPENDIO_BASE_DIRIGENTE = 3000;
        final double STIPENDIO_BASE_IMPIEGATO = 2000;
        final double PAGA_ORARIA_STRAORDINARIO = 20;
        final double RIMBORSO_MENSILE = 500;
        final double BONUS_ANNUALE_DIRIGENTI = 10000;

        // Creazione di dati di esempio (mock)
        Dirigente dirigente1 = new Dirigente("Mario Rossi", "MRARSS80A01H501U", STIPENDIO_BASE_DIRIGENTE, BONUS_ANNUALE_DIRIGENTI);
        Impiegati impiegato1 = new Impiegati("Luigi Bianchi", "LGBNCH85B02H501U", STIPENDIO_BASE_IMPIEGATO, 10, PAGA_ORARIA_STRAORDINARIO);
        Impiegati impiegato2 = new Impiegati("Anna Verdi", "ANVRDI90C03H501U", STIPENDIO_BASE_IMPIEGATO, 5, PAGA_ORARIA_STRAORDINARIO);
        Stagisti stagista1 = new Stagisti("Paolo Neri", "PLNRRI95D04H501U", RIMBORSO_MENSILE);
        Stagisti stagista2 = new Stagisti("Sara Gialli", "SRGLLI00E05H501U", RIMBORSO_MENSILE);

        // Popola la lista
        listaDipendenti.addDipendente(dirigente1);
        listaDipendenti.addDipendente(impiegato1);
        listaDipendenti.addDipendente(impiegato2);
        listaDipendenti.addDipendente(stagista1);
        listaDipendenti.addDipendente(stagista2);

        // Calcola e stampa gli stipendi
        CalcolaSalario calcolaSalario = new CalcolaSalario();
        for (Dipendente d : listaDipendenti.getDipendenti()) {
            double stipendio = calcolaSalario.calcolaStipendio(d);
            System.out.println("Dipendente: " + d.getNome() + ", Stipendio Mensile: " + stipendio);
        }

        // Calcola e stampa il costo totale aziendale
        double costoTotale = CostoAziendale.calcolaCostoAziendale(listaDipendenti);
        System.out.println("Costo Totale Aziendale Mensile: " + costoTotale);
    }
}
