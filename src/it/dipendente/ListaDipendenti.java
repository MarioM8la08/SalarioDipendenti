package it.dipendente;
import java.util.ArrayList;
import java.util.List;

/**
 * Contenitore tipizzato dei dipendenti dell'azienda.
 * Fornisce metodi minimi per aggiungere un dipendente e ottenere la lista completa.
 */
public class ListaDipendenti {
    // Collezione interna mutabile dei dipendenti (ordine di inserimento preservato)
    private List<Dipendente> dipendenti = new ArrayList<>();

    /**
     * Aggiunge un dipendente alla lista.
     * @param d istanza non nulla di {@link Dipendente}
     */
    public void addDipendente(Dipendente d) {
        dipendenti.add(d);
    }

    /**
     * Restituisce la lista interna dei dipendenti.
     * Nota: restituisce la lista mutabile; per evitare modifiche esterne si potrebbe
     * in futuro esporre una vista non modificabile.
     * @return lista dei dipendenti
     */
    public List<Dipendente> getDipendenti() {
        return dipendenti;
    }
}
