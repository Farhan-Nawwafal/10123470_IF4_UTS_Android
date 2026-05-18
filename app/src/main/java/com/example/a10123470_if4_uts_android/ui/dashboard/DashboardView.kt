package com.example.a10123470_if4_uts_android.ui.dashboard

interface DashboardView {
    fun successAddData(formattedData: String)
    fun failedAddData()
    fun moveLoginPage()

    fun clearForm()
}