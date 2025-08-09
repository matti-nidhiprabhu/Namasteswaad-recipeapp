package com.example.namasteswaad

import android.os.Bundle
import android.view.View
import androidx.appcompat.app.AppCompatActivity
import com.bumptech.glide.Glide
import com.example.namasteswaad.databinding.ActivityRecipeBinding

class RecipeActivity : AppCompatActivity() {
    private lateinit var binding: ActivityRecipeBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityRecipeBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Load image with Glide
        val imageUrl = intent.getStringExtra("img")
        if (!imageUrl.isNullOrEmpty()) {
            Glide.with(this).load(imageUrl).into(binding.itemImg)
        } else {
            binding.itemImg.setImageResource(R.drawable.pizza_sample) // Use a placeholder image
        }

        // Set title and description
        binding.title.text = intent.getStringExtra("tittle") // Corrected "tittle" to "title"
        binding.stepsdata.text = intent.getStringExtra("des")

        // Handle ingredients
        val ing = intent.getStringExtra("ing")?.split("\n")?.filter { it.isNotEmpty() }?.toTypedArray()
        if (ing != null && ing.isNotEmpty()) {
            binding.time.text = ing[0] // Assuming the first item is the time
            val stringBuilder = StringBuilder(binding.ingdata.text)
            for (i in 1 until ing.size) {
                stringBuilder.append("\n✅ ${ing[i]}")
            }
            binding.ingdata.text = stringBuilder.toString()
        } else {
            binding.time.text = "No time available" // Handle the case where ingredients are empty or null
        }

        // Set up click listeners
        binding.steps.setOnClickListener {
            // Reset both buttons
            binding.steps.background = null
            binding.ing.background = null
            binding.steps.setTextColor(getColor(R.color.black))
            binding.ing.setTextColor(getColor(R.color.black))

            // Apply the selected state for "steps"
            binding.steps.setBackgroundResource(R.drawable.btn_ing)
            binding.steps.setTextColor(getColor(R.color.white))
            binding.stepsScroll.visibility = View.VISIBLE
            binding.ingScroll.visibility = View.GONE
        }

        binding.ing.setOnClickListener {
            // Reset both buttons
            binding.steps.background = null
            binding.ing.background = null
            binding.steps.setTextColor(getColor(R.color.black))
            binding.ing.setTextColor(getColor(R.color.black))

            // Apply the selected state for "ing"
            binding.ing.setBackgroundResource(R.drawable.btn_ing)
            binding.ing.setTextColor(getColor(R.color.white))
            binding.ingScroll.visibility = View.VISIBLE
            binding.stepsScroll.visibility = View.GONE
        }


        binding.backBtn.setOnClickListener { finish() }
    }
}
