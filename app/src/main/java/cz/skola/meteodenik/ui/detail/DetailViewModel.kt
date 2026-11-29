package cz.skola.meteodenik.ui.detail

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.navigation.toRoute
import cz.skola.meteodenik.data.MestaZdroj
import cz.skola.meteodenik.data.MeteoRepository
import cz.skola.meteodenik.data.Repozitare
import cz.skola.meteodenik.data.VysledekSite
import cz.skola.meteodenik.model.Mesto
import cz.skola.meteodenik.model.MeteoZaznam
import cz.skola.meteodenik.navigace.Detail
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

data class DetailUiState(
    val mesto: Mesto? = null,
    val pocasi: MeteoZaznam? = null
)

class DetailViewModel(
    savedStateHandle: SavedStateHandle
) : ViewModel() {
    private val argumenty: Detail = savedStateHandle.toRoute()
    private val repository: MeteoRepository = Repozitare.meteo
    private val _uiState = MutableStateFlow(
        DetailUiState(mesto = MestaZdroj.podleId(argumenty.mestoId))
    )
    val uiState: StateFlow<DetailUiState> = _uiState.asStateFlow()

    init {
        val mesto = _uiState.value.mesto
        if (mesto != null) {
            viewModelScope.launch {
                val vysledek = repository.aktualniPocasi(mesto)
                if (vysledek is VysledekSite.Uspech) {
                    _uiState.update { it.copy(pocasi = vysledek.data) }
                }
            }
        }
    }
}