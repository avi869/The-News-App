package com.example.retrofitmvvm

import android.app.Application
import com.example.retrofitmvvm.RoomDb.QuoteDatabase

class QuoteApplication : Application() {
    val database by lazy { QuoteDatabase.getDatabase(this) }
    val repository by lazy { QuoteRepository(database.quoteDao()) }
}