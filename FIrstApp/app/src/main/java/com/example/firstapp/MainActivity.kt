package com.example.firstapp

import android.os.Bundle
import android.util.Log
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.windowsizeclass.ExperimentalMaterial3WindowSizeClassApi
import androidx.compose.material3.windowsizeclass.calculateWindowSizeClass
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import com.example.firstapp.ui.theme.FIrstAppTheme

private const val TAG = "LifecycleDemo"

private enum class Demo {
    HELLO, BUTTON, INITIALS, CIRCLES, CONTACTS, WATER_TRACKER,

    LIST, COUNTER, NAVIGATION, ADAPTIVE
}
private val currentDemo = Demo.NAVIGATION

class MainActivity : ComponentActivity() {

    @OptIn(ExperimentalMaterial3WindowSizeClassApi::class)
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        Log.d(TAG, "onCreate")
        enableEdgeToEdge()
        setContent {
            FIrstAppTheme {
                val windowSize = calculateWindowSizeClass(this@MainActivity)
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    val m = Modifier.padding(innerPadding)
                    when (currentDemo) {
                        Demo.HELLO -> Hello("Android", m)
                        Demo.BUTTON -> WideButton(m)
                        Demo.INITIALS -> InitialsHeader(modifier = m)
                        Demo.CIRCLES -> Column(m) {
                            CircleTopEnd()
                            CircleStretchedPurple()
                        }
                        Demo.CONTACTS -> ContactList(sampleContacts, m)
                        Demo.WATER_TRACKER -> WaterTracker(m)

                        Demo.LIST -> ListSample(m)
                        Demo.COUNTER -> CounterScreen(m)
                        Demo.NAVIGATION -> AppNavigation(modifier = m)
                        Demo.ADAPTIVE -> AdaptiveApp(windowSize.widthSizeClass, m)
                    }
                }
            }
        }
    }

    override fun onStart() { super.onStart(); Log.d(TAG, "onStart") }
    override fun onResume() { super.onResume(); Log.d(TAG, "onResume") }
    override fun onPause() { super.onPause(); Log.d(TAG, "onPause") }
    override fun onStop() { super.onStop(); Log.d(TAG, "onStop") }
    override fun onDestroy() { super.onDestroy(); Log.d(TAG, "onDestroy") }
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    FIrstAppTheme {
        Greeting("Android")
    }
}

@Composable
fun Greeting(name: String, modifier: Modifier = Modifier) {
    Surface(color = Color.Red) {
        Text(
            text = "Hello $name!",
            modifier = modifier
        )
    }
}