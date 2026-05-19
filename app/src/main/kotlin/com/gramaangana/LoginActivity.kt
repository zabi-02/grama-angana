package com.gramaangana

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.gramaangana.databinding.ActivityLoginBinding

class LoginActivity : AppCompatActivity() {

    private lateinit var binding: ActivityLoginBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityLoginBinding.inflate(layoutInflater)
        setContentView(binding.root)

        var isAdminRole = false

        binding.btnUserLogin.setOnClickListener {
            isAdminRole = false
            binding.layoutCredentials.visibility = View.VISIBLE
            Toast.makeText(this, "User Login Selected", Toast.LENGTH_SHORT).show()
        }

        binding.btnAdminLogin.setOnClickListener {
            isAdminRole = true
            binding.layoutCredentials.visibility = View.VISIBLE
            Toast.makeText(this, "Admin Login Selected", Toast.LENGTH_SHORT).show()
        }

        binding.btnLogin.setOnClickListener {
            // Simple logic: Allow any username/password
            val username = binding.etUsername.text.toString()
            val password = binding.etPassword.text.toString()

            if (username.isNotEmpty() && password.isNotEmpty()) {
                val intent = Intent(this, MainActivity::class.java)
                intent.putExtra("IS_ADMIN", isAdminRole)
                startActivity(intent)
                finish()
            } else {
                Toast.makeText(this, "Please enter username and password", Toast.LENGTH_SHORT).show()
            }
        }
    }
}
