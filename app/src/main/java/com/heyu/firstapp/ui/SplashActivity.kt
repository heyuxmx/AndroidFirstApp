package com.heyu.firstapp.ui

import android.content.Intent
import android.os.Bundle
import android.os.CountDownTimer
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.heyu.firstapp.R

class SplashActivity : AppCompatActivity() {
    //初始化countDownTimer
    private lateinit var countDownTimer: CountDownTimer
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_splash)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        countDown()
    }

    private fun countDown() {
        //设置1.5s的倒计时，倒计时结束跳转到登录界面
        countDownTimer=object :CountDownTimer(1500,500){
            override fun onTick(p0: Long) {
            }
            override fun onFinish() {
                val sp=getSharedPreferences("login", MODE_PRIVATE)
                val isLogin=sp.getBoolean("is_login",false)
                if (isLogin)
                    //跳转至首页
                    startActivity(Intent(this@SplashActivity, MainActivity::class.java))
                else{
                    //跳转到登录页面
                startActivity(Intent(this@SplashActivity, LoginActivity::class.java))
                finish()}
            }
        }.start()
    }
}