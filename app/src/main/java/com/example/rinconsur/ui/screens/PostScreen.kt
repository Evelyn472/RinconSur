
package com.example.rinconsur.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.rinconsur.viewmodel.PostViewModel

@Composable
fun PostScreen(
    postViewModel: PostViewModel = viewModel()
) {
    val posts by postViewModel.posts.collectAsState()
    val cargando by postViewModel.cargando.collectAsState()
    val error by postViewModel.error.collectAsState()

    LaunchedEffect(Unit) {
        postViewModel.obtenerPosts()
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        Text(
            text = "Publicaciones externas",
            style = MaterialTheme.typography.headlineSmall
        )

        Spacer(modifier = Modifier.height(12.dp))

        Button(onClick = { postViewModel.obtenerPosts() }) {
            Text("Actualizar publicaciones")
        }

        Spacer(modifier = Modifier.height(12.dp))

        if (cargando) {
            CircularProgressIndicator()
        }

        error?.let {
            Text(
                text = it,
                color = MaterialTheme.colorScheme.error
            )
        }

        LazyColumn {
            items(posts) { post ->
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 6.dp)
                ) {
                    Column(modifier = Modifier.padding(12.dp)) {
                        Text(
                            text = "Publicación ${post.id}",
                            style = MaterialTheme.typography.titleMedium
                        )
                        Text(text = post.title)
                        Spacer(modifier = Modifier.height(6.dp))
                        Text(text = post.body)
                    }
                }
            }
        }
    }
}
