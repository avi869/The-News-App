package com.example.retrofitmvvm

import com.example.retrofitmvvm.RoomDb.Quote
import com.example.retrofitmvvm.RoomDb.QuoteDao

class QuoteRepository(private val quoteDao: QuoteDao) {

    val allQuotes = quoteDao.getAllQuotes()

    suspend fun insert(quote: Quote) {
        quoteDao.insertQuote(quote)
    }
}