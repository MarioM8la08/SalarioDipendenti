# Stipendio - Documentazione del progetto

Questo progetto implementa un semplice sistema per calcolare la busta paga mensile di diverse categorie di personale aziendale (dirigenti, impiegati, stagisti) e il costo aziendale complessivo.

## Regole di business
- Dirigente: stipendio base + (bonus annuale / 12)
- Impiegati: stipendio base + (ore straordinarie * paga oraria)
- Stagisti: solo rimborso spese mensile (stipendio base = 0)

## Panoramica classi (package `it.dipendente`)

- `Dipendente`
  - Modello base comune a tutte le persone che lavorano in azienda.
  - Campi: `nome`, `codiceFiscale`, `stipendioBase`.
  - Fornisce i getter per i campi; è esteso dalle classi specifiche.

- `Dirigente`
  - Estende `Dipendente` aggiungendo `bonusAnnuale`.
  - Il bonus è ripartito mensilmente nel calcolo della busta paga (bonus/12).

- `Impiegati`
  - Estende `Dipendente` aggiungendo `oreStraordinarie` e `pagaOraria` per lo straordinario.
  - La retribuzione del mese somma lo straordinario (ore * paga oraria) allo stipendio base.

- `Stagisti`
  - Estende `Dipendente` e rappresenta chi percepisce unicamente un `rimborsoSpese` mensile.
  - Campo opzionale `durataMesi` (non influisce sul calcolo della busta paga).

- `ListaDipendenti`
  - Semplice contenitore tipizzato di `Dipendente` con metodi per aggiungere e leggere la lista.

- `CalcolaSalario`
  - Servizio di calcolo della busta paga mensile di un singolo `Dipendente`.
  - Applica la regola corretta in base al tipo concreto (Dirigente/Impiegati/Stagisti/Default).

- `CostoAziendale`
  - Funzione di utilità che itera una `ListaDipendenti` e somma il costo mensile per ciascuno, usando le stesse regole di `CalcolaSalario`.

- `Salari`
  - Classe con `main` di esempio: crea alcuni dipendenti, stampa la busta paga di ciascuno e il costo totale aziendale del mese.

## Flusso tipico
1. Si popolano le istanze specializzate (`Dirigente`, `Impiegati`, `Stagisti`).
2. Le si inserisce in `ListaDipendenti`.
3. Per ciascun dipendente si invoca `CalcolaSalario.calcolaStipendio(...)` per ottenere la busta paga mensile.
4. Facoltativamente, si calcola il costo totale con `CostoAziendale.calcolaCostoAziendale(lista)`.
