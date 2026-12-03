package cz.skola.meteodenik

import cz.skola.meteodenik.data.DuvodSelhani
import cz.skola.meteodenik.data.MeteoRepository
import cz.skola.meteodenik.data.VysledekSite
import cz.skola.meteodenik.data.nastaveni.JednotkaTeploty
import cz.skola.meteodenik.data.nastaveni.Nastaveni
import cz.skola.meteodenik.model.Mesto
import cz.skola.meteodenik.model.MestoSPocasim
import cz.skola.meteodenik.model.NalezeneMesto
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow

class FakeMeteoRepository : MeteoRepository {
    val mesta = MutableStateFlow<List<MestoSPocasim>>(emptyList())
    var chybaObnovy: DuvodSelhani? = null
    var pocetObnov = 0

    override fun sledujMesta(): Flow<List<MestoSPocasim>> = mesta
    override suspend fun obnovPocasi(vynutit: Boolean): DuvodSelhani? {
        pocetObnov++
        return chybaObnovy
    }
    override suspend fun pridejMesto(nalezene: NalezeneMesto) = Unit
    override suspend fun smazMesto(mesto: Mesto) = Unit
    override suspend fun najdiMesta(dotaz: String) =
        VysledekSite.Uspech(emptyList<NalezeneMesto>())
}

class FakeNastaveni : Nastaveni {
    override val jednotka = MutableStateFlow(JednotkaTeploty.CELSIUS)
    override val posledniMestoId = MutableStateFlow<Int?>(null)
    override suspend fun nastavJednotku(jednotka: JednotkaTeploty) { this.jednotka.value = jednotka }
    override suspend fun zapamatujMesto(id: Int) { posledniMestoId.value = id }
}