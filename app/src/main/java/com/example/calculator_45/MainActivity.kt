package com.example.calculator_45

import android.os.Bundle
import android.view.Display
import android.widget.Button
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat




class MainActivity : AppCompatActivity() {


    //ประกาศตัวแปร
    private  lateinit var display: TextView //แสดงผลลัพธ์ตัวแรก
    private var current = "" //ค่าที่กำลังพิมพ์อยู่
    private var operator = "" //เครื่องหมายที่เลือก เช่น +,-,*,/
    private var firstNumber = 0.0 //ตัวเลขแรก
    private var secoundNumber = 0.0 //ตัวเลขสอง
    private var result = 0.0//เก็บผลลัพธ์ในการคำนวณ
    private var isNewOperation = true //ใช้รีเซ็ตหน้าจอ เมื่อเริ่มการคำนวณใหม่


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        //เชื่อม textveiw เข้ากับ layout
        display = findViewById(R.id.textDisplay)

        //กลุ่มตัวเลข 0-9
        var numberButton = listOf(
            R.id.btn_num0,
            R.id.btn_num1,
            R.id.btn_num2,
            R.id.btn_num3,
            R.id.btn_num4,
            R.id.btn_num5,
            R.id.btn_num6,
            R.id.btn_num7,
            R.id.btn_num8,
            R.id.btn_num9,
        )
        //กำหนด event ให้ปุ่มตัวเลขทุกปุ่ม
        for(id in numberButton){
            findViewById<Button>(id).setOnClickListener {
                numberClicked((it as Button).text.toString())
            }
        }
        //เชื่อมโยงปุ่มคำนวณ
        findViewById<Button>(R.id.btn_Plus).setOnClickListener { operatorClicked("+") }
        findViewById<Button>(R.id.btn_minus).setOnClickListener { operatorClicked("-") }
        findViewById<Button>(R.id.btn_muti).setOnClickListener { operatorClicked("*") }
        findViewById<Button>(R.id.btnDiv).setOnClickListener { operatorClicked("/") }
        findViewById<Button>(R.id.btnMod).setOnClickListener { operatorClicked("%") }

        //เชื่อมโยงปุ่มพิเศษ = AC . +-
        findViewById<Button>(R.id.btn_equal).setOnClickListener { calculateResult() }
        findViewById<Button>(R.id.btnAc).setOnClickListener { clearAll() }
        findViewById<Button>(R.id.btn_dot).setOnClickListener { addDot() }
        findViewById<Button>(R.id.btnMP).setOnClickListener { toogleSign() }
        findViewById<Button>(R.id.btnDel).setOnClickListener { backspace() }




    }
    //เมื่อกดปุ่มตัวเลข
    private fun numberClicked(value: String){
        if (isNewOperation){
            display.text = ""
            isNewOperation = false
        }
        current += value
        display.text = current
    }

    private fun operatorClicked(op: String){
        if(current.isNotEmpty()){
            firstNumber = current.toDouble()
            operator = op
            current = ""
        }
    }

    private fun calculateResult(){
        if (current.isNotEmpty()){
            secoundNumber = current.toDouble()
            result = when (operator){
                "+" -> firstNumber + secoundNumber
                "-" -> firstNumber - secoundNumber
                "*" -> firstNumber * secoundNumber
                "%" -> if (secoundNumber != 0.0) firstNumber % secoundNumber else Double.NaN
                "/" -> if (secoundNumber != 0.0) firstNumber / secoundNumber else Double.NaN
                else -> 0.0
            }
            //ถ้าหารด้วย 0
            display.text = if (result.isNaN()) "Cannot divied by zero" else result.toString()
            current = result.toString()
            isNewOperation = true

        }
    }

    private fun clearAll(){
        current = ""
        operator = ""
        firstNumber = 0.0
        secoundNumber = 0.0
        result = 0.0
        isNewOperation = true
        display.text = "0"
    }

    private fun addDot(){
        if (isNewOperation){
            current = "0"
            isNewOperation = false
        }
        if(!current.contains(other = ".")){
            current += "."
            display.text = current
        }
    }

    private fun toogleSign(){
        if (current.isNotEmpty() && current != "0"){
            current = if (current.startsWith(prefix = "-")) {
                current.substring(startIndex = 1)
            } else{
                "-$current"
            }
            display.text = current
        }
    }

    private  fun backspace(){
        if (isNewOperation) return

        if (current.isNotEmpty()){
            current = current.dropLast(n = 1)
            if (current.isEmpty()){
                display.text = "0"
            }else{
                display.text = current
            }
        }
    }
}