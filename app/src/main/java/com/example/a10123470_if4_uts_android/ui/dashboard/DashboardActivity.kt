package com.example.a10123470_if4_uts_android.ui.dashboard

import android.content.Context
import android.content.Intent
import android.content.SharedPreferences
import android.os.Bundle
import android.widget.Adapter
import android.widget.ArrayAdapter
import android.widget.Button
import android.widget.EditText
import android.widget.GridView
import android.widget.ListView
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.a10123470_if4_uts_android.R
import com.example.a10123470_if4_uts_android.ui.login.LoginActivity

class DashboardActivity : AppCompatActivity(), DashboardView {
    private lateinit var sharedPreferences: SharedPreferences
    private lateinit var welcomeTextView: TextView
    private lateinit var listView: ListView
    private lateinit var dashboardPresenter: DashboardPresenter
    private lateinit var adapter: ArrayAdapter<String>
    private lateinit var tambahDataBtn: Button
    private lateinit var logoutBtn: Button
    private lateinit var nimInput: EditText
    private lateinit var namaLengkapInput: EditText
    private lateinit var prodiInput: EditText
    private lateinit var kelasInput: EditText
    private lateinit var alamatInput: EditText
    private lateinit var emailInput: EditText
    private lateinit var preferenceName: String
    private lateinit var usernameDB: String
    private lateinit var nameKey: String

    val dataList = ArrayList<String>()
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_dashboard)
        preferenceName = "loginPreference"
        nameKey = "name"

        welcomeTextView = findViewById<TextView>(R.id.welcome)
        listView = findViewById<ListView>(R.id.listView)
        nimInput = findViewById<EditText>(R.id.inputNIM)
        namaLengkapInput = findViewById<EditText>(R.id.inputNamaLengkap)
        prodiInput = findViewById<EditText>(R.id.inputProdi)
        kelasInput = findViewById<EditText>(R.id.inputKelas)
        alamatInput = findViewById<EditText>(R.id.inputAlamat)
        emailInput = findViewById<EditText>(R.id.inputEmail)
        tambahDataBtn = findViewById<Button>(R.id.tambahDataBtn)
        logoutBtn = findViewById<Button>(R.id.logoutBtn)

        sharedPreferences = getSharedPreferences(preferenceName, MODE_PRIVATE)
        usernameDB = sharedPreferences.getString(nameKey, "default_name").toString()
        welcomeTextView.text = getString(R.string.welcome_message, usernameDB)

        dashboardPresenter = DashboardPresenterImp(this)

        adapter = ArrayAdapter(this, android.R.layout.simple_list_item_1, dataList)
        listView.adapter = adapter

        tambahDataBtn.setOnClickListener {
            dashboardPresenter.addData(
                nimInput.text.toString(),
                namaLengkapInput.text.toString(),
                prodiInput.text.toString(),
                kelasInput.text.toString(),
                alamatInput.text.toString(),
                emailInput.text.toString(),
            )
        }

        logoutBtn.setOnClickListener {
            dashboardPresenter.logout()
        }

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }

    override fun successAddData(formattedData: String) {
        dataList.add(formattedData)
        adapter.notifyDataSetChanged()
        Toast.makeText(this, "Berhasil input data!", Toast.LENGTH_SHORT).show()
        clearForm()
    }

    override fun failedAddData() {
        Toast.makeText(this, "Input field harus diisi semua!", Toast.LENGTH_SHORT).show()
    }

    override fun clearForm() {
        nimInput.text.clear()
        namaLengkapInput.text.clear()
        prodiInput.text.clear()
        kelasInput.text.clear()
        alamatInput.text.clear()
        emailInput.text.clear()
    }

    override fun moveLoginPage() {
        val logoutIntent = Intent(this, LoginActivity::class.java)
        startActivity(logoutIntent)
    }
}