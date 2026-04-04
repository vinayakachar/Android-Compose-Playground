package com.developer.androidcomposeplayground

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.util.Log.e
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import com.developer.androidcomposeplayground.androidbasics.intents.SecondActivity
import com.developer.androidcomposeplayground.androidbasics.viewmodel.CounterApp
import com.developer.androidcomposeplayground.androidbasics.viewmodel.ScoreViewModel
import com.developer.androidcomposeplayground.jetpackcompose.navigation.NavGraph
import com.developer.androidcomposeplayground.ui.theme.JetComposeMissionAndroidTheme

class MainActivity : ComponentActivity() {

//   private val viewModel: ScoreViewModel by viewModels()
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            JetComposeMissionAndroidTheme {
                Column(modifier = Modifier.fillMaxSize(),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.Center){
                    Text(text = "Main Activity")

                    Button(onClick = {
                        val intent= Intent(this@MainActivity, SecondActivity::class.java)
                        startActivity(intent)
                    }) {
                        Text(text = "Go to Second Activity")
                    }
                    Button(onClick = {
                        val intent= Intent(Intent.ACTION_VIEW)
                        intent.data= Uri.parse("https://github.com/vinayakachar")
                        startActivity(intent)

                    }) {
                        Text(text = "Go to Github profile Link")
                    }
                    Button(onClick = {
                        val intet= Intent(Intent.ACTION_MAIN)
                        intet.setPackage("com.google.android.apps.maps")
                        try {
                            startActivity(intet)
                        }catch (e:Exception){
                        e.printStackTrace()
                    }

                    }) {
                        Text(text = "Open the maps")
                    }

                    Button(onClick = {
                        val intent= Intent(Intent.ACTION_SENDTO)
                        intent.type="text/plain"
                        intent.putExtra(Intent.EXTRA_TEXT,"Hi Im from the hell")
                        startActivity(Intent.createChooser(intent,"Share with"))

                    }) {
                        Text(text = "Send text message")
                    }
                }
            }
        }
    }
}
