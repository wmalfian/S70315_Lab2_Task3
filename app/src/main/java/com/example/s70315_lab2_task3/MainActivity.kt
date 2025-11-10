package com.example.s70315_lab2_task3

import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.util.Patterns
import android.widget.ArrayAdapter
import android.widget.SeekBar
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.s70315_lab2_task3.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Exposed dropdown (AutoCompleteTextView)
        val interests = resources.getStringArray(R.array.interests)
        val adapter = ArrayAdapter(this, android.R.layout.simple_list_item_1, interests)
        binding.actInterest.setAdapter(adapter)

        // Email validation (inline TextWatcher)
        binding.edtEmail.addTextChangedListener(object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {
                val email = s?.toString()?.trim().orEmpty()
                binding.tilEmail.error = if (email.isNotEmpty() &&
                    Patterns.EMAIL_ADDRESS.matcher(email).matches()) null else "Invalid email format"
            }
            override fun afterTextChanged(s: Editable?) {}
        })

        // Password validation (inline TextWatcher)
        binding.edtPassword.addTextChangedListener(object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {
                val pass = s?.toString().orEmpty()
                binding.tilPassword.error = if (pass.length >= 6) null else "Password too short"
            }
            override fun afterTextChanged(s: Editable?) {}
        })

        // SeekBar changes preview text size (inline listener)
        binding.seekTextSize.setOnSeekBarChangeListener(object : SeekBar.OnSeekBarChangeListener {
            override fun onProgressChanged(sb: SeekBar?, value: Int, fromUser: Boolean) {
                val size = if (value < 10) 10 else value
                binding.tvPreview.textSize = size.toFloat()
            }
            override fun onStartTrackingTouch(sb: SeekBar?) {}
            override fun onStopTrackingTouch(sb: SeekBar?) {}
        })

        // Button click (inline lambda) with inline validation
        binding.btnCreate.setOnClickListener {
            val email = binding.edtEmail.text?.toString()?.trim().orEmpty()
            val pass = binding.edtPassword.text?.toString().orEmpty()
            val interest = binding.actInterest.text?.toString().orEmpty()
            val newsletter = if (binding.switchNewsletter.isChecked) "Yes" else "No"

            val emailOk = email.isNotEmpty() && Patterns.EMAIL_ADDRESS.matcher(email).matches()
            val passOk = pass.length >= 6
            val interestOk = interest.isNotEmpty()

            binding.tilEmail.error = if (emailOk) null else "Invalid email format"
            binding.tilPassword.error = if (passOk) null else "Password too short"
            binding.tilInterest.error = if (interestOk) null else "Please select an interest"

            if (emailOk && passOk && interestOk) {
                binding.tvResult.text = """
                    Account Created
                    Email: $email
                    Interest: $interest
                    Newsletter: $newsletter
                """.trimIndent()
                Toast.makeText(this, "Welcome!", Toast.LENGTH_SHORT).show()
            }
        }
    }
}