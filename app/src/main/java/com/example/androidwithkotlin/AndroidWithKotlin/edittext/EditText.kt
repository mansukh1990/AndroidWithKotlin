package com.example.androidwithkotlin.AndroidWithKotlin.edittext

import android.graphics.Typeface
import android.os.Bundle
import android.text.InputType
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.LinearLayout
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.constraintlayout.widget.ConstraintSet
import com.example.androidwithkotlin.R
import com.example.androidwithkotlin.databinding.ActivityEditTextBinding
import com.google.android.material.textfield.TextInputLayout
import com.google.android.material.textfield.TextInputEditText

class EditText : AppCompatActivity() {
    private lateinit var binding: ActivityEditTextBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityEditTextBinding.inflate(layoutInflater)
        setContentView(binding.root)

        buildDynamicSignupUI()
    }

    private fun createTextInputLayout(hintText: String, inputTypeVal: Int): Pair<TextInputLayout, TextInputEditText> {
        val textInputLayout = TextInputLayout(this).apply {
            id = View.generateViewId()
            hint = hintText
            boxBackgroundMode = TextInputLayout.BOX_BACKGROUND_OUTLINE
        }

        val textInputEditText = TextInputEditText(textInputLayout.context).apply {
            id = View.generateViewId()
            inputType = inputTypeVal
        }

        textInputLayout.addView(textInputEditText, LinearLayout.LayoutParams(
            LinearLayout.LayoutParams.MATCH_PARENT,
            LinearLayout.LayoutParams.WRAP_CONTENT
        ))

        return Pair(textInputLayout, textInputEditText)
    }

    private fun buildDynamicSignupUI() {
        val constraintLayout = binding.main

        // 1. Title TextView
        val tvTitle = TextView(this).apply {
            id = View.generateViewId()
            text = "Create Account"
            textSize = 24f
            setTypeface(null, Typeface.BOLD)
            setTextColor(resources.getColor(R.color.black, theme))
        }
        constraintLayout.addView(tvTitle)

        // 2. Name TextInputLayout & EditText
        val (layoutName, etName) = createTextInputLayout(
            "Full Name",
            InputType.TYPE_CLASS_TEXT or InputType.TYPE_TEXT_VARIATION_PERSON_NAME
        )
        constraintLayout.addView(layoutName)

        // 3. Email TextInputLayout & EditText
        val (layoutEmail, etEmail) = createTextInputLayout(
            "Email Address",
            InputType.TYPE_CLASS_TEXT or InputType.TYPE_TEXT_VARIATION_EMAIL_ADDRESS
        )
        constraintLayout.addView(layoutEmail)

        // 4. Password TextInputLayout & EditText
        val (layoutPassword, etPassword) = createTextInputLayout(
            "Password",
            InputType.TYPE_CLASS_TEXT or InputType.TYPE_TEXT_VARIATION_PASSWORD
        )
        constraintLayout.addView(layoutPassword)

        // 5. Sign Up Button
        val btnSignUp = Button(this).apply {
            id = View.generateViewId()
            text = "Sign Up"
            isAllCaps = false
            textSize = 16f
        }
        constraintLayout.addView(btnSignUp)

        // 6. Set Constraints using ConstraintSet
        val constraintSet = ConstraintSet()
        constraintSet.clone(constraintLayout)

        // Title Constraints (Top center)
        constraintSet.connect(tvTitle.id, ConstraintSet.TOP, ConstraintSet.PARENT_ID, ConstraintSet.TOP, 64)
        constraintSet.connect(tvTitle.id, ConstraintSet.START, ConstraintSet.PARENT_ID, ConstraintSet.START, 0)
        constraintSet.connect(tvTitle.id, ConstraintSet.END, ConstraintSet.PARENT_ID, ConstraintSet.END, 0)
        constraintSet.setHorizontalBias(tvTitle.id, 0.5f)

        // Name Layout Constraints
        constraintSet.connect(layoutName.id, ConstraintSet.TOP, tvTitle.id, ConstraintSet.BOTTOM, 32)
        constraintSet.connect(layoutName.id, ConstraintSet.START, ConstraintSet.PARENT_ID, ConstraintSet.START, 0)
        constraintSet.connect(layoutName.id, ConstraintSet.END, ConstraintSet.PARENT_ID, ConstraintSet.END, 0)
        constraintSet.constrainWidth(layoutName.id, ConstraintSet.MATCH_CONSTRAINT)

        // Email Layout Constraints
        constraintSet.connect(layoutEmail.id, ConstraintSet.TOP, layoutName.id, ConstraintSet.BOTTOM, 16)
        constraintSet.connect(layoutEmail.id, ConstraintSet.START, ConstraintSet.PARENT_ID, ConstraintSet.START, 0)
        constraintSet.connect(layoutEmail.id, ConstraintSet.END, ConstraintSet.PARENT_ID, ConstraintSet.END, 0)
        constraintSet.constrainWidth(layoutEmail.id, ConstraintSet.MATCH_CONSTRAINT)

        // Password Layout Constraints
        constraintSet.connect(layoutPassword.id, ConstraintSet.TOP, layoutEmail.id, ConstraintSet.BOTTOM, 16)
        constraintSet.connect(layoutPassword.id, ConstraintSet.START, ConstraintSet.PARENT_ID, ConstraintSet.START, 0)
        constraintSet.connect(layoutPassword.id, ConstraintSet.END, ConstraintSet.PARENT_ID, ConstraintSet.END, 0)
        constraintSet.constrainWidth(layoutPassword.id, ConstraintSet.MATCH_CONSTRAINT)

        // Sign Up Button Constraints
        constraintSet.connect(btnSignUp.id, ConstraintSet.TOP, layoutPassword.id, ConstraintSet.BOTTOM, 32)
        constraintSet.connect(btnSignUp.id, ConstraintSet.START, ConstraintSet.PARENT_ID, ConstraintSet.START, 0)
        constraintSet.connect(btnSignUp.id, ConstraintSet.END, ConstraintSet.PARENT_ID, ConstraintSet.END, 0)
        constraintSet.constrainWidth(btnSignUp.id, ConstraintSet.MATCH_CONSTRAINT)

        constraintSet.applyTo(constraintLayout)

        // Button Click Listener
        btnSignUp.setOnClickListener {
            val name = etName.text.toString().trim()
            val email = etEmail.text.toString().trim()
            val password = etPassword.text.toString().trim()

            if (name.isNotEmpty() && email.isNotEmpty() && password.isNotEmpty()) {
                Toast.makeText(this, "Signed up successfully for $name", Toast.LENGTH_SHORT).show()
            } else {
                Toast.makeText(this, "Please fill in all fields", Toast.LENGTH_SHORT).show()
            }
        }
    }
}