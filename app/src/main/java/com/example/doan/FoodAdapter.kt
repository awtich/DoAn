package com.example.doan

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.recyclerview.widget.RecyclerView

class FoodAdapter(private val foodList: List<Food>) : RecyclerView.Adapter<FoodAdapter.FoodViewHolder>() {

    class FoodViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val tvFoodName: TextView = itemView.findViewById(R.id.tvFoodName)
        val tvFoodPrice: TextView = itemView.findViewById(R.id.tvFoodPrice)
        val btnAddFood: Button = itemView.findViewById(R.id.btnAddFood)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): FoodViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.item_food, parent, false)
        return FoodViewHolder(view)
    }

    override fun onBindViewHolder(holder: FoodViewHolder, position: Int) {
        val currentFood = foodList[position]

        holder.tvFoodName.text = currentFood.name
        holder.tvFoodPrice.text = "${currentFood.price} đ"

        // Xử lý khi nhân viên bấm nút "+ Thêm"
        holder.btnAddFood.setOnClickListener {
            val context = holder.itemView.context
            // Tạm thời hiển thị thông báo, phần sau chúng ta sẽ viết logic cộng dồn tiền
            Toast.makeText(context, "Đã thêm 1 ${currentFood.name} vào đơn!", Toast.LENGTH_SHORT).show()
        }
    }

    override fun getItemCount(): Int {
        return foodList.size
    }
}