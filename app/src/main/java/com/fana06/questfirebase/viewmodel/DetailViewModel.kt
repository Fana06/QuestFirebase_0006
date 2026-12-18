package com.fana06.questfirebase.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.fana06.questfirebase.modeldata.Siswa
import com.fana06.questfirebase.repositori.RepositorySiswa
import com.fana06.questfirebase.view.route.DestinasiDetail
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.launch

sealed interface StatusUIDetail {
    data class Success(val satusiswa: Siswa) : StatusUIDetail
    object Error : StatusUIDetail
    object Loading : StatusUIDetail
}

class DetailViewModel(
    savedStateHandle: SavedStateHandle,
    private val repositorySiswa: RepositorySiswa
) : ViewModel() {

    private val idSiswa: Long? = savedStateHandle.get<String>(DestinasiDetail.itemIdArg)?.toLongOrNull()

    var statusUIDetail: StatusUIDetail by mutableStateOf(StatusUIDetail.Loading)
        private set

    init {
        getSatuSiswa()
    }

    fun getSatuSiswa() {
        viewModelScope.launch {
            statusUIDetail = StatusUIDetail.Loading
            statusUIDetail = try {
                val siswa = idSiswa?.let { repositorySiswa.getSatuSiswa(it) }
                if (siswa != null) StatusUIDetail.Success(siswa) else StatusUIDetail.Error
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                StatusUIDetail.Error
            }
        }
    }

    private var sedangMenghapus = false

    suspend fun hapusSatuSiswa(): Boolean {
        if (sedangMenghapus || idSiswa == null) return false
        sedangMenghapus = true
        return try {
            repositorySiswa.hapusSatuSiswa(idSiswa)
            true
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            false
        } finally {
            sedangMenghapus = false
        }
    }
}
