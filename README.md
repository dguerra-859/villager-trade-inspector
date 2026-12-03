# Villager Trade Inspector

Villager Trade Inspector è una mod **client-side** per Fabric che aiuta a valutare gli scambi di libri incantati con i villici. Quando apri la schermata di scambio, mostra una valutazione del prezzo dell’offerta selezionata.

## Funzionalità

- Visualizza accanto allo smeraldo una freccia e un’etichetta: `MIN`, `OK` o `HIGH`.
- Evidenzia con una stella dorata gli incantesimi al livello massimo.
- Aggiunge al tooltip del libro il prezzo in smeraldi e la valutazione.
- Per libri con più incantesimi, considera la valutazione di prezzo peggiore; la stella compare se almeno un incantesimo è al livello massimo.

## Come viene calcolata la valutazione

La mod stima una fascia di prezzo per ogni incantesimo in base al suo livello. Per gli incantesimi del tesoro le soglie vengono raddoppiate, fino a un massimo di 64 smeraldi.

- `MIN`: prezzo pari o inferiore alla soglia minima teorica.
- `OK`: prezzo entro il primo terzo dell’intervallo tra la soglia minima e quella massima.
- `HIGH`: prezzo superiore a tale intervallo.

La valutazione è informativa e non modifica gli scambi o il comportamento dei villici.

## Installazione

Installa **Minecraft 26.3**, **Java 25 o superiore**, **Fabric Loader 0.20.1 o superiore** e **Fabric API**. Copia il file `.jar` della mod nella cartella `mods` del profilo Fabric e avvia il gioco.

Essendo client-side, la mod va installata sul client e non richiede modifiche al server.

## Licenza

Distribuita con licenza CC0-1.0; consulta `LICENSE` per i dettagli.
