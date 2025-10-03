package it.Dipendente;

public class Salari {
    public static void main(String[] args) {
        ListaDipendenti listaDipendenti = new ListaDipendenti();
        // costanti
        final double STIPENDIO_BASE_DIRIGENTE = 3000;
        final double STIPENDIO_BASE_IMPIEGATO = 2000;
        final double PAGA_ORARIA_STRAORDINARIO = 20;
        final double RIMBORSO_MENSILE = 500;
        final double BONUS_ANNUALE_DIRIGENTI = 10000;

        // mock data
        Dirigente dirigente1 = new Dirigente("Mario Rossi", "MRARSS80A01H501U", STIPENDIO_BASE_DIRIGENTE, BONUS_ANNUALE_DIRIGENTI);
        Impiegati impiegato1 = new Impiegati("Luigi Bianchi", "LGBNCH85B02H501U", STIPENDIO_BASE_IMPIEGATO, 10, PAGA_ORARIA_STRAORDINARIO);
        Impiegati impiegato2 = new Impiegati("Anna Verdi", "ANVRDI90C03H501U", STIPENDIO_BASE_IMPIEGATO, 5, PAGA_ORARIA_STRAORDINARIO);
        Stagisti stagista1 = new Stagisti("Paolo Neri", "PLNRRI95D04H501U", RIMBORSO_MENSILE);
        Stagisti stagista2 = new Stagisti("Sara Gialli", "SRGLLI00E05H501U", RIMBORSO_MENSILE);
        listaDipendenti.addDipendente(dirigente1);
        listaDipendenti.addDipendente(impiegato1);
        listaDipendenti.addDipendente(impiegato2);
        listaDipendenti.addDipendente(stagista1);
        listaDipendenti.addDipendente(stagista2);

        CalcolaSalario calcolaSalario = new CalcolaSalario();
        for (Dipendente d : listaDipendenti.getDipendenti()) {
            double stipendio = calcolaSalario.calcolaStipendio(d);
            System.out.println("Dipendente: " + d.getNome() + ", Stipendio Mensile: " + stipendio);
        }

        double costoTotale = CostoAziendale.calcolaCostoAziendale(listaDipendenti);
        System.out.println("Costo Totale Aziendale Mensile: " + costoTotale);
    }
}
