package com.example.a10123470_if4_uts_android.ui.dashboard

interface DashboardPresenter {
    fun addData(nim: String, namaLengkap: String, prodi: String, kelas: String, alamat: String, email: String)
    fun logout()
}