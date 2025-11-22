package com.smartprice.comparator.adapter

import android.graphics.Color
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.smartprice.comparator.R
import com.smartprice.comparator.databinding.ItemPriceCardBinding
import com.smartprice.comparator.models.ProductPrice

class PriceAdapter : RecyclerView.Adapter<PriceAdapter.PriceViewHolder>() {
    
    private var priceList = listOf<ProductPrice>()
    
    fun submitList(list: List<ProductPrice>) {
        priceList = list
        notifyDataSetChanged()
    }
    
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): PriceViewHolder {
        val binding = ItemPriceCardBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return PriceViewHolder(binding)
    }
    
    override fun onBindViewHolder(holder: PriceViewHolder, position: Int) {
        holder.bind(priceList[position])
    }
    
    override fun getItemCount(): Int = priceList.size
    
    inner class PriceViewHolder(
        private val binding: ItemPriceCardBinding
    ) : RecyclerView.ViewHolder(binding.root) {
        
        fun bind(productPrice: ProductPrice) {
            binding.apply {
                textProductName.text = productPrice.productName
                textWebsiteName.text = productPrice.websiteName
                textPrice.text = "₹${String.format("%.2f", productPrice.price)}"
                
                Glide.with(itemView.context)
                    .load(productPrice.imageUrl)
                    .placeholder(R.drawable.placeholder_image)
                    .error(R.drawable.placeholder_image)
                    .into(imageProduct)
                
                if (productPrice.isLowestPrice) {
                    cardView.strokeColor = Color.parseColor("#4CAF50")
                    cardView.strokeWidth = 8
                    textPrice.setTextColor(Color.parseColor("#4CAF50"))
                    textLowestPrice.visibility = android.view.View.VISIBLE
                } else {
                    cardView.strokeColor = Color.parseColor("#E0E0E0")
                    cardView.strokeWidth = 2
                    textPrice.setTextColor(Color.parseColor("#212121"))
                    textLowestPrice.visibility = android.view.View.GONE
                }
            }
        }
    }
}
