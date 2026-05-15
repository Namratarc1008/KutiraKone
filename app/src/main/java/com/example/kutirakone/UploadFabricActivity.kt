package com.example.kutirakone

import android.os.Bundle
import android.widget.Button
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class UploadFabricActivity : AppCompatActivity() {

    private lateinit var selectImageBtn: Button
    private lateinit var saveFabricBtn: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_upload_fabric)

        selectImageBtn = findViewById(R.id.selectImageBtn)
        saveFabricBtn = findViewById(R.id.saveFabricBtn)

        selectImageBtn.setOnClickListener {

            Toast.makeText(
                this,
                "Image Picker Coming Soon",
                Toast.LENGTH_SHORT
            ).show()
        }

        saveFabricBtn.setOnClickListener {

            Toast.makeText(
                this,
                "Fabric Saved Successfully",
                Toast.LENGTH_SHORT
            ).show()
        }
    }
}