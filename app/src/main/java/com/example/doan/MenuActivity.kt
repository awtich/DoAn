package com.example.doan

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class MenuActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_menu)

        val recyclerView: RecyclerView = findViewById(R.id.recyclerViewFoods)

        // Khác với bàn dùng Grid (lưới), Món ăn dùng Linear (danh sách cuộn dọc)
        recyclerView.layoutManager = LinearLayoutManager(this)

        // Tạo danh sách món ăn giả lập
        val myMenu = listOf(
            Food(1, "Cơm Sườn", 45000),
            Food(2, "Cơm Gà Xối Mỡ", 50000),
            Food(3, "Phở Bò", 40000),
            Food(4, "Bún Chả", 45000),
            Food(5, "Trà Đá", 5000),
            Food(6, "Nước Ngọt", 15000),
            Food(7, "Bia Tiger", 20000)
        )

        val adapter = FoodAdapter(myMenu)
        recyclerView.adapter = adapter
    }
}