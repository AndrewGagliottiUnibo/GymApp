/*
 * Tabella "schede": una riga per ogni scheda di allenamento creata dall'utente.
 * userId è l'uid Firebase del proprietario.
 */

package com.example.pumpcraftstudio.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "schede")
data class SchedaEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val userId: String,
    val nome: String
)