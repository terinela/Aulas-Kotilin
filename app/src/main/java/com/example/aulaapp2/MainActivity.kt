package com.example.aulaapp2

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.aulaapp2.ui.theme.AulaApp2Theme

data class Pessoa(
    val nome: String,
    val descricao: String
)
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        setContent {
            AulaApp2Theme {
                Scaffold(
                    modifier = Modifier.fillMaxSize()
                ) { innerPadding ->

                    ListaColum(
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}

@Composable
fun ListaColum(modifier: Modifier = Modifier) {

    val itemsList = List(100) { index ->
        Pessoa(
            nome = "Nome ${index + 1}",
            descricao = "Esta é a descrição do item número ${index + 1}"
        )
    }

    LazyColumn(modifier = modifier) {
        items(itemsList) { item ->
            Column(modifier = Modifier.padding(16.dp)) {

                Text(
                    text = item.nome,
                    style = MaterialTheme.typography.titleMedium
                )

                Text(
                    text = item.descricao,
                    style = MaterialTheme.typography.bodyMedium,
                    modifier = Modifier.padding(top = 4.dp)
                )    }
    }
}
}
@Preview(showBackground = true)
@Composable
fun ListaColumPreview() {
    AulaApp2Theme {
        ListaColum()
    }
}
