package com.example.elements_layouts

import android.content.Intent
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.view.View
import android.widget.Button
import android.widget.CheckBox
import android.widget.EditText
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.RadioButton
import android.widget.RadioGroup
import android.widget.RatingBar
import android.widget.Switch
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.annotation.IdRes
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.AppCompatRatingBar
import androidx.constraintlayout.widget.Guideline
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.core.widget.NestedScrollView
import androidx.fragment.app.Fragment
import androidx.fragment.app.FragmentManager
import androidx.fragment.app.FragmentTransaction
import com.google.android.material.button.MaterialButton
import com.google.android.material.checkbox.MaterialCheckBox
import com.google.android.material.materialswitch.MaterialSwitch
import com.google.android.material.radiobutton.MaterialRadioButton
import com.google.android.material.slider.Slider
import com.google.android.material.textfield.TextInputEditText
import androidx.core.content.edit

class MainActivity : AppCompatActivity() {

    lateinit var contentView : NestedScrollView

    lateinit var loadingOverlay : LinearLayout

    lateinit var etText : EditText
    lateinit var btnSubmit : MaterialButton
    lateinit var imgView : ImageView
    lateinit var cbMale: MaterialCheckBox
    lateinit var cbFemale : MaterialCheckBox
    lateinit var rbgCaste : RadioGroup
    lateinit var rbGeneral : MaterialRadioButton
    lateinit var rbObc : MaterialRadioButton
    lateinit var rbScSt : MaterialRadioButton
    lateinit var switchNews : MaterialSwitch
    lateinit var sliderGuideline: Slider
    lateinit var rbRating : AppCompatRatingBar

    lateinit var name : String
    lateinit var gender : String
    lateinit var caste : String

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.root)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        etText = findViewById(R.id.etText)
        btnSubmit = findViewById(R.id.btnSubmit)
        imgView = findViewById(R.id.imgview1)
        cbMale = findViewById(R.id.cbmale)
        cbFemale = findViewById(R.id.cbfemale)
        rbgCaste = findViewById(R.id.rbg_caste)
        rbGeneral = findViewById(R.id.rb_General)
        rbObc = findViewById(R.id.rb_Obc)
        rbScSt = findViewById(R.id.rb_sc_st)
        switchNews = findViewById(R.id.switch_news)
        sliderGuideline = findViewById(R.id.slider_guidlines)
        rbRating = findViewById(R.id.rating_bar)
        contentView = findViewById(R.id.contentView)
        loadingOverlay = findViewById(R.id.loadingOverlay)

        cbMale.setOnClickListener {
            cbMale.isChecked = true
            cbFemale.isChecked = false
        }

        cbFemale.setOnClickListener {
            cbMale.isChecked = false
            cbFemale.isChecked = true
        }

        AddFragment(R.id.containerLeft, test_fragment())
        AddFragment(R.id.containerRight, test_fragment())

        btnSubmit.setOnClickListener {
            showLoading(true)

            Handler(Looper.getMainLooper()).postDelayed({
                showLoading(false)
            }, 2000)

            imgView.setImageResource(R.drawable.cat)
            imgView.scaleType = ImageView.ScaleType.FIT_XY

            // 1️⃣ READ NAME
            val name = etText.text?.toString()?.trim()
            if (name.isNullOrEmpty()) {
                Toast.makeText(this, "Please enter name", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            // 2️⃣ READ GENDER
            val gender = if (cbMale.isChecked) "Male" else "Female"

            // 3️⃣ READ CASTE
            val selectedCasteId = rbgCaste.checkedRadioButtonId
            val caste = when (selectedCasteId) {
                R.id.rb_General -> "General"
                R.id.rb_Obc -> "OBC"
                R.id.rb_sc_st -> "SC/ST"
                else -> {
                    Toast.makeText(this, "Please select caste", Toast.LENGTH_SHORT).show()
                    return@setOnClickListener
                }
            }

            // 4️⃣ SAVE
            val sharedPref = getSharedPreferences("MyPrefs", MODE_PRIVATE)
            sharedPref.edit {
                putString("Name", name)
                putString("Gender", gender)
                putString("Caste", caste)
                putString("Rating", rbRating.rating.toString())
            }

            // 5️⃣ DEBUG (this WILL show now)
            Toast.makeText(this, "Saved: $name", Toast.LENGTH_SHORT).show()

            // 6️⃣ NAVIGATE
            startActivity(Intent(this, MainActivity2::class.java))
        }
    }

    private fun AddFragment(@IdRes containerId : Int, fragment : Fragment){
        var fragmentManager : FragmentManager = supportFragmentManager
        var fragmentTransaction : FragmentTransaction = fragmentManager.beginTransaction()

        fragmentTransaction.replace(containerId, fragment)
        fragmentTransaction.commit()
    }

    private fun showLoading(show: Boolean) {
        loadingOverlay.visibility = if (show) View.VISIBLE else View.GONE
    }
}