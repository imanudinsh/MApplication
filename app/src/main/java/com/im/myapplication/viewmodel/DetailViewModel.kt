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

class DetailViewModel(private val repository: UserRepository = UserRepository()) : ViewModel() {
    private val _userDetail = MutableStateFlow<Resource<User>>(Resource.Loading())
    val userDetail = _userDetail.asStateFlow()

    fun fetchUserDetail(id: Int) {
        viewModelScope.launch {
            try {
                val user = repository.getUserDetail(id)
                _userDetail.value = Resource.Success(user)
            } catch (e: Exception) {
                val message = if (e is UnknownHostException) {
                    "Failed to fetch data. Please check your internet connection."
                } else {
                    e.message ?: "Terjadi kesalahan"
                }
                _userDetail.value = Resource.Error(message)
            }
        }
    }
}
