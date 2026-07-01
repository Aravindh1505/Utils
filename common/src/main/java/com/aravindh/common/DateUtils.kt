package com.aravindh.common

import android.util.Log
import java.text.DateFormatSymbols
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

val liveTimeStamp: Long
    get() = Date().time

val currentDate: String
    get() = SimpleDateFormat("dd MMM yyyy", Locale.getDefault()).format(Date())

val monthsNames: Array<String>
    get() = DateFormatSymbols().shortMonths

fun getMonthName(monthNum: Int): String {
    try {
        return monthsNames[monthNum - 1]
    } catch (e: Exception) {
        Log.e("UtilsLibrary", "DateUtils::getMonthName  ||  error -> ${e.message})")
        return ""
    }

}