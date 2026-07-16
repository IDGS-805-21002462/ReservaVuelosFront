package com.diegop.reservavuelosapp.ViewModel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.diegop.reservavuelosapp.Modelo.Vuelo
import com.diegop.reservavuelosapp.Network.RetrofitClient
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class VuelosViewModel : ViewModel() {

    private val _vuelos = MutableStateFlow<List<Vuelo>>(emptyList())
    val vuelos: StateFlow<List<Vuelo>> = _vuelos

    private val _isLoading = MutableStateFlow(false)
    val isLoading: StateFlow<Boolean> = _isLoading

    private val _errorMessage = MutableStateFlow<String?>(null)
    val errorMessage: StateFlow<String?> = _errorMessage

    fun obtenerVuelos() {
        viewModelScope.launch {
            _isLoading.value = true
            _errorMessage.value = null
            try {
                val response = RetrofitClient.apiService.obtenerVuelos()
                _vuelos.value = response
            } catch (e: Exception) {
                _errorMessage.value = "Error de conexión: ${e.message}"
            } finally {
                _isLoading.value = false
            }
        }
    }

    fun agregarVuelo(vuelo: Vuelo, onSuccess: () -> Unit) {
        viewModelScope.launch {
            _isLoading.value = true
            _errorMessage.value = null
            try {
                RetrofitClient.apiService.agregarVuelo(vuelo)
                obtenerVuelos()
                onSuccess()
            } catch (e: Exception) {
                _errorMessage.value = "Error al agregar: ${e.message}"
            } finally {
                _isLoading.value = false
            }
        }
    }

    fun modificarVuelo(id: Int, vuelo: Vuelo, onSuccess: () -> Unit) {
        viewModelScope.launch {
            _isLoading.value = true
            _errorMessage.value = null
            try {
                RetrofitClient.apiService.modificarVuelo(id, vuelo)
                obtenerVuelos()
                onSuccess()
            } catch (e: Exception) {
                _errorMessage.value = "Error al modificar: ${e.message}"
            } finally {
                _isLoading.value = false
            }
        }
    }

    fun eliminarVuelo(id: Int) {
        viewModelScope.launch {
            _isLoading.value = true
            _errorMessage.value = null
            try {
                RetrofitClient.apiService.eliminarVuelo(id)
                obtenerVuelos()
            } catch (e: Exception) {
                _errorMessage.value = "Error al eliminar: ${e.message}"
            } finally {
                _isLoading.value = false
            }
        }
    }
}