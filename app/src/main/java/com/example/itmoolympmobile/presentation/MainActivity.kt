package com.example.itmoolympmobile.presentation

import android.os.Build
import android.os.Bundle
import android.util.Log
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.annotation.RequiresApi
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.lifecycle.lifecycleScope
import com.example.itmoolympmobile.presentation.upcuming.UpcomingScreen
import com.example.itmoolympmobile.ui.theme.ItmoOlympMobileTheme
import com.example.itmoolympmobile.util.TimeUtil
import com.example.network.ApiService
import com.example.network.dto.FootballApiResponse
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.launch
import javax.inject.Inject

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    @Inject
    lateinit var api: ApiService
    @RequiresApi(Build.VERSION_CODES.O)
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            ItmoOlympMobileTheme {
                UpcomingScreen()
            }
        }


//        lateinit var response: FootballApiResponse
//        lifecycleScope.launch {
//            response = api.getMatches(fromDate = TimeUtil.date, toDate = TimeUtil.toDate)
//            Log.d("MainActivity", "onCreate: ${response}")
//        }
    }
}

@Composable
fun Greeting(name: String, modifier: Modifier = Modifier) {
    Text(
        text = "Hello $name!",
        modifier = modifier
    )
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    ItmoOlympMobileTheme {
        Greeting("Android")
    }
}