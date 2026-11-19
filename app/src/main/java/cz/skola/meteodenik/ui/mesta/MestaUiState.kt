package cz.skola.meteodenik.ui.mesta

import cz.skola.meteodenik.model.Mesto

data class MestaUiState(
    val mesta: List<Mesto> = emptyList(),
    val vybraneMestoId: Int? = null,
    val nacitaSe: Boolean = false,
    val chyba: Int? = null            // identifikátor stringového zdroje, ne hotový text
)
