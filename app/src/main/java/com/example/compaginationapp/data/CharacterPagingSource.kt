package com.example.compaginationapp.data

import androidx.paging.PagingSource
import androidx.paging.PagingState
import com.example.compaginationapp.presentation.RickMortyModel
import javax.inject.Inject
import java.io.IOException


class CharacterPagingSource @Inject constructor(private val api: RickMortyApiService) :
    PagingSource<Int, RickMortyModel>() {
    override suspend fun load(params: LoadParams<Int>): LoadResult<Int, RickMortyModel> {

        return try {
            val page = params.key ?: 1
            val response = api.getCharacters(page)
            val characters = response.results

            val prevKey = if (page > 0) page - 1 else null
            val nextKey = if (response.info.next != null) page + 1 else null

            LoadResult.Page(
                data = characters.map { it.toPresentation() },
                prevKey = prevKey,
                nextKey = nextKey
            )
        } catch (exception: IOException) {
            LoadResult.Error(exception)
        }
    }

    override fun getRefreshKey(state: PagingState<Int, RickMortyModel>): Int? {
        return state.anchorPosition
    }

}



