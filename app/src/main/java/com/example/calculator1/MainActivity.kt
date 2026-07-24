package com.example.calculator1



import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview




import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.*

import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import org.mariuszgromada.math.mxparser.Expression

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            CalculatorScreen()
        }
    }
}



@Preview(showBackground = true)
@Composable
fun CalculatorScreen() {

    var expression by remember { mutableStateOf("") }
    var result by remember { mutableStateOf("") }


    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.Black)
    ) {

        Column(
            modifier = Modifier
                .weight(1f)
                .padding(top = 100.dp, end = 40.dp)
        ) {

            Text(
                text = expression,
                style = TextStyle(
                    fontSize = 32.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color.White
                ),
                modifier = Modifier.fillMaxWidth(),
                textAlign = TextAlign.End,
                maxLines = 3
            )

            Spacer(modifier = Modifier.height(50.dp))

            Text(
                text = result,
                style = TextStyle(
                    fontSize = 50.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color.White
                ),
                modifier = Modifier.fillMaxWidth(),
                textAlign = TextAlign.End
            )
        }


        Column {

            // ROW 1
            Row {
                Button(
                    modifier = Modifier.weight(2f).padding(6.dp).height(65.dp),
                    onClick = {
                        expression = ""
                        result = ""
                    },
                    colors = ButtonDefaults.buttonColors(containerColor = Color(0xff077633))
                ) { Text("AC", color = Color.White, fontSize = 30.sp, fontWeight = FontWeight.Bold) }

                Button(
                    modifier = Modifier.weight(1f).padding(6.dp).height(65.dp),
                    onClick = {
                        if (expression.isNotEmpty()) {
                            expression = expression.dropLast(1)
                        }
                    },
                    colors = ButtonDefaults.buttonColors(containerColor = Color(0xff077633))
                ) { Text("⌫", color = Color.White, fontSize = 30.sp, fontWeight = FontWeight.Bold) }

                Button(
                    modifier = Modifier.weight(1f).padding(6.dp).height(65.dp),
                    onClick = { expression += "÷" },
                    colors = ButtonDefaults.buttonColors(containerColor = Color(0xff077633))
                ) { Text("÷", color = Color.White,fontSize = 30.sp, fontWeight = FontWeight.Bold) }
            }

            // ROW 2
            Row {
                Button(modifier = Modifier.weight(1f).padding(6.dp).height(65.dp),
                    onClick = { expression += "7" },   colors = ButtonDefaults.buttonColors(containerColor = Color.White)) { Text("7",fontSize = 30.sp, fontWeight = FontWeight.Bold,color=Color(0xff077633)) }

                Button(modifier = Modifier.weight(1f).padding(6.dp).height(65.dp),
                    onClick = { expression += "8" },  colors = ButtonDefaults.buttonColors(containerColor = Color.White)) { Text("8",fontSize = 30.sp, fontWeight = FontWeight.Bold,color=Color(0xff077633)) }

                Button(modifier = Modifier.weight(1f).padding(6.dp).height(65.dp),
                    onClick = { expression += "9" },  colors = ButtonDefaults.buttonColors(containerColor = Color.White)) { Text("9",fontSize = 30.sp, fontWeight = FontWeight.Bold,color=Color(0xff077633)) }

                Button(modifier = Modifier.weight(1f).padding(6.dp).height(65.dp),
                    onClick = { expression += "×" },
                    colors = ButtonDefaults.buttonColors(containerColor = Color(0xff077633))
                ) { Text("×", color = Color.White,fontSize = 30.sp, fontWeight = FontWeight.Bold) }
            }

            // ROW 3
            Row {
                Button(modifier = Modifier.weight(1f).padding(6.dp).height(65.dp),
                    onClick = { expression += "4" },  colors = ButtonDefaults.buttonColors(containerColor = Color.White)) { Text("4",fontSize = 30.sp, fontWeight = FontWeight.Bold,color=Color(0xff077633)) }

                Button(modifier = Modifier.weight(1f).padding(6.dp).height(65.dp),
                    onClick = { expression += "5" },  colors = ButtonDefaults.buttonColors(containerColor = Color.White)) { Text("5",fontSize = 30.sp, fontWeight = FontWeight.Bold,color=Color(0xff077633)) }

                Button(modifier = Modifier.weight(1f).padding(6.dp).height(65.dp),
                    onClick = { expression += "6" },  colors = ButtonDefaults.buttonColors(containerColor = Color.White)) { Text("6",fontSize = 30.sp, fontWeight = FontWeight.Bold,color=Color(0xff077633)) }

                Button(modifier = Modifier.weight(1f).padding(6.dp).height(65.dp),
                    onClick = { expression += "+" },
                    colors = ButtonDefaults.buttonColors(containerColor =Color(0xff077633))
                ) { Text("+", color = Color.White,fontSize = 30.sp, fontWeight = FontWeight.Bold) }
            }

            // ROW 4
            Row {
                Button(modifier = Modifier.weight(1f).padding(6.dp).height(65.dp),
                    onClick = { expression += "1" },  colors = ButtonDefaults.buttonColors(containerColor = Color.White)) { Text("1",fontSize = 30.sp, fontWeight = FontWeight.Bold,color=Color(0xff077633)) }

                Button(modifier = Modifier.weight(1f).padding(6.dp).height(65.dp),
                    onClick = { expression += "2" },  colors = ButtonDefaults.buttonColors(containerColor = Color.White)) { Text("2",fontSize = 30.sp, fontWeight = FontWeight.Bold,color=Color(0xff077633)) }

                Button(modifier = Modifier.weight(1f).padding(6.dp).height(65.dp),
                    onClick = { expression += "3" },  colors = ButtonDefaults.buttonColors(containerColor = Color.White)) { Text("3",fontSize = 30.sp, fontWeight = FontWeight.Bold,color=Color(0xff077633)) }

                Button(modifier = Modifier.weight(1f).padding(6.dp).height(65.dp),
                    onClick = { expression += "-" },
                    colors = ButtonDefaults.buttonColors(containerColor = Color(0xff077633))
                ) { Text("-", color = Color.White,fontSize = 30.sp, fontWeight = FontWeight.Bold) }
            }

            // ROW 5
            Row{
                Button(modifier = Modifier.weight(2f).padding(6.dp).height(65.dp),
                    onClick = { expression += "0" },  colors = ButtonDefaults.buttonColors(containerColor = Color.White)) { Text("0",fontSize = 30.sp, fontWeight = FontWeight.Bold,color=Color(0xff077633)) }

                Button(
                    modifier = Modifier
                        .weight(1f)
                        .padding(6.dp)
                        .height(65.dp),

                    onClick = {
                        val currentNumber = expression
                            .split("+", "-", "*", "/")
                            .last()

                        if (!currentNumber.contains(".")) {
                            expression += "."
                        }
                    },

                    colors = ButtonDefaults.buttonColors(containerColor = Color.White)
                ) {
                    Text(
                        ".",
                        fontSize = 30.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color(0xff077633)
                    )
                }

                Button(
                    modifier = Modifier.weight(1f).padding(6.dp).height(65.dp),
                    onClick = {
                        if (expression.isNotEmpty()) {
                            result = solveExpression(expression)
                        }
                    },
                    colors = ButtonDefaults.buttonColors(containerColor = Color(0xff077633))
                ) {
                    Text("=", color = Color.White,fontSize = 30.sp, fontWeight = FontWeight.Bold)
                }
            }

            Spacer(modifier = Modifier.height(25.dp))
        }
    }
}


