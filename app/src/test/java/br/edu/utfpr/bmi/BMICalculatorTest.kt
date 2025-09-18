package br.edu.utfpr.bmi

import org.junit.Test

import org.junit.Assert.*

/**
 * Example local unit test, which will execute on the development machine (host).
 *
 * See [testing documentation](http://d.android.com/tools/testing).
 */
class BMICalculatorTest {
    private val calculator = BMICalculator()

    @Test
    fun calculate_in_metric_system() {
        assertTrue(
            "BMI was not calculated correctly in metric system",
            calculator.calculate(69.2, 1.7, UnitSystem.METRIC) in 23.93..23.94
        )
    }

    @Test
    fun calculate_in_imperial_system() {
        assertTrue(
            "BMI was not calculated correctly in imperial system",
            calculator.calculate(160.0, 70.0, UnitSystem.IMPERIAL) in 22.9..23.0
        )
    }
}