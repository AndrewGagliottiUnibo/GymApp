/*
 * Enum usati dalle entity di Room.
 *
 * TipoScheda: tipo di scheda (Lower / Upper / Total Body / Libero), usato dai filtri dello Schedario.
 * Modalita:   come si esegue un esercizio, a RIPETIZIONI oppure a TEMPO.
 * Cadenza:    secondi per ogni ripetizione (rapida 2, normale 4, lenta 6);
 *             durata di una serie = ripetizioni * cadenza.secondi.
 *
 * Room salva gli enum nel database come testo (es. "TOTAL_BODY").
 */
package com.example.pumpcraftstudio.data.local.entity

enum class TipoScheda { LOWER_BODY, UPPER_BODY, TOTAL_BODY, LIBERO }

enum class Modalita { RIPETIZIONI, TEMPO }

enum class Cadenza(val secondi: Int) {
    RAPIDA(2),
    NORMALE(4),
    LENTA(6)
}