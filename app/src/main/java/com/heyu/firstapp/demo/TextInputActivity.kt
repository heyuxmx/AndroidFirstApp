package com.heyu.firstapp.demo

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.core.widget.doOnTextChanged
import com.heyu.firstapp.R
import com.heyu.firstapp.databinding.ActivityTextInputBinding

class TextInputActivity : AppCompatActivity() {
    private  lateinit var binding: ActivityTextInputBinding
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding= ActivityTextInputBinding.inflate(layoutInflater)
        setContentView(binding.root)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(50, 300, 50, systemBars.bottom)
            insets
        }
        binding.phoneEdit.doOnTextChanged { text, start, before, count ->
            if(text?.length!=11){
                binding.phoneInput.error="请输入11位手机号码！"
            }
            else{
                binding.phoneInput.error=null
            }
        }
    }
}