package com.example.itmoolympmobile.util

import android.os.Build
import androidx.annotation.RequiresApi
import java.time.LocalDateTime
import java.time.format.DateTimeFormatter

object TimeUtil {
    @RequiresApi(Build.VERSION_CODES.O)
    val df = DateTimeFormatter.ofPattern("yyyy-MM-dd")
    @RequiresApi(Build.VERSION_CODES.O)
    val date = LocalDateTime.now().format(df)
    @RequiresApi(Build.VERSION_CODES.O)
    val toDate = LocalDateTime.now().plusDays(2).format(df)
}