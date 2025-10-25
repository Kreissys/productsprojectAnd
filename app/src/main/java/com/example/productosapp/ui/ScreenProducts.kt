package com.example.productosapp.ui

import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import coil.compose.rememberAsyncImagePainter
import com.example.productosapp.viewmodel.ProductViewModel
import coil.compose.rememberAsyncImagePainter

@Composable
fun ScreenProducts(viewModel: ProductViewModel = viewModel()) {
    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .padding(10.dp)
    ) {
        items(viewModel.products) { product ->
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(8.dp)
                    .clickable { viewModel.selectProduct(product) },
                elevation = CardDefaults.cardElevation(4.dp)
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier.padding(10.dp)
                ) {
                    Image(
                        painter = rememberAsyncImagePainter(product.thumbnail),
                        contentDescription = product.title,
                        modifier = Modifier.size(80.dp)
                    )
                    Spacer(Modifier.width(10.dp))
                    Column {
                        Text(product.title, fontWeight = FontWeight.Bold)
                        Text("S/ ${product.price}")
                    }
                }
            }
        }
    }

    viewModel.selectedProduct?.let { product ->
        AlertDialog(
            onDismissRequest = { viewModel.selectProduct(null) },
            title = { Text(product.title) },
            text = {
                Column {
                    Image(
                        painter = rememberAsyncImagePainter(product.thumbnail),
                        contentDescription = product.title,
                        modifier = Modifier.size(200.dp)
                    )
                    Text(product.description)
                    Text("Precio: S/ ${product.price}")
                }
            },
            confirmButton = {
                TextButton(onClick = { viewModel.selectProduct(null) }) {
                    Text("Cerrar")
                }
            }
        )
    }
}
