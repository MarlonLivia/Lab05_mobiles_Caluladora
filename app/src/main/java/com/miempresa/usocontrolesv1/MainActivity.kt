package com.miempresa.usocontrolesv1


import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val etMontoCuenta = findViewById<EditText>(R.id.etMontoCuenta)
        val spPropina = findViewById<Spinner>(R.id.spPropina)
        val etPersonas = findViewById<EditText>(R.id.etPersonas)
        val btnCalcular = findViewById<Button>(R.id.btnCalcular)
        val tvPropina = findViewById<TextView>(R.id.tvPropina)
        val tvTotal = findViewById<TextView>(R.id.tvTotal)
        val tvPorPersona = findViewById<TextView>(R.id.tvPorPersona)

        btnCalcular.setOnClickListener {
            val montoCuenta = etMontoCuenta.text.toString().toDoubleOrNull() ?: 0.0
            val porcentajePropina = spPropina.selectedItem.toString().toInt()
            val numPersonas = etPersonas.text.toString().toIntOrNull() ?: 1

            // Cálculos
            val propina = montoCuenta * porcentajePropina / 100
            val total = montoCuenta + propina
            val montoPorPersona = total / numPersonas

            // Mostrar resultados
            tvPropina.text = "Propina: S/. %.2f".format(propina)
            tvTotal.text = "Total a pagar: S/. %.2f".format(total)
            tvPorPersona.text = "Monto por persona: S/. %.2f".format(montoPorPersona)
        }
    }
}
