package com.example.testcrud.presentation.adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.testcrud.data.model.ProductModel
import com.example.testcrud.databinding.ItemsProductoBinding

class ProductAdapter(
    private var lista: MutableList<ProductModel>,
    private val onEdit: (ProductModel) -> Unit,
    private val onDelete: (ProductModel) -> Unit
) : RecyclerView.Adapter<ProductAdapter.ProductViewHolder>() {

    private var originalList: List<ProductModel> = lista.toList()

    inner class ProductViewHolder(val binding: ItemsProductoBinding) : RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ProductViewHolder {
        val binding = ItemsProductoBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return ProductViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ProductViewHolder, position: Int) {
        val product = lista[position]
        with(holder.binding) {
            tvDescripcion.text = product.descripcion
            tvCodigoBarra.text = "Código: ${product.codigobarra}"
            tvPrecio.text = "Precio: ${product.precio}"
            tvCategoria.text = "Categoría: ${product.categoria}"
            tvMarca.text = "Marca: ${product.marca}"
            tvTalla.text = "Talla: ${product.talla}"

            btnEdit.setOnClickListener { onEdit(product) }
            btnDelete.setOnClickListener { onDelete(product) }
        }
    }

    override fun getItemCount(): Int = lista.size

    fun setData(data: List<ProductModel>) {
        this.originalList = data.toList()
        this.lista = data.toMutableList()
        notifyDataSetChanged()
    }

    fun filter(query: String) {
        if (query.isBlank()) {
            lista = originalList.toMutableList()
        } else {
            val q = query.trim().lowercase()
            lista = originalList.filter {
                it.descripcion.lowercase().contains(q) ||
                it.codigobarra.lowercase().contains(q) ||
                it.marca.lowercase().contains(q) ||
                it.categoria.lowercase().contains(q)
            }.toMutableList()
        }
        notifyDataSetChanged()
    }
}
