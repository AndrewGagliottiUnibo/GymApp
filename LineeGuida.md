# LINEE GUIDA PROGETTO PUMPCRAFTSTUDIO

## 1. Temi e argomenti coperti

- Android 14, Material 3, Jetpack Composo + Kotlin.
- Kotlin e Jetpack compose per la struttura base dell'app.
- Navigation.
- Autenticazione sia con room (nuovo profilo) sia con Firebase (Credential manager con account Google).
- Room come database dell'app + Catalogo esercizi da API esterna (WGER + cache catalogo); garantire liberta' di creazione delle schede.
- Datastore per temi, palette e obiettivi giornalieri
- Health connect per gestione dati biometrici + progressi allenamenti (grafici)
- Gestione dati personali solo da pagina Profilo (collegamento Health Connect Si'/No e registrazione peso corporeo se non presente). Registrazione dati personali per: passi, calorie bruciate.
- Gamification: temi e avatar sbloccabili tramite PumpCrediti: ottenibili ad ogni obiettivo completato.
- Temi: chiaro, scuro, sistema (gratis), Crimson Red, Midnight Purple, Forest Green, Grey Shade, Yellow Sun (sbloccabili) + Palette dinamica (Monet) come unlock finale.
- Avatar: Uomo, Donna (Gratis), Red Orb, Moon, Tree, Car, Sun.
- Scheda allenamento con esercizi che registra stato di Attiva, Disattiva nell'elenco schede. Possiede stato in corso, da eseguire e completata se attiva.

## 2. Schermate

- *Caricamento*: logo + barra di avanzamento, su dispositivi piu' moderni, visualizzazione rapida logo.
Al primo avvio mostrare tutorial app.
Login utente (o registrazione).
- *Tutorial*: mostrare e riassumere scopo app in qualche schermata (massimo 3 schermate). pulsanti di direzione (avanti/salta) e gesture per scorrere tutorial. Tutorial e info aggiuntive nelle impostazioni.
- *Login/Registrazione*: registrazione tramite account creato in locale oppure tramite dati account Google. Questo si fa per proteggere i dati dell'utente all'interno della applicazione. Firebase fornisce dati base (nome, e-mail), altre info vanno inserite dall'utente a mano, come data di nascita e peso. La sessione deve rimanere valida anche offline (one time login). Gestire bene status login con account google.
Possibilita' di inserire una foto profilo personale.

- *Home page*: benvenuto in app, icona carrello in alto a destra, bottom bar di navigazione tramite icone Material(*Home*, *Schedario*, *Statistiche*, *Traguardi*,  *Profilo e Impostazioni*).
Schede preferite (massimo 3, poi bottone a sezione *Schedario*) oppure nessuna scheda attiva, bottone per andare alla sezione Schedario (se ne vuole attivare una disattivata, supponiamo sappiano usare l'app). Mostrare allenamento in corso se app crasha oppure utente chiude accidentalmente.
Tripla di card per obiettivi "salute": Calorie bruciate, Passi, Allenamento giornialero (ok anche se solo traguardo passi).
Sincronizzazione smartwatch.
Saldo PumpCrediti, tasto sotto che riporta al negozio.

- *Schedario*: card che mostrano le schede registrate con filtri per ricerca. Toccare per aprire dettaglio scheda e modificare.
Filtri: Tutte, attive,  disattive (stato), Lower Body, Upper Body, Total Body, Libero (focus).
- *Scheda*: contiente dati su esercizi e tipologia. Nome scheda, Tipo scheda, Stato Scheda, Esercizi presenti (serie, ripetizioni, tempi di pausa e esecuzione, carico). Se aperta a seguito di un crtash o chiusura, deve tenere traccia degli esercizi svolti fino all'interruzione.
Possibilita' di attivare e disattivare, modificare esercizi, duplicare scheda (creazione variantyi da quella nuova), eliminare la scheda, aggiungere la scheda ai preferiti. Possibilita' di vedere nel dettaglio anche gli esercizi inseriti (card che estende informazioni) ma eliminabili o modificabili solo nell'editor.
- *Editor Scheda*: creazione scheda di allenamento con i seguenti campi: nome scheda, tipologia scheda, stato scheda, esercizi. Per ciascun esercizio e' possibile inserire: serie, ripetizioni, carico usato, tempo di recupero, cadenza esecuzione (rapido, normale, lento) da cui si calcola poi il tempo di esecuzione totale dell'esercizio. Un esercizio puo' fare o meno parte di un circuito (esercizi eseguiti assieme senza riposo, eseguo una serie per ogni esercizio del circuito, poi riposo, poi riprendo).
- *Catalogo Esercizi*: gli esercizi si recuperano da un catalogo tramite API, che recuperano immagine, nome esercizi e muscoili coinvolti. ricerca esercizi per nome e filtri che riguardano muscoli o attrezzi. Possibilita' di vedere i dettagli dell'esercizio tramite card e di selezionarlo per poterlo aggiungere alla scheda. Dall'API i dati vengono scaricati, salvati e mostrati nella cache di Room, quindi e' necessario un primo download del catalogo. Successivamente gli esercizi fanno parte dell'app. Valutare altre soluzioni in corso d'opera.
Nel dettagliom degli esercizi mostrare immagini, descrizione, muscoli coinvolti, attrezzi.
Se l'esercizio viene inserito in scheda mostrare anche il quantitivo di carico scelto.
- *Allenamento in corso*: scelta una scheda, si preme il pulsante di avvio allenamento. da qui, il programma tiene traccia della durata totale dell'allenamento (tempo reale). Si sceglie un esercizio della scheda e una volta premuto il pulsante FAB "Pronto" al centor dello schermo, l'esercizio parte. Ciclo temporale di cooldown iniziale di 5s, tempo esecuzione, tempo riposo. Dopo l'esecuzione, e' necessario confermare che si e' completata una serie per passare al recupero. Ogni cambio di fase di un esercizio viene contrassegnata da dei suoni acustici (**da determinare**). Se si vuole, si puo' uscire da un esercizio prima del previsto. Le azioni possibili sul telefono, durante una esecuzione, sono pausa, riprendi, salta o interrompi (si perdono le serie fatte fino a quel momento). Ad ogni serie, si salva subito il risultato in Room, se l'app va in background, usiamo una notifica per far vedere l'avanzamento della sessione di allenamento. La notifica permette di tornare all'allenamento in corso. I comandi funzionano anche dalla notifica.
Un esercizio completato appare spuntato o barrato dall'elenco. Una volta terminato un allenamento, si potra' procedere a un riepilogo di fine allenamento.
- *Riepilogo allenamento*: al termine, apparare subito la schermata di un premio guadagnato (fine allenamento), poi il riepilogo mostra i progressi e i dati registrati durante tutto l'allenamento. E' possibile inserire una foto opzionale per guadagnare ancora piu' crediti. L'immagine verra' salvata in galleria, se si vuole.
Terminato un allenamento, si riporta anche la sua durata totale reale (da Pronto a Termina allenamento).
- *Obiettivo raggiunto*: icona badge, crediti guadagnati e l'obiettivo raggiunto, tasto condividi (ispirato ai giochi di LinkedIn).

- *Statistiche e Dati Biometrici*: statistiche in cui si riportano grafici; allenamenti effettuati durante la settimana, progressi in termini di volume e numero di allenamenti nel tempo, carichi degli esercizi, calorie bruciate e andamento peso. Possibilita' di vedere i dati sia in visione settimanale che mensile.
Si riportano sostanzialmente: allenamento fatto si' o no, filtri di selezione per settimana e mese. Lettura di dati da Health connect per importare dati mancanti. Si usano i grafici di Compose.
**Da determinare** in corso d'opera come mostrare tutti i grafici dei singoli esercizi.

- *Traguardi*: la shcermata mostra i traguardi giornalieri da raggiungere e 2 traguardi speciali:
    - Accesso Giornaliero: 10 crediti, giornaliero
    - Obiettivo calorico: 30 crediti, giornaliero.
    - Allenamento completato: 30 crediti, giornaliero.
    - Foto post-workout: 10 crediti, giornaliero.
    - Condivisione sui social: 10 crediti, giornaliero.
    - Registrazione peso: 100 crediti, settimanale.
    - Collegamento dati biometrici: 500 crediti, one time.
Salvataggio progressi e crediti in Room. Mostrare giorni di attivita' consecutivi, bottone per accesso a negozio.
- *Negozio*: articoli da comprare divisi per temi e avatar. Ogni tema costa 2000 crediti, il dinamico si puo' comprare dopo aver comprato gli altri. Ogni avatar costa 500 crediti. In alto viene mostrato il saldo.

- *Impostazioni*: Diviso per sezioni, riporta
    - Generale: Account e informazioni personali, personalizzazione (dove applicare i temi), rivedi tutorial. Da account e' possibile cancellare il profilo.
    - Permessi: collegamento wearable, collegamento con Health connect, notifiche.
    - Privacy e Info: Policy, Termini di utilizzo, Licenze, Contatti, Versione, Logout.
Nel profilo si mostrano nome, cognome, data dio nascita, peso corporeo attuale, e-mail. Immagine profilo personalizzabile tramite foto o avatar.
In personalizzazione, si possono scegliere i temi, le unita' di misura da usare, gestione avvisi sonori on/off.

## 3. Diagrammi eventuali
Vedi cartella diagrams/
