package br.edu.utfpr.bmi

import kotlin.math.pow
import kotlin.math.round

class BMICalculator {
    fun calculate(weight: Double, height: Double, unit: UnitSystem): Double {
        val bmi = when (unit) {
            UnitSystem.IMPERIAL -> 703 * (weight / height.pow(2))
            UnitSystem.METRIC -> weight / height.pow(2)
        }
        return bmi.round(2)  // round to 1 decimal place
    }


    fun Double.round(decimals: Int): Double {
        val factor = 10.0.pow(decimals)
        return round(this * factor) / factor
    }
}
