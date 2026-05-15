# BreakBlocks

BreakBlocks è un videogioco desktop sviluppato in Java utilizzando JavaFX e Maven.

Il progetto è stato realizzato come progetto universitario con l’obiettivo di sviluppare un’applicazione strutturata, modulare e facilmente estendibile.

## Sviluppatori

Progetto sviluppato in collaborazione da:
- Tamara Tersigni
- Fabio Sarti

## Tecnologie utilizzate

* Java
* JavaFX
* Maven
* JSON
* File di configurazione `.ini`

## Funzionalità principali

* Interfaccia grafica realizzata con JavaFX
* Gestione della logica di gioco
* Sistema di salvataggio/caricamento
* Gestione delle impostazioni
* Architettura modulare del codice
---

## Struttura del progetto

```

BreakBlocks/
│
├── src/                # Codice sorgente
├── settings/           # Configurazioni del gioco
├── .mvn/               # Maven wrapper
├── pom.xml             # Configurazione Maven
├── mvnw
├── mvnw.cmd
└── README.md
```

## Avvio del progetto

### Requisiti

* Java 17+
* Maven

### Avvio

#### Windows

```bash
mvnw.cmd javafx:run
```

#### Linux / macOS

```bash
./mvnw javafx:run
```


## Note

Nel repository non sono inclusi alcuni file generati automaticamente, come:

* `target/`
* `.idea/`
* `save.json`
* `dependency-reduced-pom.xml`

per mantenere il progetto pulito e facilmente compilabile.

---

## Licenza

Distribuito sotto licenza MIT.

## Contatti

Per informazioni, chiarimenti o approfondimenti sul progetto:
**Tamara Tersigni – tamara.tersigni2001@gmail.com**
