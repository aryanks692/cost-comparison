package com.smartprice.comparator

import android.os.Bundle
import android.view.View
import android.view.inputmethod.EditorInfo
import android.view.inputmethod.InputMethodManager
import android.widget.Toast
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import com.smartprice.comparator.adapter.PriceAdapter
import com.smartprice.comparator.databinding.ActivityMainBinding
import com.smartprice.comparator.viewmodel.PriceViewModel

class MainActivity : AppCompatActivity() {
    
    private lateinit var binding: ActivityMainBinding
    private val viewModel: PriceViewModel by viewModels()
    private lateinit var priceAdapter: PriceAdapter
    private var currentSearchQuery = ""
    
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)
        
        setupRecyclerView()
        setupSearchBar()
        setupRefreshButton()
        observeViewModel()
    }
    
    private fun setupRecyclerView() {
        priceAdapter = PriceAdapter()
        binding.recyclerViewPrices.apply {
            layoutManager = LinearLayoutManager(this@MainActivity)
            adapter = priceAdapter
        }
    }
    
    private fun setupSearchBar() {
        binding.editTextSearch.setOnEditorActionListener { _, actionId, _ ->
            if (actionId == EditorInfo.IME_ACTION_SEARCH) {
                performSearch()
                true
            } else {
                false
            }
        }
        
        binding.buttonSearch.setOnClickListener {
            performSearch()
        }
    }
    
    private fun setupRefreshButton() {
        binding.buttonRefresh.setOnClickListener {
            if (currentSearchQuery.isNotEmpty()) {
                viewModel.refresh(currentSearchQuery)
            } else {
                Toast.makeText(
                    this,
                    "Please search for a product first",
                    Toast.LENGTH_SHORT
                ).show()
            }
        }
    }
    
    private fun performSearch() {
        val query = binding.editTextSearch.text.toString().trim()
        if (query.isNotEmpty()) {
            currentSearchQuery = query
            viewModel.searchProduct(query)
            hideKeyboard()
        } else {
            Toast.makeText(this, "Please enter a product name", Toast.LENGTH_SHORT).show()
        }
    }
    
    private fun observeViewModel() {
        viewModel.productPrices.observe(this) { prices ->
            if (prices.isNotEmpty()) {
                priceAdapter.submitList(prices)
                binding.textNoResults.visibility = View.GONE
                binding.recyclerViewPrices.visibility = View.VISIBLE
            } else {
                binding.recyclerViewPrices.visibility = View.GONE
            }
        }
        
        viewModel.isLoading.observe(this) { isLoading ->
            binding.progressBar.visibility = if (isLoading) View.VISIBLE else View.GONE
        }
        
        viewModel.errorMessage.observe(this) { message ->
            if (message.isNotEmpty()) {
                Toast.makeText(this, message, Toast.LENGTH_SHORT).show()
                if (viewModel.productPrices.value.isNullOrEmpty()) {
                    binding.textNoResults.visibility = View.VISIBLE
                    binding.recyclerViewPrices.visibility = View.GONE
                }
            }
        }
    }
    
    private fun hideKeyboard() {
        val imm = getSystemService(INPUT_METHOD_SERVICE) as InputMethodManager
        imm.hideSoftInputFromWindow(binding.editTextSearch.windowToken, 0)
    }
}
