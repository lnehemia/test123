package com.example.week78_0706012410044_soal2.ui.view

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.week78_0706012410044_soal2.ui.model.AlbumModel
import com.example.week78_0706012410044_soal2.ui.viewmodel.ArtistViewModel

@Composable
fun ArtistView(
    artistName: String,
    onAlbumClick: (AlbumModel) -> Unit,
    viewModel: ArtistViewModel = viewModel()
) {
    LaunchedEffect(artistName) {
        viewModel.loadArtistData(artistName)
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFF272727)),
        contentAlignment = Alignment.Center
    ) {
        if (viewModel.isLoading.value) {
            CircularProgressIndicator(color = Color(0xFFf6cc50))
        } else if (viewModel.errorState.value != null) {
            Text(
                text = "Error: ${viewModel.errorState.value ?: ""}",
                color = Color(0xFFE74C3C),
                fontSize = 16.sp
            )
        } else if (viewModel.artistState.value != null) {
            val artist = viewModel.artistState.value
            val albums = viewModel.albumsState.value

            Column(
                modifier = Modifier.fillMaxSize()
            ) {
                artist?.let {
                    ArtistHeader(artist = artist)
                }
                AlbumGrid(
                    albums = albums,
                    onAlbumClick = onAlbumClick
                )
            }
        }
    }
}