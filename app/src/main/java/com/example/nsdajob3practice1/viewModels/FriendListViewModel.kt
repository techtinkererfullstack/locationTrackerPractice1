package com.example.nsdajob3practice1.viewModels

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.example.nsdajob3practice1.Repo.UserRepository
import com.example.nsdajob3practice1.models.AppUsers

class FriendListViewModel(private val repo: UserRepository) : ViewModel() {
    private val _userList = MutableLiveData<List<AppUsers>>()
    val userList: LiveData<List<AppUsers>> get() = _userList

    fun fetchUsers() {
        repo.getAllUsers { list ->
            _userList.postValue(list)
        }
    }
    //logout

    fun logOut() {
        repo.logOut()
    }

}