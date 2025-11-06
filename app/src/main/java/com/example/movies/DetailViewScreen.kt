package com.example.movies

import android.os.Bundle
import android.widget.Button
import android.widget.LinearLayout
import android.widget.TextView
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.example.movies.ui.theme.MovieReviewAppTheme
class DetaileViewScreen : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            val titles = intent.getStringArrayExtra("Titles")
            val directors= intent.getStringArrayExtra("directors")
            val ratings= intent.getStringArrayExtra("ratings")
            val comments= intent.getStringArrayExtra("comments")

            val layout = findViewById<LinearLayout>(R.id.movieList)
            findViewById<Button>(R.id.btnBack)

            if (titles!=null && directors!=null && ratings!=null && comments!=null)
                for (i in titles.indices){
                    val text= TextView(this)
                    text.text="$ {Movie Titles}{Directors};$ {Directors & Ratings}" +
                            "\nComment:${comments[i]}"
                    text.text=20f
                    text.setPadding(0,10,0,10)
                    layout.addView(text)
                }
        }
    }