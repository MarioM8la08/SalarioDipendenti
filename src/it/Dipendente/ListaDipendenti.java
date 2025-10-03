package it.Dipendente;
import java.util.ArrayList;
import java.util.List;

public class ListaDipendenti {
    private List<Dipendente> dipendenti = new ArrayList<>();

    public void addDipendente(Dipendente d) {
        dipendenti.add(d);
    }
    public List<Dipendente> getDipendenti() {
        return dipendenti;
    }
}
