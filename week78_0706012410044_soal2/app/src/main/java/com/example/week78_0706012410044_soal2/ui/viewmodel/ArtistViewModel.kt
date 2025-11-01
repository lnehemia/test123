package com.example.week78_0706012410044_soal2.ui.viewmodel

import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.week78_0706012410044_soal2.data.repository.ArtistRepository
import com.example.week78_0706012410044_soal2.ui.model.AlbumModel
import com.example.week78_0706012410044_soal2.ui.model.ArtistModel
import kotlinx.coroutines.launch

class ArtistViewModel : ViewModel() {
    private val repository = ArtistRepository()

    val artistState = mutableStateOf<ArtistModel?>(null)
    val albumsState = mutableStateOf<List<AlbumModel>>(emptyList())
    val isLoading = mutableStateOf(false)
    val errorState = mutableStateOf<String?>(null)

    fun loadArtistData(artistName: String) {
        isLoading.value = true
        errorState.value = null
        artistState.value = null
        albumsState.value = emptyList()

        viewModelScope.launch {
            val artist = repository.getArtist(artistName)
            val albums = repository.getAlbums(artistName)

            artistState.value = artist
            albumsState.value = albums

            if (artist == null && albums.isEmpty()) {
                errorState.value = "No artist or albums found"
            } else if (albums.isEmpty()) {
                errorState.value = "No albums found"
            }
            isLoading.value = false
        }
    }
}