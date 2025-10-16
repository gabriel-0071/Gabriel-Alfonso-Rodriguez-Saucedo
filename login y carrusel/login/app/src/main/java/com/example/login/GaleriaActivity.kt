package com.example.login

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.viewpager2.widget.ViewPager2

class GaleriaActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_galeria)

        val viewPager = findViewById<ViewPager2>(R.id.viewPager)
        val imagenes = listOf(
            R.drawable.imagen1,
            R.drawable.imagen2,
            R.drawable.imagen3
        )

        val adapter = ImageAdapter(imagenes)
        viewPager.adapter = adapter
    }
}
