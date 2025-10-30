package com.example.testcrud.data.repository

import android.content.ContentValues
import android.content.Context
import com.example.testcrud.data.database.DatabaseHelper
import com.example.testcrud.data.model.ProductModel

class ProductRepository(private val context: Context) {
    private val dbHelper = DatabaseHelper(context)

    fun listar(): List<ProductModel> {
        val lista = mutableListOf<ProductModel>()
        val db = dbHelper.readableDatabase
        val cursor = db.rawQuery("SELECT * FROM productos ORDER BY id DESC", null)

        if (cursor.moveToFirst()) {
            do {
                lista.add(
                    ProductModel(
                        id = cursor.getInt(cursor.getColumnIndexOrThrow("id")),
                        descripcion = cursor.getString(cursor.getColumnIndexOrThrow("descripcion")),
                        codigobarra = cursor.getString(cursor.getColumnIndexOrThrow("codigobarra")),
                        precio = cursor.getDouble(cursor.getColumnIndexOrThrow("precio")),
                        categoria = cursor.getString(cursor.getColumnIndexOrThrow("categoria")),
                        marca = cursor.getString(cursor.getColumnIndexOrThrow("marca")),
                        talla = cursor.getString(cursor.getColumnIndexOrThrow("talla"))
                    )
                )
            } while (cursor.moveToNext())
        }

        cursor.close()
        db.close()
        return lista
    }

    fun grabar(model: ProductModel): Boolean {
        val db = dbHelper.writableDatabase
        val values = ContentValues().apply {
            put("descripcion", model.descripcion)
            put("codigobarra", model.codigobarra)
            put("precio", model.precio)
            put("categoria", model.categoria)
            put("marca", model.marca)
            put("talla", model.talla)
        }

        val result = if (model.id == 0) {
            db.insert("productos", null, values)
        } else {
            db.update("productos", values, "id=?", arrayOf(model.id.toString())).toLong()
        }

        db.close()
        return result != -1L
    }

    fun eliminar(id: Int): Boolean {
        val db = dbHelper.writableDatabase
        val result = db.delete("productos", "id=?", arrayOf(id.toString()))
        db.close()
        return result > 0
    }

    fun obtenerPorId(id: Int): ProductModel? {
        val db = dbHelper.readableDatabase
        val cursor = db.rawQuery("SELECT * FROM productos WHERE id=?", arrayOf(id.toString()))
        var product: ProductModel? = null
        if (cursor.moveToFirst()) {
            product = ProductModel(
                id = cursor.getInt(cursor.getColumnIndexOrThrow("id")),
                descripcion = cursor.getString(cursor.getColumnIndexOrThrow("descripcion")),
                codigobarra = cursor.getString(cursor.getColumnIndexOrThrow("codigobarra")),
                precio = cursor.getDouble(cursor.getColumnIndexOrThrow("precio")),
                categoria = cursor.getString(cursor.getColumnIndexOrThrow("categoria")),
                marca = cursor.getString(cursor.getColumnIndexOrThrow("marca")),
                talla = cursor.getString(cursor.getColumnIndexOrThrow("talla"))
            )
        }
        cursor.close()
        db.close()
        return product
    }
}
