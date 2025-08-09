package com.example.namasteswaad

import android.app.Dialog
import android.content.Intent
import android.graphics.Color
import android.graphics.drawable.ColorDrawable
import android.os.Bundle
import android.view.Gravity
import android.view.ViewGroup
import android.view.Window
import android.widget.LinearLayout
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.room.Room
import com.example.namasteswaad.databinding.ActivityHomeBinding
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

class HomeActivity : AppCompatActivity() {
    private lateinit var binding:ActivityHomeBinding
    private lateinit var rvAdapter: PopularAdapter
    private var dataList: ArrayList<Recipe> = arrayListOf()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityHomeBinding.inflate(layoutInflater)
        setContentView(binding.root)
        setupRecyclerView()
        binding.search.setOnClickListener { startActivity(Intent(this,SearchActivity::class.java)) }
        binding.salad.setOnClickListener {
            var myintent=Intent(this@HomeActivity,CategoryActivity::class.java)
            myintent.putExtra("TITTLE","Salad")
            myintent.putExtra("CATEGORY","Salad")
            startActivity(myintent)
        }
        binding.mainDish.setOnClickListener{
            var myintent=Intent(this@HomeActivity,CategoryActivity::class.java)
            myintent.putExtra("TITTLE","Main Dish")
            myintent.putExtra("CATEGORY","Dish")
            startActivity(myintent)
        }
        binding.more.setOnClickListener {
            // Initialize the dialog
            val dialog = Dialog(this).apply {
                requestWindowFeature(Window.FEATURE_NO_TITLE)
                setContentView(R.layout.bottom_sheet)
            }

            // Get views from the bottom sheet and set click listeners
            val privacyLayout = dialog.findViewById<LinearLayout>(R.id.privacy)
            val infoLayout = dialog.findViewById<LinearLayout>(R.id.info)

            // Set click listeners for Privacy Policy
            privacyLayout?.setOnClickListener {
                // Handle Privacy Policy click
                val intent = Intent(this@HomeActivity, PrivacyPolicy::class.java)
                startActivity(intent) // Start the PrivacyPolicy activity
                dialog.dismiss() // Optionally dismiss the dialog
            }


            // Set click listeners for About Developer
            infoLayout?.setOnClickListener {
                val intent = Intent(this@HomeActivity, AboutDeveloper::class.java)
                startActivity(intent) // Start the PrivacyPolicy activity
                dialog.dismiss()// Optionally dismiss the dialog
            }

            // Show the dialog
            dialog.show()

            // Customize window layout and appearance
            dialog.window?.apply {
                setLayout(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT)
                setBackgroundDrawable(ColorDrawable(Color.WHITE))
                setGravity(Gravity.BOTTOM)
            }
        }

        binding.drinks.setOnClickListener{
            var myintent=Intent(this@HomeActivity,CategoryActivity::class.java)
            myintent.putExtra("TITTLE","Drinks")
            myintent.putExtra("CATEGORY","Drinks")
            startActivity(myintent)
        }
        binding.dessert.setOnClickListener{
            var myintent=Intent(this@HomeActivity,CategoryActivity::class.java)
            myintent.putExtra("TITTLE","Desserts")
            myintent.putExtra("CATEGORY","Desserts")
            startActivity(myintent)
        }
    }


    private fun setupRecyclerView() {
        dataList=ArrayList()
        binding.recyclerviewPoprecipe.layoutManager=LinearLayoutManager(this,LinearLayoutManager.HORIZONTAL,false)
        var db=Room.databaseBuilder(this@HomeActivity,AppDatabase::class.java,"db_name")
            .allowMainThreadQueries()
            .fallbackToDestructiveMigration()
            .createFromAsset("recipe.db")
            .build()
        var daoObject=db.getDao()
        var recipes=daoObject.getAll()
        for (i in recipes!!.indices){
            if (recipes[i]!!.category.contains("Popular")){
                dataList.add(recipes[i]!!)
            }
            rvAdapter=PopularAdapter(dataList,this)
            binding.recyclerviewPoprecipe.adapter=rvAdapter
        }
    }


}
