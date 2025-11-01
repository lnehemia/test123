package com.example.week78_0706012410044_soal2.ui.viewmodel

import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.week78_0706012410044_soal2.data.repository.ArtistRepository
import com.example.week78_0706012410044_soal2.ui.model.AlbumDetailModel
import com.example.week78_0706012410044_soal2.ui.model.TrackModel
import kotlinx.coroutines.launch

class AlbumDetailViewModel : ViewModel() {
    private val repository = ArtistRepository()
    val albumDetailState = mutableStateOf<AlbumDetailModel?>(null)
    val tracksState = mutableStateOf<List<TrackModel>>(emptyList())
    val isLoading = mutableStateOf(false)
    val errorState = mutableStateOf<String?>(null)

    fun loadAlbumData(albumId: String) {
        isLoading.value = true
        errorState.value = null
        albumDetailState.value = null
        tracksState.value = emptyList()

        viewModelScope.launch {
            val albumDetail = repository.getAlbumDetail(albumId)
            val tracks = repository.getAlbumTracks(albumId)

            albumDetailState.value = albumDetail
            tracksState.value = tracks

            if (albumDetail == null) {
                errorState.value = "Album not found"
            }
            isLoading.value = false
        }
    }
}