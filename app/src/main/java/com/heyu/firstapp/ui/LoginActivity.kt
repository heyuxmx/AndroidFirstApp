package com.heyu.firstapp.ui

import android.content.Intent
import android.graphics.Typeface
import android.os.Bundle
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.edit
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.core.widget.addTextChangedListener
import com.heyu.firstapp.R
import com.heyu.firstapp.databinding.ActivityLoginBinding
import com.heyu.firstapp.databinding.ActivityReigsterBinding
import com.heyu.firstapp.db.DataBaseHelper
import es.dmoral.toasty.Toasty

class LoginActivity : AppCompatActivity() {
    private lateinit var binding: ActivityLoginBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityLoginBinding.inflate(layoutInflater)
        setContentView(binding.root)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        //监听输入框变化
        setupListeners()
        //自定义字体
//        val customfont= Typeface.createFromAsset(assets, "fonts/DouyinSansBold.ttf")
//        binding.welcomelogin.typeface=customfont
        //按钮点击事件
        binding.loginbutton.setOnClickListener {
            login()
        }
        //跳转到注册界面
        binding.jumpToRegister.setOnClickListener {
            finish()
            startActivity(Intent(this, RegisterActivity::class.java))
        }
    }

    private fun login() {
        val name = binding.usernameinput.text.toString()
        val password = binding.passwordinput.text.toString()



        when{
            //用户名不能为空
            name.isEmpty() -> {
                binding.usernameinput.error = "用户名不能为空"
            }
            //密码不能为空
            password.isEmpty() -> {
                binding.passwordinput.error = "密码不能为空"
            }
            //密码长度必须在6-12位之间
            password.length < 6 || password.length > 12 -> {
                binding.passwordinput.error = "密码长度必须在6-12位之间"
            }
            //如果用户已存在，则提示登录成功
            //如果用户不存在，则提示用户不存在
            else -> {
                val dbHelper = DataBaseHelper(this)
                if(dbHelper.login(name,password)){
                    //登录成功，缓存登录状态
                    val sp=getSharedPreferences("login", MODE_PRIVATE)
                    sp.edit {
                        putBoolean("is_login",true)
                    }
                    Toast.makeText(this, "登录成功!", Toast.LENGTH_SHORT).show()
                    finish()
                    startActivity(Intent(this, MainActivity::class.java))
                }
                else
                Toast.makeText(this, "用户不存在!", Toast.LENGTH_SHORT).show()
            }
        }
    }


    private fun setupListeners() {
        //登录界面输入框发生变化时显示变化，清除error
        binding.usernameinput.addTextChangedListener{
            if (!it.isNullOrEmpty()&& binding.usernameinput.error != null) {
                binding.usernameinput.error = null
            }
        }
        binding.passwordinput.addTextChangedListener{
            if (!it.isNullOrEmpty()&& binding.passwordinput.error != null) {
                binding.passwordinput.error = null
            }
        }
    }
}