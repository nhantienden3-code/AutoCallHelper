package com.autocallhelper.app

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.text.InputType
import android.view.Gravity
import android.widget.Button
import android.widget.EditText
import android.widget.LinearLayout
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    private var callCount = 0

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val root = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            gravity = Gravity.CENTER_HORIZONTAL
            setPadding(64, 96, 64, 64)
        }

        val titleView = TextView(this).apply {
            text = "AutoCallHelper"
            textSize = 24f
            setPadding(0, 0, 0, 48)
        }

        val phoneInput = EditText(this).apply {
            hint = "Nhập số điện thoại..."
            inputType = InputType.TYPE_CLASS_PHONE
            layoutParams = LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT,
                LinearLayout.LayoutParams.WRAP_CONTENT
            )
        }

        val counterView = TextView(this).apply {
            text = "Số lần gọi: 0"
            textSize = 18f
            setPadding(0, 36, 0, 36)
        }

        val callButton = Button(this).apply {
            text = "Gọi ngay"
            layoutParams = LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT,
                LinearLayout.LayoutParams.WRAP_CONTENT
            )
            setOnClickListener {
                val number = phoneInput.text.toString().trim()
                if (number.isEmpty()) {
                    Toast.makeText(this@MainActivity, "Vui lòng nhập số điện thoại", Toast.LENGTH_SHORT).show()
                    return@setOnClickListener
                }
                callCount++
                counterView.text = "Số lần gọi: $callCount"

                val dialIntent = Intent(Intent.ACTION_DIAL, Uri.parse("tel:$number"))
                startActivity(dialIntent)
            }
        }

        val resetButton = Button(this).apply {
            text = "Đặt lại bộ đếm"
            layoutParams = LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT,
                LinearLayout.LayoutParams.WRAP_CONTENT
            ).apply {
                topMargin = 24
            }
            setOnClickListener {
                callCount = 0
                counterView.text = "Số lần gọi: 0"
            }
        }

        root.addView(titleView)
        root.addView(phoneInput)
        root.addView(counterView)
        root.addView(callButton)
        root.addView(resetButton)

        setContentView(root)
    }
}
