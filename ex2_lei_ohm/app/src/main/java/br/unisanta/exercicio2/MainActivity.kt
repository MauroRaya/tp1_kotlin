package br.unisanta.exercicio2

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import java.math.BigDecimal

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val edtR = findViewById<EditText>(R.id.edtR)
        val edtI = findViewById<EditText>(R.id.edtI)
        val btnCalc = findViewById<Button>(R.id.btnCalc)
        val txvResult = findViewById<TextView>(R.id.txvResult)

        btnCalc.setOnClickListener {
            val r = edtR.text.toString().toBigDecimalOrNull() ?: BigDecimal.ZERO
            val i = edtI.text.toString().toBigDecimalOrNull() ?: BigDecimal.ZERO
            val v = r * i

            txvResult.text = "Tensão elétrica de $v"
        }
    }
}