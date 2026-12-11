package com.example.firstapp

import androidx.annotation.DrawableRes
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.firstapp.ui.theme.FIrstAppTheme

data class CardItem(
    @DrawableRes val imageResource: Int,
    val title: String,
    val content: String
)

val cardList = listOf(
    CardItem(R.drawable.img_1, "Заголовок 1", "Описание карточки 1"),
    CardItem(R.drawable.img_2, "Заголовок 2", "Описание карточки 2"),
    CardItem(R.drawable.img_3, "Заголовок 3", "Описание карточки 3"),
    CardItem(R.drawable.img_4, "Заголовок 4", "Описание карточки 4"),
    CardItem(R.drawable.img_1, "Заголовок 5", "Описание карточки 5"),
    CardItem(R.drawable.img_2, "Заголовок 6", "Описание карточки 6"),
    CardItem(R.drawable.img_3, "Заголовок 7", "Описание карточки 7"),
    CardItem(R.drawable.img_4, "Заголовок 8", "Описание карточки 8"),
)


@Composable
fun ListSample(modifier: Modifier = Modifier) {
    LazyColumn(modifier = modifier) {
        items(items = cardList) { item ->
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 6.dp, horizontal = 12.dp)
            ) {
                Row {
                    Image(
                        painter = painterResource(id = item.imageResource),
                        contentDescription = item.title,
                        modifier = Modifier
                            .clip(MaterialTheme.shapes.large)
                            .height(128.dp)
                            .width(128.dp),
                        contentScale = ContentScale.Crop
                    )
                    Column(
                        modifier = Modifier
                            .padding(16.dp)
                            .fillMaxWidth(),
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.Center
                    ) {
                        Text(text = item.title, style = MaterialTheme.typography.titleLarge)
                        Text(
                            text = item.content,
                            modifier = Modifier.fillMaxWidth(),
                            style = MaterialTheme.typography.bodyLarge
                        )
                    }
                }
            }
        }
    }
}

@Preview(showSystemUi = true)
@Composable
fun ListSamplePreview() {
    FIrstAppTheme { ListSample() }
}