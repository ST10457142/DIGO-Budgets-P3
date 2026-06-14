package com.digobudgets.ui.login

import android.content.Context
import androidx.lifecycle.*
import com.digobudgets.data.entities.User
import com.digobudgets.repository.AppRepository
import kotlinx.coroutines.launch

sealed class LoginResult {
    data class Success(val userId: Int, val username: String) : LoginResult()
    data class Error(val message: String) : LoginResult()
}

class LoginViewModel(private val repo: AppRepository) : ViewModel() {

    val result = MutableLiveData<LoginResult>()

    fun login(username: String, password: String) {
        viewModelScope.launch {
            val user = repo.login(username, password)
            if (user != null) result.postValue(LoginResult.Success(user.id, user.username))
            else result.postValue(LoginResult.Error("Invalid username or password"))
        }
    }

    fun register(username: String, password: String) {
        viewModelScope.launch {
            if (repo.getUserByUsername(username) != null) {
                result.postValue(LoginResult.Error("Username already taken"))
                return@launch
            }
            try {
                val id = repo.register(User(username = username, password = password))
                result.postValue(LoginResult.Success(id.toInt(), username))
            } catch (e: Exception) {
                result.postValue(LoginResult.Error("Registration failed"))
            }
        }
    }
}

class LoginViewModelFactory(private val ctx: Context) : ViewModelProvider.Factory {
    @Suppress("UNCHECKED_CAST")
    override fun <T : ViewModel> create(modelClass: Class<T>): T =
        LoginViewModel(AppRepository(ctx)) as T
}
