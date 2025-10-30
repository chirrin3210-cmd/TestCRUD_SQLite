package com.example.testcrud.presentation.ui

import android.os.Bundle
import android.view.Menu
import android.view.MenuItem
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.testcrud.data.model.ProductModel
import com.example.testcrud.data.repository.ProductRepository
import com.example.testcrud.databinding.ActivityOperacionProductoBinding

class OperacionProductoActivity : AppCompatActivity() {

    private lateinit var binding: ActivityOperacionProductoBinding
    private lateinit var repository: ProductRepository
    private var currentId: Int = 0
    private var isEditMode: Boolean = false

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityOperacionProductoBinding.inflate(layoutInflater)
        setContentView(binding.root)
        setSupportActionBar(binding.toolbar)
        supportActionBar?.setDisplayShowTitleEnabled(true)

        repository = ProductRepository(this)

        isEditMode = intent.getBooleanExtra("isEdit", false)
        if (isEditMode) {
            currentId = intent.getIntExtra("id", 0)
            if (currentId != 0) cargarProducto(currentId)
            binding.toolbar.title = "Editar artículo"
        } else {
            binding.toolbar.title = "Registrar artículo"
        }

        binding.btnGuardar.setOnClickListener {
            if (camposValidos()) {
                val product = ProductModel(
                    id = if (isEditMode) currentId else 0,
                    descripcion = binding.etDescripcion.text.toString(),
                    codigobarra = binding.etCodigoBarra.text.toString(),
                    precio = binding.etPrecio.text.toString().toDouble(),
                    categoria = binding.etCategoria.text.toString(),
                    marca = binding.etMarca.text.toString(),
                    talla = binding.etTalla.text.toString()
                )

                val saved = repository.grabar(product)
                if (saved) {
                    Toast.makeText(this, "Guardado correctamente", Toast.LENGTH_SHORT).show()
                    setResult(RESULT_OK)
                    finish()
                } else {
                    Toast.makeText(this, "Error al guardar", Toast.LENGTH_SHORT).show()
                }
            } else {
                Toast.makeText(this, "Por favor completa todos los campos", Toast.LENGTH_SHORT).show()
            }
        }

        binding.btnCancelar.setOnClickListener {
            finish()
        }
    }

    private fun cargarProducto(id: Int) {
        val p = repository.obtenerPorId(id)
        if (p != null) {
            binding.etDescripcion.setText(p.descripcion)
            binding.etCodigoBarra.setText(p.codigobarra)
            binding.etPrecio.setText(p.precio.toString())
            binding.etCategoria.setText(p.categoria)
            binding.etMarca.setText(p.marca)
            binding.etTalla.setText(p.talla)
        }
    }

    private fun camposValidos(): Boolean {
        return binding.etDescripcion.text!!.isNotEmpty() &&
                binding.etCodigoBarra.text!!.isNotEmpty() &&
                binding.etPrecio.text!!.isNotEmpty() &&
                binding.etCategoria.text!!.isNotEmpty() &&
                binding.etMarca.text!!.isNotEmpty() &&
                binding.etTalla.text!!.isNotEmpty()
    }

    override fun onCreateOptionsMenu(menu: Menu?): Boolean {
        menuInflater.inflate(com.example.testcrud.R.menu.menu_operacion_producto, menu)
        return true
    }

    override fun onOptionsItemSelected(item: MenuItem): Boolean {
        return when (item.itemId) {
            com.example.testcrud.R.id.action_home -> {
                finish()
                true
            }
            else -> super.onOptionsItemSelected(item)
        }
    }
}
