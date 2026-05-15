package com.example.kutirakone

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.google.android.gms.tasks.OnCompleteListener
import com.google.firebase.auth.AuthResult
import com.google.firebase.auth.FirebaseAuth

class RegisterActivity : AppCompatActivity() {

    var email: EditText? = null
    var password: EditText? = null
    var registerBtn: Button? = null

    var auth: FirebaseAuth? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_register)

        email = findViewById(R.id.email)
        password = findViewById(R.id.password)
        registerBtn = findViewById(R.id.registerBtn)

        auth = FirebaseAuth.getInstance()

        registerBtn!!.setOnClickListener(View.OnClickListener {

            val userEmail = email!!.text.toString().trim()
            val userPassword = password!!.text.toString().trim()

            if (userEmail.isEmpty() || userPassword.isEmpty()) {

                Toast.makeText(
                    this@RegisterActivity,
                    "Please Fill All Fields",
                    Toast.LENGTH_SHORT
                ).show()

            } else {

                auth!!.createUserWithEmailAndPassword(userEmail, userPassword)
                    .addOnCompleteListener(OnCompleteListener<AuthResult> { task ->

                        if (task.isSuccessful) {

                            Toast.makeText(
                                this@RegisterActivity,
                                "Registration Successful",
                                Toast.LENGTH_SHORT
                            ).show()

                            startActivity(
                                Intent(
                                    this@RegisterActivity,
                                    LoginActivity::class.java
                                )
                            )

                            finish()

                        } else {

                            Toast.makeText(
                                this@RegisterActivity,
                                "Registration Failed",
                                Toast.LENGTH_SHORT
                            ).show()
                        }
                    })
            }
        })
    }
}