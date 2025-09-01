package com.example.retrofitmvvm

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.Observer
import com.example.quoteapp.databinding.ActivityMainBinding
import com.example.retrofitmvvm.RoomDb.Quote
import androidx.activity.viewModels


class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding

    private val quoteViewModel: QuoteViewModel by viewModels {
        QuoteViewModelFactory((application as QuoteApplication).repository)
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Add Quote Button
        binding.btnAdd.setOnClickListener {
            val text = binding.etQuote.text.toString()
            val author = binding.etAuthor.text.toString()
            if (text.isNotEmpty() && author.isNotEmpty()) {
                val quote = Quote(text = text, author = author)
                quoteViewModel.insert(quote)
            }
        }

        // Observe LiveData
        quoteViewModel.allQuotes.observe(this, Observer { quotes ->
            binding.tvQuotes.text = quotes.joinToString("\n") { "\"${it.text}\" - ${it.author}" }
        })
    }

}