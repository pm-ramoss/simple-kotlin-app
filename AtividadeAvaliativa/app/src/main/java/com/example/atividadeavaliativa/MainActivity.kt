package com.example.atividadeavaliativa

import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity(), View.OnClickListener {

    lateinit var btnAdd: Button
    lateinit var btnSub: Button
    lateinit var btnDiv: Button
    lateinit var btnMul: Button
    lateinit var btnRest: Button

    lateinit var etA: EditText
    lateinit var etB: EditText
    lateinit var resulTv: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // Inputs
        etA = findViewById(R.id.et_a)
        etB = findViewById(R.id.et_b)
        resulTv = findViewById(R.id.tv_result)

        // Buttons
        btnAdd = findViewById(R.id.btn_add)
        btnSub = findViewById(R.id.btn_sub)
        btnDiv = findViewById(R.id.btn_div)
        btnMul = findViewById(R.id.btn_mul)
        btnRest = findViewById(R.id.btn_rest)

        // Listeners
        btnAdd.setOnClickListener(this)
        btnSub.setOnClickListener(this)
        btnDiv.setOnClickListener(this)
        btnMul.setOnClickListener(this)
        btnRest.setOnClickListener(this)
    }

    override fun onClick(v: View?) {
        val a = etA.text.toString().toDoubleOrNull()
        val b = etB.text.toString().toDoubleOrNull()

        if (a == null || b == null) {
            resulTv.text = "Valores invalidos!"
            return
        }

        when (v?.id) {
            R.id.btn_add -> resulTv.text = "Resultado: ${a + b}"
            R.id.btn_sub -> resulTv.text = "Resultado: ${a - b}"
            R.id.btn_div -> {
                if (b == 0.0) resulTv.text = "Erro: divisão por zero!"
                else resulTv.text = "Resultado: ${a / b}"
            }
            R.id.btn_mul -> resulTv.text = "Resultado: ${a * b}"
            R.id.btn_rest -> {
                if (b == 0.0) resulTv.text = "Erro: divisão por zero!"
                else resulTv.text = "Resultado: ${a % b}"
            }
        }
    }
}
