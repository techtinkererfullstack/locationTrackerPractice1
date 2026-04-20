package com.example.nsdajob3practice1.viewModels

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.example.nsdajob3practice1.Repo.UserRepository
import com.example.nsdajob3practice1.models.AppUsers

class MapsViewModel(private val repo: UserRepository) : ViewModel() {

    private val _user = MutableLiveData<AppUsers?>()
    val user: LiveData<AppUsers?> = _user

    private val _userList = MutableLiveData<List<AppUsers>>()
    val userList: LiveData<List<AppUsers>> = _userList

    fun loadSingleUser(userId: String) {
        repo.getUserById(userId) {
            _user.postValue(it)
        }
    }

    fun loadAllUsers() {
        repo.getAllUsers {
            _userList.postValue(it)
        }
    }
}