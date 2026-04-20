package com.example.sokogarden_esther

import android.content.Context
import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.ProgressBar
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.RecyclerView

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

//        Sign up activity intent
        val signupActivityCall = findViewById<Button>(R.id.signup)
        signupActivityCall.setOnClickListener {
            val intent = Intent(applicationContext, SignupActivity::class.java)
            startActivity(intent)
        }

//        Sign in activity intent
        val signinActivityCall = findViewById<Button>(R.id.signin)
        signinActivityCall.setOnClickListener {
            val intent = Intent(applicationContext, SigninActivity::class.java)
            startActivity(intent)
        }

//        About App Activity intent
        val aboutAppActivity = findViewById<Button>(R.id.about)
        aboutAppActivity.setOnClickListener {
            val intent = Intent(applicationContext, AboutActivity::class.java)
            startActivity(intent)
        }




//        Log out implementation
val logoutButton = findViewById<Button>(R.id.logout)
        val prefs = getSharedPreferences("user_session", Context.MODE_PRIVATE)
        val username = prefs.getString("username",null)
        if (username != null){
            signinActivityCall.visibility = View.GONE
            signupActivityCall.visibility = View.GONE
            logoutButton.visibility = View.VISIBLE
            Toast.makeText(this,"Welcome back $username", Toast.LENGTH_SHORT).show()
        }else{
            signinActivityCall.visibility = View.VISIBLE
            signupActivityCall.visibility = View.VISIBLE
            logoutButton.visibility = View.GONE
        }
        logoutButton.setOnClickListener {
            val editor = prefs.edit()
            editor.clear()
            editor.apply()
            Toast.makeText(this,"Logged Out!\uD83D\uDC4B", Toast.LENGTH_SHORT).show()


//            Reset user interface
            signinActivityCall.visibility = View.VISIBLE
            signupActivityCall.visibility = View.VISIBLE
            logoutButton.visibility = View.GONE
        }
        
//        getting progress bsr and recycle view
        val progressBar = findViewById<ProgressBar>(R.id.progress)
        val recyclerView = findViewById<RecyclerView>(R.id.recyclerview)
        
        
//        making request to load products
        val api_url = "https://estherhyrax.alwaysdata.net/api/get_product"
        
        val helper = ApiHelper(applicationContext)
        
//        load products directly to the recyclerView
        helper.loadProducts(api_url,recyclerView,progressBar)
        
        
        
        
        
        
        
        


    }
}