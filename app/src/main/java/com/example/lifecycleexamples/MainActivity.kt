package com.example.lifecycleexamples

import android.content.Intent
import android.os.Bundle
import android.os.PersistableBundle
import android.util.Log
import android.widget.Button
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {
    var count = 0

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        findViewById<Button>(R.id.button_open).setOnClickListener {
            val intent = Intent(this, SecondActivity::class.java)
            startActivity(intent)
        }

        findViewById<Button>(R.id.button_finish).setOnClickListener {
            finish()
        }

        count = savedInstanceState?.getInt("count", 0)?:0
        findViewById<TextView>(R.id.text_count).text = "$count"

        findViewById<Button>(R.id.button_count).setOnClickListener {
            count++
            findViewById<TextView>(R.id.text_count).text = "$count"
        }

        Log.v("TEST", "onCreate")
    }

    override fun onStart() {
        super.onStart()
        Log.v("TEST", "onStart")
    }

    override fun onRestart() {
        super.onRestart()
        Log.v("TEST", "onRestart")
    }

    override fun onResume() {
        super.onResume()
        Log.v("TEST", "onResume")
    }

    override fun onPause() {
        super.onPause()
        Log.v("TEST", "onPause")
    }

    override fun onStop() {
        super.onStop()
        Log.v("TEST", "onStop")
    }

    override fun onDestroy() {
        super.onDestroy()
        Log.v("TEST", "onDestroy")
    }

    override fun onSaveInstanceState(outState: Bundle) {
        outState.putInt("count", count)
        super.onSaveInstanceState(outState)
    }

    override fun onRestoreInstanceState(savedInstanceState: Bundle) {
        super.onRestoreInstanceState(savedInstanceState)
        // count = savedInstanceState.getInt("count", 0)
    }
}