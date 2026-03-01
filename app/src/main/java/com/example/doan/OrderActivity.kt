package com.example.doan

import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class OrderActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_order)

        // 1. Tìm các thành phần giao diện
        val tvOrderTitle: TextView = findViewById(R.id.tvOrderTitle)
        val tvOrderDetails: TextView = findViewById(R.id.tvOrderDetails)

        val btnOrderNew: Button = findViewById(R.id.btnOrderNew)
        val btnOrderMore: Button = findViewById(R.id.btnOrderMore)
        val btnCheckout: Button = findViewById(R.id.btnCheckout)

        // 2. Nhận dữ liệu từ Intent gửi tới
        val tableName = intent.getStringExtra("TABLE_NAME")
        val isOccupied = intent.getBooleanExtra("IS_OCCUPIED", false)

        // Hiển thị tên bàn
        tvOrderTitle.text = tableName ?: "Bàn không xác định"

        // 3. LOGIC ẨN/HIỆN DỰA TRÊN TRẠNG THÁI BÀN
        if (isOccupied) {
            // --- NẾU BÀN ĐANG CÓ KHÁCH ---
            tvOrderDetails.text = "Danh sách món đã gọi:\n- 1 Cơm sườn (40k)\n- 2 Trà đá (10k)\n\nTổng: 50.000đ"

            // Hiện 2 nút "Order Thêm" và "Tính tiền"
            btnOrderMore.visibility = View.VISIBLE
            btnCheckout.visibility = View.VISIBLE
            // Đảm bảo nút "Chọn món" bị ẩn
            btnOrderNew.visibility = View.GONE

        } else {
            // --- NẾU BÀN TRỐNG ---
            tvOrderDetails.text = "Bàn trống. Chưa có đơn hàng nào."

            // Chỉ hiện duy nhất nút "Chọn món"
            btnOrderNew.visibility = View.VISIBLE
            // Ẩn 2 nút kia
            btnOrderMore.visibility = View.GONE
            btnCheckout.visibility = View.GONE
        }

        // 4. XỬ LÝ SỰ KIỆN KHI BẤM NÚT

        btnOrderNew.setOnClickListener {
            // Mở màn hình Menu
            val intent = android.content.Intent(this, MenuActivity::class.java)
            startActivity(intent)
        }

        btnOrderMore.setOnClickListener {
            // Cũng mở màn hình Menu
            val intent = android.content.Intent(this, MenuActivity::class.java)
            startActivity(intent)
        }

        btnCheckout.setOnClickListener {
            Toast.makeText(this, "Đã tính tiền xong cho $tableName!", Toast.LENGTH_LONG).show()
            finish()
        }
    }
}