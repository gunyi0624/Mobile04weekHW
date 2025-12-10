package com.example.hw_01

import android.os.Bundle
import android.view.View
import android.widget.*
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {

    // 뷰 선언
    private lateinit var switchAgree: Switch
    private lateinit var textView2: TextView
    private lateinit var rGroup1: RadioGroup
    private lateinit var imgAnd: ImageView
    private lateinit var btnReset: Button
    private lateinit var btnExit: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        // 뷰 바인딩
        switchAgree = findViewById(R.id.switchAgree)
        textView2 = findViewById(R.id.textView2)
        rGroup1 = findViewById(R.id.rGroup1)
        imgAnd = findViewById(R.id.imgAnd)
        btnReset = findViewById(R.id.btnReset)
        btnExit = findViewById(R.id.btnExit)

        // 초기 숨김
        setElementsVisible(false)

        // 스위치 ON/OFF 시 화면 표시/숨김
        switchAgree.setOnCheckedChangeListener { _, isChecked ->
            if (isChecked) {
                setElementsVisible(true)
            } else {
                resetAll()
                switchAgree.isChecked = false
            }
        }

        // 라디오버튼 선택 시 즉시 이미지 표시
        rGroup1.setOnCheckedChangeListener { _, checkedId ->
            when (checkedId) {
                R.id.rdoOreo -> imgAnd.setImageResource(R.drawable.oreo)
                R.id.rdoPie -> imgAnd.setImageResource(R.drawable.pie)
                R.id.rdoQ -> imgAnd.setImageResource(R.drawable.q10)
            }
            imgAnd.visibility = View.VISIBLE
        }

        // 처음으로
        btnReset.setOnClickListener {
            resetAll()
            switchAgree.isChecked = false
        }

        // 종료
        btnExit.setOnClickListener {
            finishAffinity()  // 완전 종료
        }
    }

    // 요소 보였다/숨기기
    private fun setElementsVisible(isVisible: Boolean) {
        val v = if (isVisible) View.VISIBLE else View.INVISIBLE
        textView2.visibility = v
        rGroup1.visibility = v
        imgAnd.visibility = v
        btnReset.visibility = v
        btnExit.visibility = v
    }

    // 초기화
    private fun resetAll() {
        rGroup1.clearCheck()
        imgAnd.setImageDrawable(null)
        setElementsVisible(false)
    }
}
