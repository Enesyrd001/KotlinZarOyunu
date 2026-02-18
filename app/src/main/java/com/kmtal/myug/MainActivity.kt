package com.kmtal.myug

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.kmtal.myug.databinding.ActivityMainBinding
import com.kmtal.myug.databinding.ActivityRandomgameBinding

class MainActivity : AppCompatActivity() {
    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)


        binding = ActivityMainBinding.inflate(layoutInflater);
        val view = binding.root


        enableEdgeToEdge()


        setContentView(view)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }


    }




    fun toplama(view: View){
        val say1 = binding.number1Text.text.toString().toInt()
        val say2 = binding.number2Text.text.toString().toInt()
        binding.resultText.text="Sonuc: ${say1+say2}";

    }

    fun carpma(view: View){
        val say1 = binding.number1Text.text.toString().toInt();
        val say2 = binding.number2Text.text.toString().toInt();
        binding.resultText.text="Sonuc: ${say1*say2}";


    }

    fun bolme(view: View){
        val say1 = binding.number1Text.text.toString().toInt();
        val say2 = binding.number2Text.text.toString().toInt();
        binding.resultText.text="Sonuc: ${say1/say2}";


    }

     fun cikarma(view: View){
         val say1 = binding.number1Text.text.toString().toInt();
         val say2 = binding.number2Text.text.toString().toInt();
         binding.resultText.text="Sonuc: ${say1-say2}";


     }


    fun clear(view: View){
        binding.number1Text.text.clear()
        binding.number2Text.text.clear()


    }

    fun nextpage(view: View){
        val intent = Intent(this, Randomgame::class.java)
        startActivity(intent)
    }












}