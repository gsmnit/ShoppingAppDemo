package com.example.shoppingappdemo.productlist

import android.os.Bundle
import android.util.Log
import androidx.fragment.app.Fragment
import android.view.View
import com.example.shoppingappdemo.R


import android.widget.ProgressBar
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import kotlinx.coroutines.launch

// Passing the layout ID directly to the constructor saves us from having to override onCreateView!
class ProductListFragment : Fragment(R.layout.fragment_product_list) {

    // Initialize the ViewModel scoped to this Fragment using lazy to avoid "detached fragment" error
    private val viewModel: ProductListViewModel by lazy {
        ViewModelProvider(this, ProductViewModelFactory())
            .get(ProductListViewModel::class.java)
    }

    private lateinit var adapter: ProductAdapter
    private lateinit var progressBar: ProgressBar
    private lateinit var recyclerView: RecyclerView

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        // 1. Initialize Views
        progressBar = view.findViewById(R.id.progressBar)
        recyclerView = view.findViewById(R.id.recyclerView)

        // 2. Setup RecyclerView
        adapter = ProductAdapter()
        recyclerView.layoutManager = LinearLayoutManager(requireContext())
        recyclerView.adapter = adapter

        // 3. Observe the Data
        observeViewModel()
    }

    private fun observeViewModel() {
        // IMPORTANT INTERVIEW TIP: Always use viewLifecycleOwner in Fragments, NOT 'this'
        viewLifecycleOwner.lifecycleScope.launch {

            // repeatOnLifecycle ensures we only collect data when the UI is visible
            viewLifecycleOwner.repeatOnLifecycle(Lifecycle.State.STARTED) {

                viewModel.uiState.collect { uiState ->
                    if (uiState.isLoading) {
                        // Show loading spinner if the list is empty (fetching data)
                        progressBar.visibility = View.VISIBLE
                        recyclerView.visibility = View.GONE
                    } else {
                        // Hide loading spinner and show the list once data arrives
                        progressBar.visibility = View.GONE
                        recyclerView.visibility = View.VISIBLE

                        // Submit data to the DiffUtil adapter
                        adapter.submitList(uiState.products)
                    }
                }
            }
        }
    }

    companion object {
        const val TAG = "ProductListFragment"
    }
}