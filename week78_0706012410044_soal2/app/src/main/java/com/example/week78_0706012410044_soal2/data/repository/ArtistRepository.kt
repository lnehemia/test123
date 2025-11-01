package com.example.week78_0706012410044_soal2.data.repository

import com.example.week78_0706012410044_soal2.ui.model.AlbumDetailModel
import com.example.week78_0706012410044_soal2.ui.model.AlbumModel
import com.example.week78_0706012410044_soal2.ui.model.ArtistModel
import com.example.week78_0706012410044_soal2.ui.model.TrackModel

class ArtistRepository {
    private val service = com.example.week78_0706012410044_soal2.data.container.ArtistContainer.artistService

    suspend fun getArtist(artistName: String): ArtistModel? {
        val response = service.searchArtist(artistName)

        if (response.artists != null && response.artists.isNotEmpty()) {
            val artist = response.artists[0]
            return ArtistModel(
                id = artist.idArtist,
                name = artist.strArtist ?: "Unknown Artist",
                genre = artist.strGenre ?: "Unknown",
                biography = artist.strBiographyEN ?: "No biography available",
                thumbUrl = artist.strArtistThumb
            )
        }
        return null
    }

    suspend fun getAlbums(artistName: String): List<AlbumModel> {
        val response = service.searchAlbum(artistName)

        if (response.album == null || response.album.isEmpty()) {
            return emptyList()
        }

        val albumList = mutableListOf<AlbumModel>()

        for (albumDto in response.album) {
            if (albumDto.idAlbum.isNullOrEmpty() || albumDto.strAlbum.isNullOrEmpty()) {
                continue
            }

            val albumModel = AlbumModel(
                id = albumDto.idAlbum,
                name = albumDto.strAlbum,
                artist = albumDto.strArtist ?: artistName,
                year = albumDto.intYearReleased ?: "Unknown",
                genre = albumDto.strGenre ?: "Unknown",
                thumbUrl = albumDto.strAlbumThumb
            )

            albumList.add(albumModel)
        }

        return albumList.toList()
    }

    suspend fun getAlbumDetail(albumId: String): AlbumDetailModel? {
        val response = service.getAlbumDetail(albumId)
        return if (response.album != null && response.album.isNotEmpty()) {
            val album = response.album[0]
            AlbumDetailModel(
                id = album.idAlbum,
                name = album.strAlbum ?: "Unknown Album",
                artist = album.strArtist ?: "Unknown Artist",
                year = album.intYearReleased ?: "Unknown",
                genre = album.strGenre ?: "Unknown",
                thumbUrl = album.strAlbumThumb,
                description = album.strDescriptionEN ?: "No description available"
            )
        } else {
            null
        }
    }

    suspend fun getAlbumTracks(albumId: String): List<TrackModel> {
        val response = service.getAlbumTracks(albumId)
        return response.track?.map { track ->
            TrackModel(
                id = track.idTrack,
                name = track.strTrack ?: "Unknown Track",
                album = track.strAlbum ?: "Unknown Album",
                duration = track.intDuration ?: "0"
            )
        } ?: emptyList()
    }
}