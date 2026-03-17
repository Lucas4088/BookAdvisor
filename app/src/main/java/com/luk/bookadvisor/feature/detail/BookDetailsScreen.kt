package com.luk.bookadvisor.feature.detail

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.unit.dp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import coil.compose.AsyncImage

@Composable
fun BookDetailScreen(
    bookId: String,
    viewModel: BookDetailsViewModel = hiltViewModel()
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    LaunchedEffect(bookId) {
        viewModel.loadDetails(bookId)
    }

    Box(modifier = Modifier.fillMaxSize()) {
        if (uiState.isLoading) {
            CircularProgressIndicator(modifier = Modifier.align(Alignment.Center))
        } else {
            uiState.bookDetails?.let { book ->
                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(16.dp),
                    verticalArrangement = Arrangement.Top,
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    AsyncImage(
                        model = book.thumbnailUrl,//?.replace("localhost", "10.0.2.2"), // Handle the local IP if needed
                        contentDescription = "Cover of ${book.title}",
                        modifier = Modifier
                            .size(240.dp) // Set the thumbnail size
                            .padding(4.dp),
                        contentScale = ContentScale.Crop,
                        // Optional: Add a placeholder or error image
                        //placeholder = painterResource(R.drawable.placeholder),
                        // error = painterResource(R.drawable.error_image)
                    )
                    Text(text = book.title, style = MaterialTheme.typography.headlineMedium)
                    Text(
                        text = "Published Year: ${book.publishedYear}",
                        style = MaterialTheme.typography.bodyLarge,
                        modifier = Modifier.padding(top = 8.dp)
                    )
                    book.description?.let {
                        Text(
                            text = it,
                            style = MaterialTheme.typography.bodyMedium,
                            modifier = Modifier.padding(top = 16.dp)
                        )
                    }

                    Button(
                        onClick = { /* TODO */ },
                        modifier = Modifier.padding(top = 32.dp)
                    ) {
                        Text("Add to Favorites")
                    }
                }
            } ?: run {
                if (!uiState.isLoading) {
                    Text(
                        text = "Book not found",
                        modifier = Modifier.align(Alignment.Center)
                    )
                }
            }
        }
    }
}
