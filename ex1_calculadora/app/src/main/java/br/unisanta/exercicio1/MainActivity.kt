package br.unisanta.exercicio1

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

        val edtNum1 = findViewById<EditText>(R.id.edtNum1)
        val edtNum2 = findViewById<EditText>(R.id.edtNum2)
        val txvResult = findViewById<TextView>(R.id.txvResult)

        val btnAdd = findViewById<Button>(R.id.btnAdd)
        val btnSub = findViewById<Button>(R.id.btnSub)
        val btnMult = findViewById<Button>(R.id.btnMult)
        val btnDiv = findViewById<Button>(R.id.btnDiv)

        btnAdd.setOnClickListener {
            val num1 = edtNum1.text.toString().toBigDecimalOrNull() ?: BigDecimal.ZERO
            val num2 = edtNum2.text.toString().toBigDecimalOrNull() ?: BigDecimal.ZERO
            val result = num1 + num2

            txvResult.text = "$num1 + $num2 = $result"
        }

        btnSub.setOnClickListener {
            val num1 = edtNum1.text.toString().toBigDecimalOrNull() ?: BigDecimal.ZERO
            val num2 = edtNum2.text.toString().toBigDecimalOrNull() ?: BigDecimal.ZERO
            val result = num1 - num2

            txvResult.text = "$num1 - $num2 = $result"
        }

        btnMult.setOnClickListener {
            val num1 = edtNum1.text.toString().toBigDecimalOrNull() ?: BigDecimal.ZERO
            val num2 = edtNum2.text.toString().toBigDecimalOrNull() ?: BigDecimal.ZERO
            val result = num1 * num2

            txvResult.text = "$num1 * $num2 = $result"
        }

        btnDiv.setOnClickListener {
            val num1 = edtNum1.text.toString().toBigDecimalOrNull() ?: BigDecimal.ZERO
            val num2 = edtNum2.text.toString().toBigDecimalOrNull() ?: BigDecimal.ZERO

            if (num2 == BigDecimal.ZERO) {
                txvResult.text = "Erro. Não é possivel dividir por 0"
            } else {
                val result = num1 / num2
                txvResult.text = "$num1 / $num2 = $result"
            }
        }
    }
}