package com.example.notesdemocompose.domain.model

import androidx.room.Entity
import androidx.room.PrimaryKey
import com.example.notesdemocompose.ui.theme.*


@Entity("tbl_note")
data class Note(
    val title: String,
    val content: String,
    val timestamp: Long,
    val color: Int,
    @PrimaryKey(autoGenerate = true) val id: Int = 0
) {
    companion object {
        val noteColors = listOf(RedOrange, LightGreen, Violet, BabyBlue, RedPink)
    }
}

class InvalidNoteException(message: String) : Exception(message)