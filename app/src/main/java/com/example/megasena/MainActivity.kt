package com.example.megasena
import android.annotation.SuppressLint
import android.content.Context
import android.content.SharedPreferences
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    private lateinit var prefs: SharedPreferences

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContentView(R.layout.activity_main)

        val button = findViewById<Button>(R.id.button)
        val txt_result = findViewById<TextView>(R.id.txt_result)
        val editText = findViewById<EditText>(R.id.editTextText2)

        prefs = getSharedPreferences("db",Context.MODE_PRIVATE)
        val result = prefs.getString("result", null)
        if(result != null){
            findViewById<TextView>(R.id.txt_result).text = "Última aposta: \n $result"
        }

          button.setOnClickListener {
               //testando o Botão
               //Log.i("teste", "Clicou")
              val text = editText.text.toString()
              numberGenerator(text, txt_result)
           }
    }
    @SuppressLint("SetTextI18n")
    private fun numberGenerator(text: String, txt_result: TextView){
       // Validando o EditText
        if(text.isNotEmpty()){
            val qtd = text.toInt()
            if(qtd >= 6 && qtd <= 15){

                val numbers = mutableSetOf<Int>()
                val random = java.util.Random()
                while(true){
                    val number = random.nextInt(60) + 1
                    numbers.add(number)
                    if(numbers.size == qtd){
                        break
                    }
                }
                for(number in numbers){
                  //  txt_result.text = txt_result.text.toString() + " - " + number
                    txt_result.text = numbers.joinToString(" - ")

                    val editor = prefs.edit()
                    editor.putString("result", txt_result.text.toString())
                    editor.apply()
                }

            }else{
                Toast.makeText(this,"Informe um número entre 6 e 15", Toast.LENGTH_LONG).show()
            }

    }else{
        // Escolher qual o melhor para o seu projeto
       // txt_result.text = "Informe um número entre 6 e 15"
        Toast.makeText(this,"Informe um número entre 6 e 15", Toast.LENGTH_LONG).show()
    }
  }
}
