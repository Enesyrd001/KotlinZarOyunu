package com.kmtal.myug

import android.os.Bundle
import android.view.View
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.graphics.drawable.toDrawable
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.kmtal.myug.databinding.ActivityRandomgameBinding
import kotlin.random.Random




class Randomgame : AppCompatActivity() {
    lateinit var Randombinding: ActivityRandomgameBinding
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        Randombinding = ActivityRandomgameBinding.inflate(layoutInflater)
        val view = Randombinding.root

        enableEdgeToEdge()


        setContentView(view)







    }


    fun RandomNum(view: View) {
        val RndNum = Random.nextInt(1, 7)
        Randombinding.textView2.text = RndNum.toString()
        if (RndNum == 6) {
            Randombinding.ivDice.setImageResource(R.drawable.d6)
        }
        if (RndNum == 5) {
            Randombinding.ivDice.setImageResource(R.drawable.d5)
        }
        if (RndNum == 4) {
            Randombinding.ivDice.setImageResource(R.drawable.d4)
        }
        if (RndNum == 3) {
            Randombinding.ivDice.setImageResource(R.drawable.d3)
        }
        if (RndNum == 2) {
            Randombinding.ivDice.setImageResource(R.drawable.d2)
        }
        if (RndNum == 1) {
            Randombinding.ivDice.setImageResource(R.drawable.d1)
        }
    }

}


