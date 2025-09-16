package com.heyu.firstapp.demo

import android.os.Bundle
import android.view.View
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.heyu.firstapp.R

class ButtonActivity : AppCompatActivity() , View.OnClickListener{
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_button)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        val button2=findViewById<View>(R.id.bot2)
        button2.setOnClickListener {//bot2的触发方式
            Toast.makeText(this,"你是猪", Toast.LENGTH_LONG).show()
        }
        val button3=findViewById<View>(R.id.bot3)
        val button4=findViewById<View>(R.id.bot4)
        val button5=findViewById<View>(R.id.bot5)
        val button6=findViewById<View>(R.id.bot6)
        val button7=findViewById<View>(R.id.bot7)
        button3.setOnClickListener(this)//bot3的触发方式
        button4.setOnClickListener(this)//bot4的触发方式
        button5.setOnClickListener(this)
        button6.setOnClickListener(this)
        button7.setOnClickListener(this)
    }

    fun click1(view: View) {//bot1的触发方式
        Toast.makeText(this,"你是猪", Toast.LENGTH_SHORT).show()
    }
    override fun onClick(v: View) {
        when(v.id){
            R.id.bot3->{
                Toast.makeText(this,"你是猪", Toast.LENGTH_SHORT).show()
            }
            R.id.bot4->{
                Toast.makeText(this,"你是猪", Toast.LENGTH_SHORT).show()
            }
            R.id.bot5->{
                Toast.makeText(this,"你是猪", Toast.LENGTH_SHORT).show()
            }
            R.id.bot6->{
                Toast.makeText(this,"你是猪", Toast.LENGTH_SHORT).show()
            }
            R.id.bot7->{
                Toast.makeText(this,"你是猪", Toast.LENGTH_SHORT).show()
            }
        }
    }

}