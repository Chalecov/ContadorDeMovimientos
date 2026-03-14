package com.example.contadorajedrez

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    private var contador = 0
    private lateinit var textViewCounter: TextView
    private lateinit var counterFragment: CounterFragment

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        textViewCounter = findViewById(R.id.textViewCounter)
        val buttonIncrement = findViewById<Button>(R.id.buttonIncrement)
        val buttonDecrement = findViewById<Button>(R.id.buttonDecrement)

        if (savedInstanceState != null) {
            contador = savedInstanceState.getInt("CONTADOR_AJEDREZ", 0)
        }
        textViewCounter.text = contador.toString()

        if (savedInstanceState == null) {
            counterFragment = CounterFragment()
            supportFragmentManager.beginTransaction()
                .replace(R.id.fragmentContainer, counterFragment, "FRAG_AJEDREZ")
                .commit()
        } else {
            counterFragment = supportFragmentManager.findFragmentByTag("FRAG_AJEDREZ") as CounterFragment
        }

        buttonIncrement.setOnClickListener {
            contador++
            actualizarVistas()
        }

        buttonDecrement.setOnClickListener {
            if (contador > 0) {
                contador--
                actualizarVistas()
            }
        }
    }

    override fun onStart() {
        super.onStart()
        actualizarVistas()
    }

    private fun actualizarVistas() {
        textViewCounter.text = contador.toString()
        counterFragment.actualizarContador(contador)
    }

    override fun onSaveInstanceState(outState: Bundle) {
        super.onSaveInstanceState(outState)
        outState.putInt("CONTADOR_AJEDREZ", contador)
    }
}