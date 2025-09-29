package com.heyu.firstapp.ui

import android.content.Intent
import android.graphics.Typeface
import android.os.Bundle
import android.os.CountDownTimer
import android.view.animation.BounceInterpolator
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.heyu.firstapp.R
import com.heyu.firstapp.databinding.ActivitySplashBinding

class SplashActivity : AppCompatActivity() {
    private lateinit var binding: ActivitySplashBinding
    private  lateinit var countDownTimer: CountDownTimer
    private  var hasjumped:Boolean=false
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivitySplashBinding.inflate(layoutInflater)
        setContentView(binding.root)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        val customFont= Typeface.createFromAsset(assets,"fonts/QingNiaoHuaGuangJianMeiHei-2.ttf")
        binding.title.typeface = customFont//设置展示字体
        //跳过按钮点击事件
        binding.Countdown.setOnClickListener {
            countDownTimer.cancel()
            hasjumped=true
            val intent= Intent(this, LoginActivity::class.java)
            startActivity(intent)
            finish()
        }
        startAnimation()//开始属性动画
        countDown()//开始倒计时
    }



    public  fun  countDown(){
        countDownTimer=object : CountDownTimer(2400,1000){
            override fun onTick(millisUntilFinished: Long) {
                binding.Countdown.text = ("跳过 "+(millisUntilFinished / 1000+1).toString())//倒计时数字减一
//                binding.Countdown.animate()//倒计时属性动画，变大1.1倍150毫秒，再恢复原来大小
////                    .scaleY(1.1f)
////                    .scaleX(1.1f)
////                    .setDuration(150)
////                    .withEndAction {
////                        binding.Countdown.animate()
////                            .scaleY(1f)
////                            .scaleX(1f)
////                            .setDuration(1)
////                            .start()
////                    }
//                    .start()
            }
            override fun onFinish() {
                finish()
                if(!hasjumped) {
                    val intent = Intent(this@SplashActivity, LoginActivity::class.java)
                    startActivity(intent)
                }
            }
        }.start()
    }
    private fun startAnimation() {//动画初始配置
        binding.title.apply {
            alpha=0f
            translationY=500f
            scaleX=0.8f
            scaleY=0.8f
            animate()
                .alpha(1f)
                .translationY(0f)
                .setDuration(1200)
                .withEndAction {
                    animate()
                        .scaleX(1.3f)
                        .scaleY(1.3f)
                        .setDuration(1000)
                        .scaleX(1.2f)
                        .scaleY(1.2f)
                        .start()
                }
                .start()
        }

    }

}