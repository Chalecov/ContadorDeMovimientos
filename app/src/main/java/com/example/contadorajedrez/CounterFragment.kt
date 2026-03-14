package com.example.contadorajedrez

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.fragment.app.Fragment

class CounterFragment : Fragment() {

    private lateinit var textViewCounterFragment: TextView

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        val view = inflater.inflate(R.layout.fragment_counter, container, false)
        textViewCounterFragment = view.findViewById(R.id.textViewCounterFragment)
        return view
    }

    fun actualizarContador(contador: Int) {
        if (::textViewCounterFragment.isInitialized) {
            textViewCounterFragment.text = "Movimientos: $contador"
        }
    }
}