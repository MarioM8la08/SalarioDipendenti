package it.Dipendente;

public class CostoAziendale {
    public static double calcolaCostoAziendale(ListaDipendenti lista) {
        double costoTotale = 0.0;

        for (Dipendente d : lista.getDipendenti()) {
            if (d instanceof Dirigente) {
                Dirigente dirigente = (Dirigente) d;
                costoTotale += dirigente.getStipendioBase() + dirigente.getBonusAnnuale() / 12;
            }
            else if (d instanceof Impiegati) {
                Impiegati impiegato = (Impiegati) d;
                costoTotale += impiegato.getStipendioBase() + (impiegato.getOreStraordinarie() * impiegato.getPagaOraria());
            } else if (d instanceof Stagisti) {
                Stagisti stagista = (Stagisti) d;
                costoTotale += stagista.getRimborsoSpese();
            }
        }

        return costoTotale;
    }
}
