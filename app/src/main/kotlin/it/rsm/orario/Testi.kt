package it.rsm.orario

object Testi {
    val NOTE = """Versione 6.2 Test

Novità
• Widget per la schermata Home: mostra ingresso e uscita, le sveglie impostate e, se ci sono, permesso, straordinario e interruzione. Lo sfondo può essere bianco o semitrasparente (si sceglie quando lo aggiungi; tieni premuto sul widget per cambiarlo). Si può ridimensionare: se lo riduci in altezza mostra ingresso e uscita con due righe di sigle: le sveglie (P pranzo, U uscita) e permesso, straordinario, interruzione (P, S, I con la durata). Toccalo per aprire l'app.

Versione 6.1 Test

Novità
• Smart Working: al posto dello straordinario c'è il nuovo riquadro Interruzione. Inserisci inizio e fine: la durata si aggiunge all'uscita e compare in "Uscita Aggiornata".
• In Smart Working interruzione e permesso si possono usare insieme.

Correzioni
• Venerdì: la sveglia della pausa pranzo si calcola dall'ingresso effettivo e viene proposta solo se inserisci permesso o straordinario; altrimenti basta la sveglia di uscita.
• In Smart Working lo straordinario non incide più sul calcolo."""

    val GUIDA = """INSERIRE L'INGRESSO
Tocca Presenza o Smart Working e scegli l'orario di ingresso: l'app calcola subito l'uscita. Puoi cambiare l'orario toccando il riquadro Ingresso.

PRESENZA E SMART WORKING
In Smart Working non sono disponibili spalmato, pausa pranzo estesa e straordinario. Il permesso è disponibile in entrambe le modalità.

SPALMATO
Con lo spalmato l'ingresso va dalle 06:50 alle 08:50; senza, dalle 08:00 alle 10:00. Se entri prima, l'orario viene portato all'inizio della fascia. Se entri dopo, viene mostrato il ritardo.

INTERRUZIONE (SOLO SMART WORKING)
In Smart Working, al posto dello straordinario c'è il riquadro Interruzione. Toccalo: si apre e ti chiede l'inizio e la fine dell'interruzione. Dopo 5 secondi si richiude e mostra la durata. La durata viene aggiunta all'uscita e il risultato compare in "Uscita Aggiornata". Esempio: ingresso 08:00, uscita 16:42; interruzione dalle 10:30 alle 11:30, nuova uscita 17:42. Interruzione e permesso si possono usare insieme: l'interruzione sposta l'uscita in avanti, il permesso la anticipa.

WIDGET
Tieni premuto sulla Home, scegli Widget e poi Orario RSM. Scegli lo sfondo (bianco o semitrasparente). Per ridimensionarlo, tienilo premuto e trascina i bordi: i caratteri restano sempre della stessa dimensione; in formato basso le etichette diventano sigle (sveglie: P pranzo, U uscita; poi P permesso, S straordinario, I interruzione, ciascuna con la durata). Il widget si aggiorna da solo quando cambi gli orari nell'app.

PAUSA PRANZO ESTESA
Attiva l'interruttore, scrivi i minuti totali di pausa (da 16 a 60) e premi Set: l'eccedenza oltre i 15 minuti viene aggiunta all'uscita.

PERMESSO E STRAORDINARIO
Il permesso sottrae il tempo indicato dall'uscita, lo straordinario lo aggiunge. Non si possono usare insieme: impostarne uno azzera l'altro. Il risultato compare in "Uscita Aggiornata". Il venerdì, uno straordinario di almeno 1 ora aggiunge anche 15 minuti.

VENERDÌ
Il venerdì la giornata dura 5 ore e 12 minuti, senza pausa pranzo.

SVEGLIE
L'app propone una sveglia 10 minuti prima dell'uscita. Il venerdì, se inserisci permesso o straordinario, propone anche quella prima della pausa pranzo; senza permesso né straordinario la pausa coincide con l'uscita e basta la sveglia di uscita. Tocca il segno di spunta per aggiungerla all'app Orologio. Se poi cambi gli orari, la sveglia si aggiorna da sola.

AZZERARE
Il pulsante "Azzera gli orari" in fondo cancella ingresso, permesso, straordinario, pausa estesa e le sveglie create dall'app.

SALVATAGGIO
Gli orari inseriti restano salvati per tutta la giornata, anche se chiudi l'app. Il giorno dopo si riparte da zero."""
}
