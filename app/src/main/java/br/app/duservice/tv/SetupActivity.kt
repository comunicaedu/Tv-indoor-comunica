package br.app.duservice.tv

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

/**
 * Tela inicial pra digitar o slug do cliente (uma vez só).
 * Depois de salvar, o app abre direto a URL sempre que ligar.
 */
class SetupActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_setup)

        val prefs = getSharedPreferences("kiosk", MODE_PRIVATE)
        val input = findViewById<EditText>(R.id.input_slug)
        val save = findViewById<Button>(R.id.btn_save)

        val current = prefs.getString("tv_url", "")
            ?.removePrefix("https://duservice.app.br/tv/") ?: ""
        input.setText(current)

        save.setOnClickListener {
            val slug = input.text.toString().trim().trim('/')
            if (slug.isEmpty()) {
                Toast.makeText(this, "Informe o slug", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }
            val url = "https://duservice.app.br/tv/$slug"
            prefs.edit().putString("tv_url", url).apply()
            startActivity(Intent(this, MainActivity::class.java))
            finish()
        }
    }
}
