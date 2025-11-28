package com.example.myapp1

import android.os.Bundle
import androidx.fragment.app.Fragment
import androidx.appcompat.app.AppCompatActivity
import com.example.myapp1.databinding.ActivityMainBinding
import com.example.myapp1.ui.BlankFragment
import com.example.myapp1.ui.BlankFragment2

class MainActivity : AppCompatActivity() {
   private lateinit var binding: ActivityMainBinding
    private val homeFragment = BlankFragment()
    private val profileFragment = BlankFragment2()
    // 1. 绑定控件

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)
//        第二步 默认页面
        if(savedInstanceState == null){
            loadFragment(homeFragment)
        }
//        第三步
    binding.bottomNav.setOnItemSelectedListener {item ->
    when(item.itemId){
        R.id.menu_one->{
            loadFragment(homeFragment)
        true
        }
        R.id.menu_two -> {
            loadFragment(profileFragment)
            true
        }
        else -> false
    }
}
    }
//    第一步
    private fun loadFragment(fragment: Fragment) {
        supportFragmentManager.beginTransaction()
            .replace(R.id.fragment_container, fragment)
            .commit()
    }

}