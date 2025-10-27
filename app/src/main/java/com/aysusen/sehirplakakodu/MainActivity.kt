package com.aysusen.sehirplakakodu

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.aysusen.sehirplakakodu.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {
    lateinit var binding: ActivityMainBinding
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityMainBinding.inflate(layoutInflater)
        val view = binding.root
        setContentView(view)
        binding.button.setOnClickListener {
            val text = binding.editTextNumber.text
            if (text.isNotEmpty()) {
                val plakaKodu = text.toString().toInt()

                val plakaMap = mapOf(
                    1 to "Adana",
                    2 to "Adıyaman",
                    3 to "Afyonkarahisar",
                    16 to "Bursa",
                    18 to "Çankırı",
                    34 to "İstanbul",
                    35 to "İzmir",
                    52 to "Ordu",
                    58 to "Sivas"
                )

                // Şehri bul, yoksa "Bulunmadı!" yaz
                val sehir = plakaMap[plakaKodu] ?: "Bulunmadı!"
                binding.textView.text = sehir
            } else {
                binding.textView.text = "Şehir Plaka Kodunu Giriniz!"
            }
            binding.editTextNumber.text.clear()
        }

    }
}