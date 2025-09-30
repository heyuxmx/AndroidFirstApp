package com.heyu.firstapp.ui

import android.content.Intent
import android.graphics.Typeface
import android.os.Bundle
import android.view.View
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.core.widget.addTextChangedListener
import com.heyu.firstapp.R
import com.heyu.firstapp.databinding.ActivityReigsterBinding
import com.heyu.firstapp.db.DataBaseHelper
import es.dmoral.toasty.Toasty

//本Activity用来配置注册页面
class RegisterActivity : AppCompatActivity() {
    private lateinit var binding: ActivityReigsterBinding
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding= ActivityReigsterBinding.inflate(layoutInflater)
//        val customFont= Typeface.createFromAsset(assets,"fonts/DouyinSansBold.ttf")
//        binding.userregister.typeface=customFont
        setContentView(binding.root)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        //监听输入框变化
        setupListener()
        //注册按钮点击事件
        binding.registerbtn.setOnClickListener {
            register()
        }
        binding.jumptologin.setOnClickListener {
            finish()
            startActivity(Intent(this, LoginActivity::class.java))
        }

    }

    private fun setupListener() {
        //输入框变化后验证错误信息
        binding.usernameinput.addTextChangedListener {
            if (!it.isNullOrEmpty()&&binding.usernamelayout.error!=null){
                binding.usernamelayout.error=null
            }
        }
        binding.passwordinput.addTextChangedListener{
            if (!it.isNullOrEmpty()&&binding.passwordlayout.error!=null){
                binding.passwordlayout.error=null
            }
        }
        binding.repasswordinput.addTextChangedListener{
            if (!it.isNullOrEmpty()&&binding.repasswordlayout.error!=null){
                binding.repasswordlayout.error=null
            }
        }
    }

    private fun register() {
        //1.获取输入框内容
        val username=binding.usernameinput.text.toString()
        val password=binding.passwordinput.text.toString()
        val repassword=binding.repasswordinput.text.toString()

        when{
            //2.非空校验
            username.isEmpty()->{
                binding.usernamelayout.error="用户名不能为空"
            }
            password.isEmpty()->{
                binding.passwordlayout.error="密码不能为空"
            }
            repassword.isEmpty()->{
                binding.repasswordlayout.error="请再次输入密码"
            }
            //3.密码必须在6-12位之间
            password.length<6||password.length>12->{
                binding.passwordlayout.error="密码必须在6-12位之间"
            }
            //4。密码一致性校验
            password!=repassword->{
                binding.repasswordlayout.error="两次输入的密码不一致"
            }
            else->{
                //判断用户名是否已存在
                val dbHelper= DataBaseHelper(this)
                if(!dbHelper.isRegistered(username)) {
                    //5.保存用户名和密码
                    Toast.makeText(this, "注册成功!", Toast.LENGTH_SHORT).show()
                    //6.将用户的注册信息填入数据库
                    dbHelper.registerUser(username, password)
                    //7.跳转到登录页面
                    finish()
                    startActivity(Intent(this, LoginActivity::class.java))
                }else{
                    Toast.makeText(this, "用户名已存在!", Toast.LENGTH_SHORT).show()
                }
            }
        }
    }


}