package com.example.slideshowlist

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { SlideshowListScreen() }
    }
}

@Composable
fun SlideshowListScreen() {
    val slides = sampleSlides()

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .padding(8.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        items(slides) { slide -> SlideCard(slide) }
    }
}

@Composable
fun SlideCard(item: SlideItem) {
    Card(
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp),
        modifier = Modifier.fillMaxWidth()
    ) {
        Row(
            modifier = Modifier.padding(12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Image(
                painter = painterResource(id = item.imageRes),
                contentDescription = item.title,
                modifier = Modifier.size(80.dp)
            )

            Spacer(Modifier.width(12.dp))

            Column {
                Text(text = item.title, style = MaterialTheme.typography.titleMedium)
                Spacer(Modifier.height(4.dp))
                Text(text = item.description, style = MaterialTheme.typography.bodyMedium)
            }
        }
    }
}

fun sampleSlides() = listOf(
    SlideItem(R.drawable.img1, "Beach Sunrise", "A beautiful sunrise over the ocean."),
    SlideItem(R.drawable.img2, "Mountain View", "Snow-capped mountains on a clear day."),
    SlideItem(R.drawable.img3, "City Nights", "Downtown lights glowing at night."),
    SlideItem(R.drawable.img4, "Forest Path", "A calm walk through green woods."),
    SlideItem(R.drawable.img5, "Desert Sunset", "Sunset falling over orange dunes."),
    SlideItem(R.drawable.img6, "Flower Field", "Vibrant flowers across a mountain plain."),
    SlideItem(R.drawable.img7, "Lake Mirror", "A still lake reflecting the sky."),
    SlideItem(R.drawable.img8, "Autumn Colors", "Golden trees during fall season."),
    SlideItem(R.drawable.img9, "Evening Dock", "Peaceful dock under a pink sky."),
    SlideItem(R.drawable.img10, "Golden Forest", "Sunlight streaming through tall trees.")
)

@Preview(showBackground = true)
@Composable
fun PreviewList() {
    SlideshowListScreen()
}
