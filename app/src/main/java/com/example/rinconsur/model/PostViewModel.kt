package com.example.rinconsur.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.rinconsur.data.repository.PostRepository
import com.example.rinconsur.model.Post
import kotlinx.coroutines.launch
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow

class PostViewModel : ViewModel() {

    private val repository = PostRepository()

    private val _posts = MutableStateFlow<List<Post>>(emptyList())
    val posts: StateFlow<List<Post>> = _posts

    private val _cargando = MutableStateFlow(false)
    val cargando: StateFlow<Boolean> = _cargando

    private val _error = MutableStateFlow<String?>(null)
    val error: StateFlow<String?> = _error

    fun obtenerPosts() {
        viewModelScope.launch {
            _cargando.value = true
            _error.value = null

            try {
                _posts.value = repository.obtenerPosts()
            } catch (e: Exception) {
                _error.value = "Error al consultar publicaciones: ${e.message}"
            } finally {
                _cargando.value = false
            }
        }
    }
}