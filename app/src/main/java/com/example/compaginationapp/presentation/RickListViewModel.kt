package com.example.compaginationapp.presentation

import androidx.lifecycle.ViewModel
import com.example.compaginationapp.data.RickMortyRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject
import androidx.paging.PagingData

@HiltViewModel
class RickListViewModel @Inject constructor(rickMortyRepository: RickMortyRepository): ViewModel(){

    val characters: Flow<PagingData<RickMortyModel>> = rickMortyRepository.getAllCharacters()

}