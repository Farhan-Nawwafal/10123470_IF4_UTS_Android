package com.example.a10123470_if4_uts_android.ui.dashboard

import android.content.SharedPreferences
import android.text.TextUtils

class DashboardPresenterImp(val dashboardView: DashboardView): DashboardPresenter {
    override fun addData(
        nim: String,
        namaLengkap: String,
        prodi: String,
        kelas: String,
        alamat: String,
        email: String
    ) {
        if(
            TextUtils.isEmpty(nim) ||
            TextUtils.isEmpty(namaLengkap) ||
            TextUtils.isEmpty(prodi) ||
            TextUtils.isEmpty(kelas) ||
            TextUtils.isEmpty(alamat) ||
            TextUtils.isEmpty(email)) dashboardView.failedAddData()
        else {
            val formattedData = """
                NIM: $nim
                Nama Lengkap: $namaLengkap
                Prodi: $prodi
                Kelas: $kelas
                Alamat: $alamat
                Email: $email
            """.trimIndent()
            dashboardView.successAddData(formattedData)
        }
    }

    override fun logout() {
        dashboardView.moveLoginPage()
    }

}

