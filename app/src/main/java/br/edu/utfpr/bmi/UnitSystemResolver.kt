package br.edu.utfpr.bmi

import java.util.Locale

class UnitSystemResolver {
    fun resolve(): UnitSystem {
        val language = Locale.getDefault().language
        return when (language) {
            "en" -> UnitSystem.IMPERIAL
            else -> UnitSystem.METRIC
        }
    }
}