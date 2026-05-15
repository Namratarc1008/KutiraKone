package com.example.kutirakone

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity
import androidx.cardview.widget.CardView
import com.google.firebase.auth.FirebaseAuth

class HomeActivity : AppCompatActivity() {

    private lateinit var logoutBtn: Button
    private lateinit var uploadCard: CardView
    private lateinit var browseCard: CardView

    private lateinit var auth: FirebaseAuth

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_home)

        logoutBtn = findViewById(R.id.logoutBtn)
        uploadCard = findViewById(R.id.uploadCard)
        browseCard = findViewById(R.id.browseCard)

        auth = FirebaseAuth.getInstance()

        // Upload Fabric Screen

        uploadCard.setOnClickListener {

            startActivity(
                Intent(
                    this,
                    UploadFabricActivity::class.java
                )
            )
        }

        // Browse Fabrics Screen

        browseCard.setOnClickListener {

            startActivity(
                Intent(
                    this,
                    BrowseActivity::class.java
                )
            )
        }

        // Logout

        logoutBtn.setOnClickListener {

            auth.signOut()

            startActivity(
                Intent(
                    this,
                    LoginActivity::class.java
                )
            )

            finish()
        }
    }
}