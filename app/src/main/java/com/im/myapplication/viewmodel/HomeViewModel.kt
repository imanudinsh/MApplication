package com.im.myapplication.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.im.myapplication.data.model.User
import com.im.myapplication.data.repository.UserRepository
import com.im.myapplication.utils.Resource
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import java.net.UnknownHostException

class HomeViewModel(private val repository: UserRepository = UserRepository()) : ViewModel() {
    private val _user = MutableStateFlow<Resource<List<User>>>(Resource.Loading())
    val users = _user.asStateFlow()

    fun fetchUsers() {
        viewModelScope.launch {
            try {
                val response = repository.getUsers()
                _user.value = Resource.Success(response)
            } catch (e: Exception) {
                val message = if (e is UnknownHostException) {
                    "Failed to fetch data. Please check your internet connection."
                } else {
                    e.message ?: "Error"
                }
                _user.value = Resource.Error(message)
            }
        }
    }
}