fun solveExpression(expression: String): String {

    val result = Expression(
        expression
            .replace("÷", "/")
            .replace("×", "*")
    ).calculate()

    if (result.isNaN()) return "Error"

    val numberStr = result.toString()

    return if (numberStr.contains("E")) {
        val parts = numberStr.split("E")
        val base = parts[0].toDouble()
        val exponent = parts[1].toInt()

        val fullNumber = (base * Math.pow(10.0, exponent.toDouble())).toLong().toString()

        if (fullNumber.length <= 12) {
            fullNumber
        } else {
            val formattedBase = String.format("%.6f", base).trimEnd('0').trimEnd('.')
            "$formattedBase × 10^$exponent"
        }

    } else {
        val clean = numberStr.replace(".0", "")

        if (clean.length <= 12) {
            clean
        } else {
            val num = clean.toDouble()
            val exponent = Math.floor(Math.log10(num)).toInt()
            val base = num / Math.pow(10.0, exponent.toDouble())

            val formattedBase = String.format("%.6f", base).trimEnd('0').trimEnd('.')
            "$formattedBase × 10^$exponent"
        }
    }
}
fun getCurrentNumber(expression: String): String {
    return expression.split("+", "-", "*", "/").last()
}
fun formatSmart(value: Double): String {

    val plain = java.math.BigDecimal(value.toString())
        .stripTrailingZeros()
        .toPlainString()

    // Remove minus sign & decimal for digit count
    val digitCount = plain.replace("-", "").replace(".", "").length

    return if (digitCount <= 12) {
        plain
    } else {
        val sci = String.format("%.6E", value)
        val parts = sci.split("E")

        val base = parts[0].replace(".0", "")
        val exponent = parts[1].toInt()

        "$base × 10^$exponent"
    }
}


