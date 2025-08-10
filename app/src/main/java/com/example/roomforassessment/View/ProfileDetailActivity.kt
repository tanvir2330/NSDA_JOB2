package com.example.roomforassessment.View

import android.os.Bundle
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.roomforassessment.Model.UserProfile
import com.example.roomforassessment.R
import com.example.roomforassessment.databinding.ActivityProfileDetailBinding

class ProfileDetailActivity : AppCompatActivity() {
    private lateinit var binding: ActivityProfileDetailBinding
    private lateinit var userProfile: UserProfile

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityProfileDetailBinding.inflate(layoutInflater)
        setContentView(binding.root)

        userProfile = intent.getSerializableExtra("USER_PROFILE") as UserProfile

        populateFields()
    }

    private fun populateFields() {
        binding.nameTextView.text = userProfile.name
        binding.emailTextView.text = userProfile.email
        binding.dobTextView.text = userProfile.dob
        binding.districtTextView.text = userProfile.district
        binding.mobileTextView.text = userProfile.mobile
    }
}
