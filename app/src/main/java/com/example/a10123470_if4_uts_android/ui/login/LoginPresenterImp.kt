package com.example.a10123470_if4_uts_android.ui.login

import android.content.SharedPreferences
import android.text.TextUtils
import androidx.core.content.edit

class LoginPresenterImp(val loginView: LoginView, val sharedPreferences: SharedPreferences): LoginPresenter {
    val isLoggedInKey = "IsLoggedIn"
    val nameKey = "name"
    val passwordKey = "password"
    override fun login(username: String, password: String) {
        // Jika username dan password tidak diisi
        if(TextUtils.isEmpty(username) || TextUtils.isEmpty(password)) {
            loginView.emptyInputLogin()
        }

        // Jika username dan password salah,tampilkan toast error. Jika benar, arahkan ke halaman dashboard
        if( (username.isNotEmpty() ) && (password.isNotEmpty() ) ) {
            if((username == "admin") && (password == "admin123")) {
                sharedPreferences.edit {
                    putBoolean(isLoggedInKey, true)
                    putString(nameKey, username)
                    putString(passwordKey, password)
                }
                loginView.successLogin()
                loginView.moveDashboardPage()
            } else {
                loginView.failedLogin()
            }
        }
    }
}