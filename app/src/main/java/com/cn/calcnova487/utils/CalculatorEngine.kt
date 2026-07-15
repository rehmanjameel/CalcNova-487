package com.cn.calcnova487.utils


import java.util.Stack

object CalculatorEngine {

    /**
     * Evaluate complete expression
     */
    fun evaluate(expression: String): String {

        val exp = expression
            .replace("×", "*")
            .replace("÷", "/")
            .replace(" ", "")

        val result = evaluateExpression(exp)

        return formatResult(result)
    }

    /**
     * Main evaluation
     */
    private fun evaluateExpression(exp: String): Double {

        val values = Stack<Double>()

        val operators = Stack<Char>()

        var i = 0

        while (i < exp.length) {

            val ch = exp[i]

            // Ignore spaces
            if (ch == ' ') {
                i++
                continue
            }

            // Number
            if (ch.isDigit() || ch == '.') {

                val number = StringBuilder()

                while (i < exp.length &&
                    (exp[i].isDigit() || exp[i] == '.')) {

                    number.append(exp[i])

                    i++
                }

                values.push(number.toString().toDouble())

                continue
            }

            // Negative number
            if (ch == '-' &&
                (i == 0 || exp[i - 1] == '+' ||
                        exp[i - 1] == '-' ||
                        exp[i - 1] == '*' ||
                        exp[i - 1] == '/')) {

                val number = StringBuilder("-")

                i++

                while (i < exp.length &&
                    (exp[i].isDigit() || exp[i] == '.')) {

                    number.append(exp[i])

                    i++
                }

                values.push(number.toString().toDouble())

                continue
            }

            // Operator
            while (operators.isNotEmpty()
                && hasPrecedence(ch, operators.peek())) {

                val b = values.pop()

                val a = values.pop()

                val op = operators.pop()

                values.push(applyOperator(a, b, op))
            }

            operators.push(ch)

            i++
        }

        while (operators.isNotEmpty()) {

            val b = values.pop()

            val a = values.pop()

            val op = operators.pop()

            values.push(applyOperator(a, b, op))
        }

        return values.pop()
    }

    /**
     * Operator precedence
     */
    private fun hasPrecedence(
        current: Char,
        previous: Char
    ): Boolean {

        if ((current == '*' || current == '/') &&
            (previous == '+' || previous == '-')) {

            return false
        }

        return true
    }

    /**
     * Apply operator
     */
    private fun applyOperator(
        a: Double,
        b: Double,
        operator: Char
    ): Double {

        return when (operator) {

            '+' -> a + b

            '-' -> a - b

            '*' -> a * b

            '/' -> {

                if (b == 0.0)
                    throw ArithmeticException("Division by zero")

                a / b
            }

            else -> throw IllegalArgumentException("Invalid operator")
        }
    }

    /**
     * Remove .0
     */
    private fun formatResult(result: Double): String {

        return if (result % 1 == 0.0) {

            result.toLong().toString()

        } else {

            result.toString()
        }
    }

}