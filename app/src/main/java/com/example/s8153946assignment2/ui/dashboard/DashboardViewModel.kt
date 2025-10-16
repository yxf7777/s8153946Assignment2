package com.example.s8153946assignment2.ui.dashboard

import androidx.lifecycle.*
import com.example.s8153946assignment2.data.model.Movie
import com.example.s8153946assignment2.data.repository.MovieRepository
import com.example.s8153946assignment2.util.Resource
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject
// 🧠 DashboardViewModel
// This ViewModel manages movie data loading for the dashboard screen.
// It communicates with MovieRepository to fetch data from API,
// and exposes LiveData<Resource<List<Movie>>> for UI observation.

@HiltViewModel
class DashboardViewModel @Inject constructor(
    private val repository: MovieRepository
) : ViewModel() {

    private val _movies = MutableLiveData<Resource<List<Movie>>>()
    val movies: LiveData<Resource<List<Movie>>> = _movies

    fun loadMovies(keypass: String) {
        _movies.value = Resource.Loading<List<Movie>>()
        viewModelScope.launch {
            try {
                val response = repository.getMovies(keypass)
                _movies.value = Resource.Success(response.entities)
            } catch (e: Exception) {
                _movies.value = Resource.Error(e.message ?: "Failed to load data")
            }
        }
    }
}
