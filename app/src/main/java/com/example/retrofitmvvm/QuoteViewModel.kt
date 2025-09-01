package com.example.retrofitmvvm

import androidx.lifecycle.LiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.example.retrofitmvvm.RoomDb.Quote
import androidx.lifecycle.asLiveData
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.launch


class QuoteViewModel(private val repository: QuoteRepository) : ViewModel(){

    // fetch the quote
    val allQuotes: LiveData<List<Quote>> = repository.allQuotes.asLiveData()

    fun insert(quote: Quote) = viewModelScope.launch {
        repository.insert(quote)
    }
}

// viewModel Factory class is created to manually inject the repository inside Default viewModel empty Constructor.

class QuoteViewModelFactory(private val repository: QuoteRepository) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(QuoteViewModel::class.java)) {
            @Suppress("UNCHECKED_CAST")
            return QuoteViewModel(repository) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}