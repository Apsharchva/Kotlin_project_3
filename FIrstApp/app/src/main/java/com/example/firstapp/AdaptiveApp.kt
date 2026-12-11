package com.example.firstapp

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.windowsizeclass.WindowWidthSizeClass
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.firstapp.ui.theme.FIrstAppTheme

data class Item(val id: Int, val title: String, val description: String)

val itemList = List(10) {
    Item(it + 1, "Элемент ${it + 1}", "Подробное описание элемента ${it + 1}")
}

@Composable
fun AdaptiveApp(
    windowSize: WindowWidthSizeClass,
    modifier: Modifier = Modifier
) {
    when (windowSize) {
        WindowWidthSizeClass.Compact -> SingleColumnLayout(modifier)
        WindowWidthSizeClass.Medium,
        WindowWidthSizeClass.Expanded -> TwoColumnLayout(modifier)
        else -> SingleColumnLayout(modifier)
    }
}

@Composable
fun SingleColumnLayout(modifier: Modifier = Modifier) {
    LazyColumn(modifier = modifier.fillMaxSize()) {
        items(itemList) { item ->
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(8.dp)
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text(item.title, style = MaterialTheme.typography.titleLarge)
                    Text(item.description, style = MaterialTheme.typography.bodyLarge)
                }
            }
        }
    }
}

@Composable
fun TwoColumnLayout(modifier: Modifier = Modifier) {
    var selected by remember { mutableIntStateOf(0) }
    Row(modifier = modifier.fillMaxSize()) {
        LazyColumn(modifier = Modifier.weight(1f).fillMaxHeight()) {
            items(itemList) { item ->
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(8.dp)
                        .clickable { selected = item.id - 1 }
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Text(item.title, style = MaterialTheme.typography.titleLarge)
                    }
                }
            }
        }
        Column(
            modifier = Modifier
                .weight(1f)
                .fillMaxHeight()
                .padding(24.dp)
        ) {
            val item = itemList[selected]
            Text(item.title, style = MaterialTheme.typography.headlineMedium)
            Text(item.description, style = MaterialTheme.typography.bodyLarge)
        }
    }
}

@Preview(name = "Compact", widthDp = 360, heightDp = 640, showBackground = true)
@Composable
fun CompactPreview() {
    FIrstAppTheme { AdaptiveApp(WindowWidthSizeClass.Compact) }
}

@Preview(name = "Expanded", widthDp = 900, heightDp = 600, showBackground = true)
@Composable
fun ExpandedPreview() {
    FIrstAppTheme { AdaptiveApp(WindowWidthSizeClass.Expanded) }
}