package com.cn.calcnova487.fragments

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.lifecycle.ViewModelProvider
import com.cn.calcnova487.R
import com.cn.calcnova487.database.HistoryEntity
import com.cn.calcnova487.databinding.FragmentCalculatorBinding
import com.cn.calcnova487.utils.CalculatorEngine
import com.cn.calcnova487.utils.ThemeManager
import com.cn.calcnova487.viewmodel.HistoryViewModel
import com.google.android.material.dialog.MaterialAlertDialogBuilder

class CalculatorFragment : Fragment() {

    private var _binding: FragmentCalculatorBinding? = null
    private val binding get() = _binding!!

    // Stores the complete mathematical expression
    private var expression = StringBuilder()

    // Prevents adding two operators together
    private var lastInputOperator = false

    // Prevents adding multiple decimal points
    private var lastInputDecimal = false

    // True after "=" is pressed
    private var isResultDisplayed = false

    private lateinit var historyViewModel: HistoryViewModel

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        // Inflate the layout for this fragment
        _binding = FragmentCalculatorBinding.inflate(inflater, container, false)

        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        historyViewModel = ViewModelProvider(this)[HistoryViewModel::class.java]

        updateThemeIcon()
        initializeCalculator()
    }

    /**
     * Initialize calculator
     */
    private fun initializeCalculator() {

        setupNumberButtons()

        setupOperatorButtons()

        setupOtherButtons()
    }

    /**
     * Theme selection dialog
     */
    private fun showThemeDialog() {

        val themes = arrayOf(
            "Light",
            "Dark",
            "System Default"
        )

        val checkedItem = when (
            ThemeManager.getCurrentTheme(requireContext())
        ) {

            ThemeManager.LIGHT -> 0

            ThemeManager.DARK -> 1

            else -> 2
        }

        MaterialAlertDialogBuilder(requireContext())
            .setTitle("Choose Theme")
            .setSingleChoiceItems(
                themes,
                checkedItem
            ) { dialog, which ->

                when (which) {

                    0 -> {

                        ThemeManager.setTheme(
                            requireContext(),
                            ThemeManager.LIGHT
                        )
                    }

                    1 -> {

                        ThemeManager.setTheme(
                            requireContext(),
                            ThemeManager.DARK
                        )
                    }

                    2 -> {

                        ThemeManager.setTheme(
                            requireContext(),
                            ThemeManager.SYSTEM
                        )
                    }

                }

                dialog.dismiss()

                requireActivity().recreate()

            }

            .setNegativeButton("Cancel", null)

            .show()

    }

    /**
     * Update theme icon
     */
    private fun updateThemeIcon() {

        when (ThemeManager.getCurrentTheme(requireContext())) {

            ThemeManager.LIGHT -> {

                binding.btnTheme.setImageResource(R.drawable.outline_light_mode_24)

            }

            ThemeManager.DARK -> {

                binding.btnTheme.setImageResource(R.drawable.outline_dark_mode_24)

            }

            ThemeManager.SYSTEM -> {

                binding.btnTheme.setImageResource(R.drawable.default_themes)

            }

        }

    }

    /**
     * Number buttons
     */
    private fun setupNumberButtons() {

        binding.btnZero.setOnClickListener { appendNumber("0") }

        binding.btn1.setOnClickListener { appendNumber("1") }

        binding.btn2.setOnClickListener { appendNumber("2") }

        binding.btn3.setOnClickListener { appendNumber("3") }

        binding.btn4.setOnClickListener { appendNumber("4") }

        binding.btn5.setOnClickListener { appendNumber("5") }

        binding.btn6.setOnClickListener { appendNumber("6") }

        binding.btn7.setOnClickListener { appendNumber("7") }

        binding.btn8.setOnClickListener { appendNumber("8") }

        binding.btn9.setOnClickListener { appendNumber("9") }

    }

    /**
     * Operator buttons
     */
    private fun setupOperatorButtons() {

        binding.btnPlus.setOnClickListener {

            appendOperator("+")
        }

        binding.btnMinus.setOnClickListener {

            appendOperator("-")
        }

        binding.btnMultiply.setOnClickListener {

            appendOperator("×")
        }

        binding.btnDivide.setOnClickListener {

            appendOperator("÷")
        }

    }

    /**
     * Other buttons
     * (Implementation will be completed in Part 2)
     */
    private fun setupOtherButtons() {

        binding.btnAC.setOnClickListener {

            clearCalculator()
        }

        binding.btnBackspace.setOnClickListener {

            deleteLastCharacter()
        }

        binding.btnDot.setOnClickListener {

            appendDecimal()
        }

        binding.btnPercent.setOnClickListener {

            calculatePercentage()
        }

        binding.btnPlusMinus.setOnClickListener {

            togglePositiveNegative()
        }

        binding.btnEqual.setOnClickListener {

            calculateResult()
        }

        binding.btnTheme.setOnClickListener {
            showThemeDialog()
        }
    }

    /**
     * Add a number to the expression
     */
    private fun appendNumber(number: String) {

        if (isResultDisplayed) {

            expression.clear()

            binding.txtResult.text = "0"

            isResultDisplayed = false
        }

        expression.append(number)

        lastInputOperator = false

        updateExpression()
    }

    /**
     * Add operator (+ - × ÷)
     */
    private fun appendOperator(operator: String) {

        if (expression.isEmpty())
            return

        if (lastInputOperator)
            return

        expression.append(operator)

        lastInputOperator = true

        lastInputDecimal = false

        isResultDisplayed = false

        updateExpression()
    }

    /**
     * Update expression TextView
     */
    private fun updateExpression() {

        binding.txtExpression.text = expression.toString()

    }

    /**
     * Update result TextView
     */
    private fun updateResult(result: String) {

        binding.txtResult.text = result

    }

    /**
     * Clear everything
     */
    private fun clearCalculator() {

        expression.clear()

        binding.txtExpression.text = ""

        binding.txtResult.text = "0"

        lastInputOperator = false

        lastInputDecimal = false

        isResultDisplayed = false
    }

    /**
     * Delete last character
     */
    private fun deleteLastCharacter() {

        if (expression.isEmpty())
            return

        expression.deleteCharAt(expression.length - 1)

        if (expression.isEmpty()) {

            binding.txtExpression.text = ""

            binding.txtResult.text = "0"

            lastInputOperator = false
            lastInputDecimal = false

            return
        }

        updateExpression()
    }

    /**
     * Add decimal point
     */
    private fun appendDecimal() {

        if (lastInputDecimal)
            return

        if (expression.isEmpty()) {

            expression.append("0.")
        } else {

            expression.append(".")
        }

        lastInputDecimal = true

        lastInputOperator = false

        updateExpression()
    }

    /**
     * Toggle positive / negative
     */
    private fun togglePositiveNegative() {

        if (expression.isEmpty())
            return

        if (expression.startsWith("-")) {

            expression.deleteCharAt(0)

        } else {

            expression.insert(0, "-")
        }

        updateExpression()
    }

    /**
     * Convert current value to percentage
     */
    private fun calculatePercentage() {

        if (expression.isEmpty())
            return

        try {

            val value = expression.toString().toDouble()

            val result = value / 100

            expression.clear()

            expression.append(formatResult(result))

            updateExpression()

            updateResult(formatResult(result))

            isResultDisplayed = true

        } catch (e: Exception) {

            updateResult("Error")
        }
    }

    /**
     * Calculate expression
     */
    private fun calculateResult() {

        if (expression.isEmpty())
            return

        try {

            val exp = expression.toString()

            val result = CalculatorEngine.evaluate(exp)

            binding.txtResult.text = result

            expression.clear()

            expression.append(result)

            binding.txtExpression.text = result

            isResultDisplayed = true

            historyViewModel.insert(

                HistoryEntity(

                    expression = exp,

                    result = result
                )
            )

        } catch (e: Exception) {

            binding.txtResult.text = "Error"
        }
    }

    /**
     * Format decimal values
     */
    private fun formatResult(value: Double): String {

        return if (value % 1 == 0.0) {

            value.toLong().toString()

        } else {

            value.toString()
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()

        _binding = null
    }


}