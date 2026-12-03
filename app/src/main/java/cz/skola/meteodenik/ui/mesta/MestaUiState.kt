package cz.skola.meteodenik.ui.mesta

import cz.skola.meteodenik.data.DuvodSelhani
import cz.skola.meteodenik.data.nastaveni.JednotkaTeploty
import cz.skola.meteodenik.model.MestoSPocasim

data class MestaUiState(
    val mesta: List<MestoSPocasim> = emptyList(),
    val jednotka: JednotkaTeploty = JednotkaTeploty.CELSIUS,
    val nacitaSe: Boolean = false,
    val chyba: DuvodSelhani? = null
)