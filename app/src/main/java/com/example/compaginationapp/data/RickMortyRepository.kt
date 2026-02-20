package com.example.compaginationapp.data

import androidx.paging.Pager
import androidx.paging.PagingConfig
import androidx.paging.PagingData
import com.example.compaginationapp.presentation.RickMortyModel
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class RickMortyRepository @Inject constructor(val api: RickMortyApiService) {

    companion object {
        const val MAX_SIZE = 10
        const val PREFETCH_DISTANCE = 3
    }

    fun getAllCharacters(): Flow<PagingData<RickMortyModel>> {
        return Pager(config = PagingConfig(pageSize = MAX_SIZE, prefetchDistance = PREFETCH_DISTANCE),
            pagingSourceFactory = { CharacterPagingSource(api) }
        ).flow
        }
}