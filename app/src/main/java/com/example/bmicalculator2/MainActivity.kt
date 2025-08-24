package com.example.bmicalculator2

import android.os.Bundle
import android.view.inputmethod.InputBinding
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.core.view.isVisible
import com.example.bmicalculator2.databinding.ActivityMainBinding
import org.w3c.dom.Text
import kotlin.math.pow

class MainActivity : AppCompatActivity() {
    private lateinit var binding: ActivityMainBinding
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)
        binding.calBT.setOnClickListener {
            cal()
        }

    }
    private fun cal(){
        var weightstr=binding.wET.text.toString()
        var hightstr=binding.hET.text.toString()
        if (weightstr.isEmpty() || hightstr.isEmpty()){
            Toast.makeText(this, "please fill both fields", Toast.LENGTH_SHORT).show()
            return
        }
        var weight=weightstr.toDouble()
        var hight=hightstr.toDouble()
        var calculate= (weight/(hight.pow(2)))
        val formatecal=String.format("%.2f",calculate)

        binding.card3CV.isVisible=true
        binding.ResultTV.text=formatecal
        binding.rangeTV.text="Normal = 18.5-24.9"

        when{
            calculate>0.0 && calculate<=18.5 ->{
                binding.statusTV.text="Under weight"
            }
            calculate>18.5 && calculate<=24.9 ->{
                binding.statusTV.text="Normal"
            }
            calculate>25.0 && calculate<=39.9 ->{
                binding.statusTV.text="Over weight"
            }
            calculate>40.0 ->{
                binding.statusTV.text="Obesity"
            }
        }

    }
}