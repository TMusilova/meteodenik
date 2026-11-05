package cz.skola.meteodenik.cv4.prehled

fun Double.jakoCelsia(): String = "$this C"

data class MestoJ(val nazev: String, val teplota: Double) {
    fun popis(): String {
        return "$nazev: ${teplota.jakoCelsia()}"
    }
}

sealed interface Stav {
    data object Nacitani: Stav
    data object Chyba: Stav
    data object Prazdno: Stav
    data class Hotovo(val mesta: List<MestoJ>): Stav
}

class Prehled (private val mesta: List<MestoJ> ){
    private val stav: Stav
        get() = when {
            mesta.isEmpty() -> Stav.Prazdno
            else -> Stav.Hotovo(mesta)
        }

    fun textStavu(): String = when (stav) {
        Stav.Nacitani -> "Načítám…"
        is Stav.Chyba -> "Chyba"
        is Stav.Prazdno -> "Nic tu není"
        is Stav.Hotovo -> "Měst: ${mesta.size}"
    }

    fun nejteplejsi(): MestoJ? {
        return mesta.maxByOrNull { it.teplota }
    }

    fun vypis() {
        for (m in mesta) {
            println(m.popis())
        }
        println(textStavu())
        val nej = nejteplejsi()
        if (nej != null) {
            println("Nejtepleji: ${nej.nazev} (${nej.teplota.jakoCelsia()})")
        }
    }
}

fun main() {
    val p = Prehled(
        listOf(
            MestoJ("Zlín", 21.4),
            MestoJ("Brno", 23.0),
            MestoJ("Otrokovice", 20.9)
        )
    ).vypis()
}

// 77 -> 56 radku