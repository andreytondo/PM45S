package br.edu.utfpr.bmi

import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import br.edu.utfpr.bmi.databinding.ActivityMainBinding
import java.text.DecimalFormat

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private val calculator = BMICalculator()
    private val unitSystemResolver = UnitSystemResolver()
    private val numberFormat = DecimalFormat("#.##")

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.apply {
            btCalculate.setOnClickListener { calculateBmi() }
            btClear.setOnClickListener { clearInputs() }

            btCalculate.setOnLongClickListener {
                showToast(getString(R.string.calculate_long_click))
                false
            }

            btClear.setOnLongClickListener {
                showToast(getString(R.string.easter_egg))
                false
            }
        }
    }

    private fun clearInputs() = with(binding) {
        etWeight.text.clear()
        etHeight.text.clear()
        tvResult.text = getString(R.string.zeros)
        etWeight.requestFocus()
    }

    private fun calculateBmi() {
        val (peso, altura) = validateInputs() ?: return
        val imc = calculator.calculate(peso, altura, unitSystemResolver.resolve())
        showResult(imc)
    }

    private fun validateInputs(): Pair<Double, Double>? = with(binding) {
        val weight = etWeight.text.toString().toDoubleOrNull()
        val height = etHeight.text.toString().toDoubleOrNull()

        if (weight == null) {
            etWeight.error = getString(R.string.weight_error)
            return null
        }
        if (height == null) {
            etHeight.error = getString(R.string.height_error)
            return null
        }
        return weight to height
    }

    private fun showResult(value: Double) {
        binding.tvResult.text = numberFormat.format(value)
    }

    private fun showToast(message: String) {
        Toast.makeText(this, message, Toast.LENGTH_LONG).show()
    }
}
