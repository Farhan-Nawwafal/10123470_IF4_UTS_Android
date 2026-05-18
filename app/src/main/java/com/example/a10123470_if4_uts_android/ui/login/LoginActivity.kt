package com.example.a10123470_if4_uts_android.ui.login

import android.content.Context
import android.content.Intent
import android.content.SharedPreferences
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.a10123470_if4_uts_android.R
import com.example.a10123470_if4_uts_android.ui.dashboard.DashboardActivity

class LoginActivity : AppCompatActivity(), LoginView {
    private lateinit var usernameInput: EditText
    private lateinit var passwordInput: EditText
    private lateinit var loginButton: Button
    private lateinit var cancelButton: Button

    private lateinit var loginPresenter: LoginPresenter
    private lateinit var sharedPreferences: SharedPreferences
    private lateinit var preferenceName: String

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_login)

        preferenceName = "loginPreference"
        usernameInput = findViewById<EditText>(R.id.username)
        passwordInput = findViewById<EditText>(R.id.password)
        loginButton = findViewById<Button>(R.id.loginBtn)
        cancelButton = findViewById<Button>(R.id.cancelBtn)
        sharedPreferences = getSharedPreferences(preferenceName, MODE_PRIVATE)
        loginPresenter = LoginPresenterImp(this, sharedPreferences)

        cancelButton.setOnClickListener {
            usernameInput.text.clear()
            passwordInput.text.clear()
        }

        loginButton.setOnClickListener {
            loginPresenter.login(usernameInput.text.toString(), passwordInput.text.toString())
        }
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }

    override fun successLogin() {
        Toast.makeText(this, "Berhasil Login!", Toast.LENGTH_SHORT).show()
    }

    override fun failedLogin() {
        Toast.makeText(this, "Username atau Password salah!", Toast.LENGTH_SHORT).show()
    }

    override fun emptyInputLogin() {
        Toast.makeText(this, "Username atau Password tidak boleh kosong!", Toast.LENGTH_SHORT).show()
    }

    override fun moveDashboardPage() {
        val dashboardIntent = Intent(this, DashboardActivity::class.java)
        startActivity(dashboardIntent)
    }
}