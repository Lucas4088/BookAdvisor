package com.luk.bookadvisor.feature.search

import androidx.compose.foundation.LocalIndication
import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.foundation.indication
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.PressInteraction
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import com.luk.bookadvisor.feature.search.model.BookSearchItem


@Composable
fun SearchList(
    items: List<BookSearchItem>,
    onItemClick: (BookSearchItem) -> Unit
) {
    LazyColumn(modifier = Modifier.fillMaxSize()) {
        items(items) { item ->
            SearchRow(item = item, onItemClick = { onItemClick(item) })
        }
    }
}

@Composable
fun SearchRow(item: BookSearchItem, onItemClick: (BookSearchItem) -> Unit) {

    var isExpanded by remember { mutableStateOf(false) }
    val interactionSource = remember { MutableInteractionSource() }

    Surface(
        modifier = Modifier
            .fillMaxWidth()
            .indication(interactionSource, LocalIndication.current)
            .pointerInput(Unit) {
                detectTapGestures(
                    onTap = {
                        onItemClick(item)
                    },
                    onLongPress = {
                        isExpanded = !isExpanded
                    },
                    onPress = { offset ->
                        // 3. Manually trigger the ripple animation on press
                        val press = PressInteraction.Press(offset)
                        interactionSource.emit(press)
                        tryAwaitRelease()
                        interactionSource.emit(
                            PressInteraction.Release(
                                press
                            )
                        )
                    }
                )
            }
    ) {
        Column { // Use a Column to stack the Row and the Divider vertically
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(8.dp),
                verticalAlignment = Alignment.CenterVertically // Centers image and text vertically
            ) {
                AsyncImage(
                    model = item.smallThumbnail?.replace(
                        "localhost",
                        "127.0.0.1"
                    ), // Fix for USB tunnel
                    contentDescription = "Cover of ${item.bookTitle}",
                    modifier = Modifier
                        .size(64.dp) // Increased size for visibility
                        .padding(4.dp),
                    contentScale = ContentScale.Crop,
                )


                Text(
                    text = item.bookTitle,
                    modifier = Modifier
                        .padding(start = 16.dp) // Space between image and text
                        .weight(1f), // Takes up remaining horizontal space
                    maxLines = if (isExpanded) Int.MAX_VALUE else 1,
                    overflow = TextOverflow.Ellipsis,
                    style = MaterialTheme.typography.bodyLarge
                )
            }
            HorizontalDivider(modifier = Modifier.padding(horizontal = 8.dp))
        }
    }
}

@Preview(showBackground = true, name = "Single Row Preview")
@Composable
fun SearchRowPreview() {
    MaterialTheme {
        SearchRow(
            item = BookSearchItem(id = "bookId1", bookTitle = "Sample Book Title"),
            onItemClick = {} // Empty lambda for preview
        )
    }
}

@Preview(showBackground = true, name = "Full List Preview")
@Composable
fun SearchListPreview() {
    MaterialTheme {
        Surface {
            SearchList(
                items = listOf(
                    BookSearchItem(id = "bookId1", bookTitle = "The Great Gatsby"),
                    BookSearchItem(id = "bookId2", bookTitle = "1984"),
                    BookSearchItem(id = "bookId3", bookTitle = "The Hobbit")
                ),
                onItemClick = {}
            )
        }
    }
}