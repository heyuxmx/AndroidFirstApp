package com.heyu.firstapp.ui

import android.os.Bundle
import android.view.View
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.fragment.app.Fragment
import com.heyu.firstapp.R
import com.heyu.firstapp.databinding.ActivityMainBinding
import com.heyu.firstapp.ui.fragment.ConfigFragment
import com.heyu.firstapp.ui.fragment.HistoryFragment
import com.heyu.firstapp.ui.fragment.HomeFragment
import com.heyu.firstapp.ui.fragment.ProfileFragment


class MainActivity : AppCompatActivity() {
    private lateinit var binding: ActivityMainBinding


    private lateinit var fragmentList: List<Fragment>
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        fragmentList=listOf(HomeFragment(), ConfigFragment(), HistoryFragment(), ProfileFragment())
        binding.bottomNavigation.setOnItemSelectedListener { item->
            when(item.itemId){
                R.id.tab_detect -> {
                    showfragment(fragmentList[0])
                    true
                }
                R.id.tab_config->{
                    showfragment(fragmentList[1])
                    true
                }
                R.id.tab_history->{
                    showfragment(fragmentList[2])
                    true
                }
                R.id.tab_profile-> {
                    showfragment(fragmentList[3])
                    true
                }
                else -> false
            }
        }



    }
    fun showfragment(fragment: Fragment){
        //relpace方式
        supportFragmentManager.beginTransaction().replace(R.id.fragment_container,fragment).commit()

    }
}