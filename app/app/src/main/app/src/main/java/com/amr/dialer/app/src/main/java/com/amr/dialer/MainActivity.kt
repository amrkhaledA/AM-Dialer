
package com.amr.dialer

import android.app.Activity
import android.os.Bundle
import android.graphics.Color
import android.view.Gravity
import android.view.View
import android.widget.*

class MainActivity : Activity() {

    private val black = Color.BLACK
    private val white = Color.WHITE
    private val gray = Color.rgb(45, 45, 45)

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        showTab("الاتصال")
    }

    private fun showTab(tab: String) {
        val root = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setBackgroundColor(black)
            setPadding(20, 35, 20, 15)
        }

        val title = TextView(this).apply {
            text = "AM Dialer"
            textSize = 27f
            setTextColor(white)
            gravity = Gravity.CENTER
            setPadding(10, 20, 10, 30)
        }
        root.addView(title)

        val content = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            gravity = Gravity.CENTER
            layoutParams = LinearLayout.LayoutParams(
                -1, 0, 1f
            )
        }

        when (tab) {
            "الاتصال" -> {
                val number = EditText(this).apply {
                    hint = "أدخل رقم الهاتف"
                    setHintTextColor(Color.GRAY)
                    setTextColor(white)
                    textSize = 25f
                    gravity = Gravity.CENTER
                    inputType = 3
                }
                content.addView(number)

                val keys = arrayOf(
                    "1", "2", "3", "4", "5", "6",
                    "7", "8", "9", "*", "0", "#"
                )

                keys.forEach { key ->
                    val button = Button(this).apply {
                        text = key
                        textSize = 22f
                        setTextColor(white)
                        setBackgroundColor(gray)
                        setOnClickListener {
                            number.append(key)
                        }
                    }
                    content.addView(button)
                }
            }

            "جهات الاتصال" -> {
                addText(content, "جهات الاتصال")
                addText(content, "ستظهر جهات الاتصال هنا")
            }

            "الرسائل" -> {
                addText(content, "الرسائل")
                addText(content, "ستظهر المحادثات هنا")
            }
        }

        root.addView(content)

        val navigation = LinearLayout(this).apply {
            orientation = LinearLayout.HORIZONTAL
            gravity = Gravity.CENTER
        }

        arrayOf("الاتصال", "جهات الاتصال", "الرسائل").forEach { item ->
            val button = Button(this).apply {
                text = item
                setTextColor(white)
                setBackgroundColor(gray)
                setOnClickListener { showTab(item) }
            }
            navigation.addView(
                button,
                LinearLayout.LayoutParams(0, 60, 1f)
            )
        }

        root.addView(navigation)
        setContentView(root)
    }

    private fun addText(parent: LinearLayout, value: String) {
        val text = TextView(this).apply {
            this.text = value
            textSize = 20f
            setTextColor(white)
            gravity = Gravity.CENTER
            setPadding(15, 20, 15, 20)
        }
        parent.addView(text)
    }
}
