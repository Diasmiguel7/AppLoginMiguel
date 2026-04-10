package com.example.applogin

import android.os.Bundle
import android.widget.Button
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.applogin.model.Usuario
import com.example.applogin.network.ApiClient
import com.google.android.material.textfield.TextInputEditText
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response

class CadastroActivity : AppCompatActivity() {

    val apiService = ApiClient.instance

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_cadastro)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val nome = findViewById<TextInputEditText>(R.id.textInputEditText2)
        val cpf = findViewById<TextInputEditText>(R.id.editText3)
        val email = findViewById<TextInputEditText>(R.id.editText)
        val senha = findViewById<TextInputEditText>(R.id.editText2)
        val btnCadastro = findViewById<Button>(R.id.btnCadastrarUsuario)

        btnCadastro.setOnClickListener {
            val usuario = Usuario(
                nome = nome.text.toString(),
                cpf = cpf.text.toString(),
                email = email.text.toString(),
                telefone = "",
                senha = senha.text.toString()
            )
            cadastroUsuario(usuario)
        }
    }

    fun cadastroUsuario(usuario: Usuario) {
        apiService.cadastrarUsuario(usuario).enqueue(object : Callback<String> {
            override fun onResponse(call: Call<String>, response: Response<String>) {
                if (response.isSuccessful) {
                    Toast.makeText(
                        this@CadastroActivity,
                        "Cadastro realizado com sucesso",
                        Toast.LENGTH_LONG
                    ).show()
                } else {
                    Toast.makeText(
                        this@CadastroActivity,
                        "Erro: ${response.code()}",
                        Toast.LENGTH_LONG
                    ).show()
                }
            }

            override fun onFailure(call: Call<String>, t: Throwable) {
                Toast.makeText(this@CadastroActivity, t.message, Toast.LENGTH_LONG).show()
            }
        })
    }
}