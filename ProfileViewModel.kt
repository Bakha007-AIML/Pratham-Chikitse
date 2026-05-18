package com.prathamchikitse.ui.profile

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.prathamchikitse.data.repository.UserRepository
import com.prathamchikitse.model.User
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class ProfileViewModel @Inject constructor(private val repository: UserRepository) : ViewModel() {
    private val _profile = MutableStateFlow<User?>(null)
    val profile: StateFlow<User?> = _profile
    val message = MutableStateFlow<String?>(null)

    fun load() = viewModelScope.launch { _profile.value = repository.profile() }
    fun save(name: String, phone: String, district: String, language: String) = viewModelScope.launch {
        runCatching { repository.updateProfile(name, phone, district, language) }
            .onSuccess { message.value = "Profile updated"; load() }
            .onFailure { message.value = it.localizedMessage ?: "Update failed" }
    }
    fun signOut() = repository.signOut()
    fun deleteAccount() = viewModelScope.launch { repository.deleteAccount() }
}
