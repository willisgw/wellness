package com.example.mambawillis

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.google.android.gms.ads.AdRequest
import com.google.android.gms.ads.AdView
import com.google.android.gms.ads.LoadAdError
import com.google.android.gms.ads.MobileAds
import com.google.android.gms.ads.interstitial.InterstitialAd
import com.google.android.gms.ads.interstitial.InterstitialAdLoadCallback

class MainActivity : AppCompatActivity() {
        var mInterstititalAd: InterstitialAd?=null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

//        initialize the mobile ad
        MobileAds.initialize(this)
        val adview=findViewById<AdView>(R.id.adview)
        val adrequest= AdRequest.Builder().build()
        adview.loadAd(adrequest)

//        call the load function
        loadInterstitialAd()



        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        val healthy_recipe=findViewById<Button>(R.id.healthy_recipes)
        val nutrition=findViewById<Button>(R.id.nutrition_advice)
        val meditation=findViewById<Button>(R.id.meditation)
        val hydration_alert=findViewById<Button>(R.id.hydration_alert)
        val start_exercise=findViewById<Button>(R.id.start_exercise)
        val daily_motivation=findViewById<Button>(R.id.daily_motivation)
        val weekly_goals=findViewById<Button>(R.id.weekly_goals)
        val check_progress=findViewById<Button>(R.id.check_progress)
        healthy_recipe.setOnClickListener {
           val intent= Intent(applicationContext, Healthyrecipes::class.java)
           startActivity(intent)
            showInterstitialAd()
        }
        nutrition.setOnClickListener {
            val intent= Intent(this, Nutrition::class.java)
            startActivity(intent)
        }
        meditation.setOnClickListener {
            val intent= Intent(this,Meditation::class.java)
            startActivity(intent)
        }
        hydration_alert.setOnClickListener {
            val intent= Intent(this, Hydrationalert::class.java)
            startActivity(intent)
        }
        start_exercise.setOnClickListener {
            val intent= Intent(this, Startexercise::class.java)
            startActivity(intent)
        }
        daily_motivation.setOnClickListener {
            val intent= Intent(this, Dailymotivation::class.java)
            startActivity(intent)
        }
        weekly_goals.setOnClickListener {
            val intent= Intent(this, Weeklygoals::class.java)
            startActivity(intent)
        }
        check_progress.setOnClickListener {
            val intent= Intent(this, Checkprogress::class.java)
            startActivity(intent)
        }

//"ca-app-pub-3940256099942544/1033173712"
    }
//create a function below the add
fun loadInterstitialAd(){
//    request ad
    val adrequest= AdRequest.Builder().build()

    InterstitialAd.load(this,"ca-app-pub-3940256099942544/1033173712",adrequest,object :
    InterstitialAdLoadCallback
        (){
        override fun onAdLoaded(ad: InterstitialAd) {
            mInterstititalAd=ad
        }

        override fun onAdFailedToLoad(error: LoadAdError) {
            mInterstititalAd=null
        }
    })
}

//    create the show ad function
    fun showInterstitialAd(){
    if (mInterstititalAd!=null){
        mInterstititalAd?.show(this)
    }
}
}