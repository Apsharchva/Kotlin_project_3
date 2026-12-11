package com.example.firstapp

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

data class Contact(
    val firstName: String,
    val middleName: String,
    val lastName: String,
    val phone: String,
    val address: String
)

val sampleContacts = listOf(
    Contact("Виктор", "Александрович", "Фоменков", "+7 495 495 95 95", "г. Москва"),
    Contact("Денис", "Чеготович", "Фирсов", "-", "Иркутская обл."),
    Contact("Людмила", "-", "Семеновна", "+7", "г. Москва")
)

// Картинка 1: простой Column с текстами
@Composable
fun ContactColumn(contact: Contact, modifier: Modifier = Modifier) {
    Column(modifier = modifier) {
        Text("Имя: ${contact.firstName}")
        Text("Фамилия: ${contact.lastName}")
        Text("Отчество: ${contact.middleName}")
        Text("Мобильный телефон: ${contact.phone}")
        Text("Адрес: ${contact.address}")
    }
}

// Картинка 2: карточка с серым фоном, тексты по центру
@Composable
fun ContactCard(contact: Contact, modifier: Modifier = Modifier) {
    Column(
        modifier = modifier
            .fillMaxWidth()
            .background(Color.LightGray)
            .padding(8.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text("Имя: ${contact.firstName}")
        Text("Фамилия: ${contact.lastName}")
        Text("Отчество: ${contact.middleName}")
        Text("Мобильный телефон: ${contact.phone}")
        Text("Адрес: ${contact.address}")
    }
}

// Список из карточек (Column)
@Composable
fun ContactList(contacts: List<Contact>, modifier: Modifier = Modifier) {
    Column(
        modifier = modifier.padding(8.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        contacts.forEach { ContactCard(it) }
    }
}

// Row: карточка + иконка-звезда справа
@Composable
fun ContactRow(contact: Contact, modifier: Modifier = Modifier) {
    Row(
        modifier = modifier
            .fillMaxWidth()
            .padding(8.dp)
            .background(Color.LightGray)
            .padding(8.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Column(
            modifier = Modifier.weight(1f),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text("Имя: ${contact.firstName}")
            Text("Фамилия: ${contact.lastName}")
            Text("Отчество: ${contact.middleName}")
            Text("Мобильный телефон: ${contact.phone}")
            Text("Адрес: ${contact.address}")
        }
        Icon(
            imageVector = Icons.Filled.Star,
            contentDescription = "Избранное",
            tint = Color(0xFFFF5722)
        )
    }
}

@Preview(name = "portrait", showSystemUi = true)
@Composable
fun ContactColumnPreview() = ContactColumn(sampleContacts[0])

@Preview(name = "portrait", showSystemUi = true)
@Composable
fun ListPreview() = ContactList(sampleContacts)

@Preview(name = "portrait", showSystemUi = true)
@Composable
fun ContactRowPreview() = ContactRow(sampleContacts[0])
