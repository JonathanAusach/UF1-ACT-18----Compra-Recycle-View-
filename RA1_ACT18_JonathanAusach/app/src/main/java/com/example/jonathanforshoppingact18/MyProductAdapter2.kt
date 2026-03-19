package com.example.jonathanforshoppingact18

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.CheckBox
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView


class MyProductAdapter2(private val productList: List<Product>, private val onAddClick: (Product) -> Unit, private val onRemoveClick: (Product) -> Unit, private val onItemChanged: () -> Unit):
    RecyclerView.Adapter<MyProductAdapter2.ProductViewHolder>() {

        class ProductViewHolder(itemView: View): RecyclerView.ViewHolder(itemView){
            val productName: TextView = itemView.findViewById(R.id.productName)
            val productPrice: TextView = itemView.findViewById(R.id.productPrice)
            val productImage: ImageView = itemView.findViewById(R.id.productImage)
            val btnAdd: Button = itemView.findViewById(R.id.AddButton)
            val btnRemove: Button = itemView.findViewById(R.id.RemoveButton)
            val cantidad: TextView = itemView.findViewById(R.id.cantidadText)
            val check: CheckBox = itemView.findViewById(R.id.checkBoxShop)
        }

        override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ProductViewHolder {
            val view = LayoutInflater.from(parent.context)
                .inflate(R.layout.item_layout2, parent, false)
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

        holder.cantidad.text = "${product.quantity}"

        holder.check.setOnCheckedChangeListener(null)
        holder.check.isSelected = product.isSelected
        holder.check.isChecked = product.isSelected
        holder.check.setOnCheckedChangeListener { _, isChecked ->
            product.isSelected = isChecked
            onItemChanged()
        }
    }

    override fun getItemCount(): Int {
        return productList.size
    }
}
