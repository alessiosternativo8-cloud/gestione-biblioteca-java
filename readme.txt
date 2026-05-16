# 📚 Sistema Gestionale Biblioteca comunale

Questo software, scritto in linguaggio Java, è un sistema gestionale completo progettato per l'amministrazione e la fruizione di una biblioteca. L'applicazione è stata interamente sviluppata in **Java Swing** adottando il pattern architetturale **MVC (Model-View-Controller)**, una scelta strutturale che garantisce una netta e rigorosa separazione tra la logica di business (gestione dei dati, persistenza e regole del dominio) e l'interfaccia grafica (interazione utente), la quale si presenta con un'estetica essenziale e priva di elementi puramente decorativi.
Lo sviluppo si è infatti concentrato sulla copertura di una buona parte di casi d'uso che una piattaforma reale dovrebbe supportare. Tra questi, spiccano il controllo rigoroso sulla concorrenza delle copie disponibili, la gestione dinamica delle sessioni utente in base ai ruoli (Amministratore/Cliente), i vincoli transazionali sui prestiti e l'integrità referenziale del database relazionale.

---

## 🛠️ Funzionalità Principali

*   **Autenticazione**: Sistema di login con distinzione automatica dei ruoli (Amministratore / Cliente).
*   **Interfaccia Cliente**: 
    *   Visualizzazione del catalogo libri in tempo reale.
    *   Doppio click su una riga per aprire i dettagli (Trama del libro o Biografia dell'autore).
    *   Gestione dei propri prestiti e restituzione dei libri con aggiornamento automatico delle disponibilità.
*   **Interfaccia Amministratore**:
    *   Pannello di controllo per la gestione del magazzino libri (aggiornamento della disponibilità, inserimento ed eliminazione), monitoraggio dei prestiti attivi e degli utenti registrati.
*   **Sicurezza e Sessione**: Pulsante di Logout sicuro con ritorno alla schermata iniziale e distruzione della sessione precedente.

---

## 💻 Requisiti di Sistema

*   **Java**: JDK 8 o superiore
*   **Database**: MySQL 8.0 o superiore
*   **IDE consigliati**: Eclipse / IntelliJ IDEA / NetBeans

---

## 🚀 Come Avviare il Progetto

Segui questi passaggi per configurare l'ambiente ed eseguire l'applicazione sul tuo computer locale.

### 1. Configurazione del Database (MySQL)
1. Aprire **MySQL Workbench** (o altro).
2. Aprire ed eseguire interamente lo script contenuto nel file `schema.sql` presente nella root di questo progetto.
3. Lo script provvederà automaticamente a:
   * Creare il database `biblioteca` (se non esiste).
   * Generare le tabelle (`utente`, `autore`, `libro`, `prestito`) con i relativi vincoli di integrità referenziale (Foreign Keys).
   * Popolare il database con dati di test puliti (inclusi utenti di prova, trame e biografie).

### 2. Configurazione del Progetto Java
1. Importare la cartella del progetto nell'IDE preferito.
2. Assicurarsi che il driver JDBC di MySQL (`mysql-connector-j`) sia incluso nel Build Path del progetto.
3. Aprire il file `DatabaseManager.java` (o la classe in cui gestisci la connessione) e verificare che le credenziali di accesso corrispondano a quelle del tuo MySQL locale:
   * **URL**: `jdbc:mysql://localhost:3306/biblioteca_db`
   * **Username**: `root` (o il suo username)
   * **Password**: `la_sua_password`

