package com.example.jonathanforshoppingact18

import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.ImageButton
import android.widget.TextView
import android.widget.Toast
import androidx.activity.result.contract.ActivityResultContracts
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class MainActivity : AppCompatActivity() {
    val Cesta = mutableListOf<Product>()
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val carrito = registerForActivityResult(ActivityResultContracts.StartActivityForResult()) { resultado ->
            if (resultado.resultCode == RESULT_OK){
                val lista = resultado.data?.getSerializableExtra("ListCarrusel") as? ArrayList<Product>
                if (lista != null){
                    Cesta.clear();
                    Cesta.addAll(lista)
                    if (Cesta.isEmpty()){
                        val pricetotal = findViewById<TextView>(R.id.CountMoney)
                        pricetotal.text = "0"
                    }

                    Total()
                }
            }
        }

        val ListProduct = listOf(
            Product("Laptop HP 15-fd1020ns",999.0,R.drawable.laptop1),
            Product("Laptop BLACKVIEW AceBook 8", 569.0,R.drawable.laptop2),
            Product("Smartphone Xiaomi 17 Ultra",1499.0,R.drawable.smartphone1),
            Product("Smartphone Samsung Galaxy S25 Ultra",1449.0,R.drawable.smartphone2),
            Product("Headphones Sony WH-1000XM5SA",249.0,R.drawable.headphones1),
            Product("Headphones Apple AirPods Pro3",239.0,R.drawable.headphones2),
            Product("Smartwatch Apple Series 11",479.0,R.drawable.smartwatch1),
            Product("SmartWatch Xiaomi Redmi 5",74.90,R.drawable.smartwatch2),
            Product("Mouse Logitech G G203",24.99,R.drawable.mouse1),
            Product("Mouse Razer Basilik V3",59.99,R.drawable.mouse2),
            Product("Keyboard Razer Huntsman mini",129.0,R.drawable.key1),
            Product("Keyboard Trust GXT",49.99,R.drawable.key2),
            Product("Microphone Logitech G Yeti GX",140.0,R.drawable.microphone1),
            Product("Microphone HyperX SoloCast 2",55.99,R.drawable.microphone2),
            Product("Sound System LG STAGE 301", 209.0, R.drawable.sound1),
            Product("NGS SKYCHARMWHITE",59.90,R.drawable.sound2)
        )


        val recycleView = findViewById<RecyclerView>(R.id.recycleView)
        recycleView.layoutManager = LinearLayoutManager(this)
        recycleView.adapter = MyProductAdapter(ListProduct,
            onAddClick = { productoSeleccionado ->

            val productoEx = Cesta.find { it.name == productoSeleccionado.name}

            if (productoEx != null)
                productoEx.quantity++
            else
                Cesta.add(productoSeleccionado.copy(quantity = 1))

            Toast.makeText(this,"${productoSeleccionado.name} añadio a la cesta", Toast.LENGTH_LONG).show()
            Total()
            },
            onRemoveClick = { productoSeleccionado ->
                val productoEx = Cesta.find { it.name == productoSeleccionado.name }
                if (productoEx != null) {
                    if (productoEx.quantity > 1) {
                        productoEx.quantity--
                        Toast.makeText(this, "Quitaste uno", Toast.LENGTH_SHORT).show()
                    } else {
                        Cesta.remove(productoEx)
                        Toast.makeText(this, "Eliminado de la cesta", Toast.LENGTH_SHORT).show()
                    }
                }
                Total()
            })

        val Comprar = findViewById<ImageButton>(R.id.ShoppingButton)
        Comprar.setOnClickListener {
            val openresumen = Intent(this,Resume::class.java)
            openresumen.putExtra("CestaList",ArrayList(Cesta))
            carrito.launch(openresumen)
        }
    }
    fun Total() {
        val total = Cesta.sumOf { it.price * it.quantity }
        val tvTotal = findViewById<TextView>(R.id.CountMoney)

        if (total % 1.0 == 0.0)
            tvTotal.text = total.toInt().toString()
        else
           tvTotal.text = String.format("%.2f",total)
    }
}