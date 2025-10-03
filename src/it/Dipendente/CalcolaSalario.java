package it.Dipendente;

public class CalcolaSalario {
    public double calcolaStipendio(Dipendente d) {
        if (d instanceof Dirigente) {
            Dirigente dirigente = (Dirigente) d;
            return dirigente.getStipendioBase() + dirigente.getBonusAnnuale() / 12;
        } else if(d instanceof Impiegati){
            Impiegati impiegato = (Impiegati) d;
            return impiegato.getStipendioBase() + (impiegato.getOreStraordinarie() * impiegato.getPagaOraria());
        } else if (d instanceof Stagisti) {
            Stagisti stagista = (Stagisti) d;
            return stagista.getRimborsoSpese();
        } else {
            return d.getStipendioBase();
        }
    }
}
