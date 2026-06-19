package com.example.mathmate

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.EditText


class MainActivity : AppCompatActivity() {


    private lateinit var display: EditText

    private var firstNumber = ""
    private var operator = ""


    override fun onCreate(savedInstanceState: Bundle?) {

        super.onCreate(savedInstanceState)

        setContentView(R.layout.activity_main)

        display = findViewById(R.id.display)

    }


    fun clickNumber(view: View) {

        val button = view as Button

        display.append(button.text)

    }


    fun clickOperator(view: View) {

        val button = view as Button

        firstNumber = display.text.toString()

        operator = button.text.toString()

        display.append(operator)

    }


    fun calculate(view: View) {


        val expression = display.text.toString()


        if(firstNumber.isEmpty() || operator.isEmpty())
            return


        val secondNumber =
            expression.substringAfter(operator)


        val result = when(operator) {


            "+" ->
                firstNumber.toDouble() + secondNumber.toDouble()


            "-" ->
                firstNumber.toDouble() - secondNumber.toDouble()


            "*" ->
                firstNumber.toDouble() * secondNumber.toDouble()


            "/" ->
                firstNumber.toDouble() / secondNumber.toDouble()


            else -> 0

        }


        display.setText(result.toString())


    }



    fun clear(view: View) {


        display.text.clear()

        firstNumber = ""

        operator = ""

    }

}