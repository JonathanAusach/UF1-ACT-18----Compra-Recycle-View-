package com.example.jonathanforshoppingact18

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView


class MyProductAdapter(private val productList: List<Product>, private val onAddClick: (Product) -> Unit, private val onRemoveClick: (Product) -> Unit):
    RecyclerView.Adapter<MyProductAdapter.ProductViewHolder>() {

        class ProductViewHolder(itemView: View): RecyclerView.ViewHolder(itemView){
            val productName: TextView = itemView.findViewById(R.id.productName)
            val productPrice: TextView = itemView.findViewById(R.id.productPrice)
            val productImage: ImageView = itemView.findViewById(R.id.productImage)
            val btnAdd: Button = itemView.findViewById(R.id.AddButton)
            val btnRemove: Button = itemView.findViewById(R.id.RemoveButton)
        }

        override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ProductViewHolder {
            val view = LayoutInflater.from(parent.context)
                .inflate(R.layout.item_layout, parent, false)
            return ProductViewHolder(view)
        }

    override fun onBindViewHolder(holder: ProductViewHolder, position: Int) {
        val product = productList[position]
        holder.productName.text = product.name
        holder.productPrice.text = "${product.price}"
        holder.productImage.setImageResource(product.imageResID)

        holder.btnAdd.setOnClickListener{
            onAddClick(product)
        }
        holder.btnRemove.setOnClickListener {
            onRemoveClick(product)
        }
    }

    override fun getItemCount(): Int {
        return productList.size
    }
}
