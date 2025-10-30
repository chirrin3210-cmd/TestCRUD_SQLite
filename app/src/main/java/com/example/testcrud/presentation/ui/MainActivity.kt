package com.example.testcrud.presentation.ui

import android.content.Intent
import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.testcrud.data.model.ProductModel
import com.example.testcrud.data.repository.ProductRepository
import com.example.testcrud.databinding.ActivityMainBinding
import com.example.testcrud.presentation.adapter.ProductAdapter
import com.google.android.material.snackbar.Snackbar

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private lateinit var repository: ProductRepository
    private lateinit var adapter: ProductAdapter
    private var productsList = listOf<ProductModel>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setSupportActionBar(binding.toolbarMain)

        repository = ProductRepository(this)
        setupRecycler()
        loadProducts()

        binding.fabAdd.setOnClickListener {
            val intent = Intent(this, OperacionProductoActivity::class.java)
            startActivity(intent)
        }

        binding.etBuscar.addTextChangedListener(object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {
                adapter.filter(s?.toString() ?: "")
            }
            override fun afterTextChanged(s: Editable?) {}
        })
    }

    private fun setupRecycler() {
        binding.recyclerProductos.layoutManager = LinearLayoutManager(this)
        adapter = ProductAdapter(mutableListOf(),
            onEdit = { product ->
                val intent = Intent(this, OperacionProductoActivity::class.java).apply {
                    putExtra("isEdit", true)
                    putExtra("id", product.id)
                }
                startActivity(intent)
            },
            onDelete = { product ->
                confirmDelete(product)
            }
        )
        binding.recyclerProductos.adapter = adapter
    }

    private fun loadProducts() {
        productsList = repository.listar()
        adapter.setData(productsList)
    }

    private fun confirmDelete(product: ProductModel) {
        AlertDialog.Builder(this)
            .setTitle("Eliminar")
            .setMessage("¿Deseas eliminar \"${product.descripcion}\"?")
            .setPositiveButton("Eliminar") { _, _ ->
                val ok = repository.eliminar(product.id)
                if (ok) {
                    Snackbar.make(binding.root, "Eliminado correctamente", Snackbar.LENGTH_SHORT).show()
                    loadProducts()
                } else {
                    Snackbar.make(binding.root, "Error al eliminar", Snackbar.LENGTH_SHORT).show()
                }
            }
            .setNegativeButton("Cancelar", null)
            .show()
    }

    override fun onResume() {
        super.onResume()
        loadProducts()
    }
}
