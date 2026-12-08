package com.filemanager.pro

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun CalculatorScreen(onUnlock: () -> Unit) {
    var display by remember { mutableStateOf("0") }
    var expression by remember { mutableStateOf("") }
    val secretPin = "3466+2666=6132"

    fun checkPin() {
        if (expression == secretPin) {
            onUnlock()
            expression = ""
            display = "0"
        } else {
            display = "Error"
            expression = ""
        }
    }

    fun buttonClick(value: String) {
        when (value) {
            "C" -> { display = "0"; expression = "" }
            "=" -> {
                expression += "="
                checkPin()
                try {
                    val result = evaluateExpression(expression.replace("=", ""))
                    display = result.toString()
                } catch (e: Exception) {
                    display = "Error"
                }
            }
            else -> {
                expression += value
                display = expression
            }
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFF1C1C1E))
            .padding(16.dp),
        verticalArrangement = Arrangement.Bottom
    ) {
        Text(
            text = display,
            color = Color.White,
            fontSize = 48.sp,
            fontWeight = FontWeight.Light,
            modifier = Modifier
                .fillMaxWidth()
                .padding(end = 16.dp, bottom = 16.dp),
            maxLines = 1
        )

        val buttons = listOf(
            listOf("C", "+/-", "%", "÷"),
            listOf("7", "8", "9", "×"),
            listOf("4", "5", "6", "-"),
            listOf("1", "2", "3", "+"),
            listOf("0", ".", "=")
        )

        buttons.forEach { row ->
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                row.forEach { btn ->
                    val isWide = btn == "0"
                    val bgColor = when (btn) {
                        "C", "+/-", "%" -> Color(0xFF636366)
                        "÷", "×", "-", "+", "=" -> Color(0xFFFF9F0A)
                        else -> Color(0xFF2C2C2E)
                    }
                    Button(
                        onClick = {
                            when (btn) {
                                "÷" -> buttonClick("/")
                                "×" -> buttonClick("*")
                                else -> buttonClick(btn)
                            }
                        },
                        modifier = Modifier
                            .weight(if (isWide) 2f else 1f)
                            .aspectRatio(if (isWide) 2.2f else 1f),
                        shape = CircleShape,
                        colors = ButtonDefaults.buttonColors(containerColor = bgColor)
                    ) {
                        Text(
                            text = btn,
                            fontSize = 24.sp,
                            color = Color.White,
                            fontWeight = FontWeight.Medium
                        )
                    }
                }
            }
            Spacer(modifier = Modifier.height(12.dp))
        }
    }
}

fun evaluateExpression(expr: String): Double {
    return try {
        val cleanExpr = expr.replace("÷", "/").replace("×", "*")
        object : Any() {
            var pos = -1
            var ch = 0
            fun nextChar() { ch = if (++pos < cleanExpr.length) cleanExpr[pos].code else -1 }
            fun eat(charToEat: Int): Boolean {
                while (ch == ' '.code) nextChar()
                if (ch == charToEat) { nextChar(); return true }
                return false
            }
            fun parse(): Double { nextChar(); val x = parseExpression(); return x }
            fun parseExpression(): Double {
                var x = parseTerm()
                while (true) {
                    when { eat('+'.code) -> x += parseTerm(); eat('-'.code) -> x -= parseTerm(); else -> return x }
                }
            }
            fun parseTerm(): Double {
                var x = parseFactor()
                while (true) {
                    when { eat('*'.code) -> x *= parseFactor(); eat('/'.code) -> x /= parseFactor(); else -> return x }
                }
            }
            fun parseFactor(): Double {
                if (eat('+'.code)) return parseFactor()
                if (eat('-'.code)) return -parseFactor()
                var x: Double
                val startPos = pos
                if (eat('('.code)) { x = parseExpression(); eat(')'.code) }
                else {
                    while (ch >= '0'.code && ch <= '9'.code || ch == '.'.code) nextChar()
                    x = cleanExpr.substring(startPos, pos).toDouble()
                }
                return x
            }
        }.parse()
    } catch (e: Exception) { 0.0 }
}
