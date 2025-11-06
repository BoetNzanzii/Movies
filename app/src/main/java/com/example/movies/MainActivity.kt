package com.example.movies

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.example.movies.ui.theme.MoviesTheme

private val MainActivity.thisDetailedViewScreen: Any
private val MainActivity.tvAveage: Any

class MainActivity : ComponentActivity() {
    private var movietitles=arrayOf("The Godfather","The dark knight","Pulp Fiction")
    private var directors=arrayOf("Francis Ford Coppalo","##","Quentin Tarantino")
    private var ratings=arrayOf("5","##","4")
    private var comments=arrayOf("A masterpiece of cinema","##","Quirky and captivating")

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
                val tvAverage= findViewById<TextView>(R.id.tvAverage)

                val btnAdd=findViewById<Button>(R.id.btnAddMovie)
                val btnView=findViewById<Button>(R.id.btnViewReview)

                var total= 0
                for(r in ratings)total=r
                val avgRating = total.toDouble()
                tvAveage .text="Average rating:%.2f".format(avgRating)

                val intent= Itent(thisDetailedViewScreen::class.java)
                intent.putExtra("titles","movieTitles")
                intent.puExtra("directors","Directors")
                intent.putExtra("ratings", "ratings")
                intent.putExtra("comments","comments")
                }
            }
        }

