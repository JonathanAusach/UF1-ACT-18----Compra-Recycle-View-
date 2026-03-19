package com.example.jonathanforshoppingact18

import android.content.Intent
import android.os.Bundle
import android.util.Log
import android.widget.Button
import android.widget.ImageButton
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class Resume : AppCompatActivity() {
    private lateinit var adapter: MyProductAdapter2
    val carrito = mutableListOf<Product>()
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.resumeshop)

        val listaRecibida = intent.getSerializableExtra("CestaList") as? ArrayList<Product>
        if (listaRecibida != null) {
            carrito.clear()
            listaRecibida.forEach { it.isSelected = true }
            carrito.addAll(listaRecibida)
        }
        Total()

        adapter = MyProductAdapter2(carrito,
            onAddClick = { productoSeleccionado ->
                val productoEx = carrito.find { it.name == productoSeleccionado.name}
                if (productoEx != null) {
                    val position = carrito.indexOf(productoEx)
                    productoEx.quantity++
                    adapter.notifyItemChanged(position)
                }
                Total()
            },
            onRemoveClick = { productoSeleccionado ->
                val productoEx = carrito.find { it.name == productoSeleccionado.name }
                if (productoEx != null) {
                    val position = carrito.indexOf(productoEx)
                    if (productoEx.quantity > 1) {
                        productoEx.quantity--
                        adapter.notifyItemChanged(position)
                    } else {
                        carrito.remove(productoEx)
                        adapter.notifyItemRemoved(position)
                        adapter.notifyItemRangeChanged(position, carrito.size)
                    }
                }
                Total()
            },
            onItemChanged = {
                Total()
            })

        val recycleView = findViewById<RecyclerView>(R.id.MyReciclo)
        recycleView.layoutManager = LinearLayoutManager(this)
        recycleView.adapter = adapter

        val returnbutton = findViewById<ImageButton>(R.id.back)
        returnbutton.setOnClickListener {
            val returnShop = Intent(this,MainActivity::class.java)
            returnShop.putExtra("ListCarrusel", ArrayList(carrito))
            setResult(RESULT_OK, returnShop)
            finish()
        }

        val butoncomprar = findViewById<Button>(R.id.ConfirmShop)
        butoncomprar.setOnClickListener {
            val compra = carrito.filter { it.isSelected }
            if (compra.isEmpty()) {
                Log.d("Product1", "No has seleccionado ningún producto")
            } else {
                val nombres = compra.joinToString(separator = "\n") { it.name }
                Log.d("Product2", "Productos seleccionados:\n$nombres")
                carrito.removeAll{ product -> product.isSelected }
                adapter.notifyDataSetChanged()
                Total()
            }
        }
    }
    fun Total() {
        val total = carrito.filter { it.isSelected }.sumOf { it.price * it.quantity }
        val tvTotal = findViewById<TextView>(R.id.TotalPrice)

        if (total % 1.0 == 0.0)
            tvTotal.text = total.toInt().toString()
        else
            tvTotal.text = String.format("%.2f",total)
    }
}