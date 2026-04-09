package com.example.victor_wellnessapp

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.Toast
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

    private var myInterstitialAd : InterstitialAd? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        //code comes here

        // initialize mobile ads
        MobileAds.initialize(this)

        ///load interstitial ad
        loadInterstitialAd()

        // the view to show ads
        val adView : AdView = findViewById(R.id.adview)

        // request an ad from admob
        val adRequest = AdRequest.Builder().build()

        // show the ad from admob in the view in ui
        adView.loadAd(adRequest)

        //

        val healthy_recipes_btn: Button = findViewById(R.id.healthy_recipes)

        //create a click listener for it

        healthy_recipes_btn.setOnClickListener {
            val intent = Intent(applicationContext, HealthyRecipesActivity::class.java)
            startActivity(intent)

            //show the interstitial ad
            showInterstitialAd()
        }
        //end of healthy recipe btn

        val nutrition_advice_btn : Button = findViewById(R.id.nutrition_advice)
        nutrition_advice_btn.setOnClickListener {
            val intent = Intent(applicationContext, NutritionAdviceActivity::class.java)
            startActivity(intent)

             //show interstitial ad
            showInterstitialAd()

        }
        //end of nutrition advice btn

        val meditation_btn : Button = findViewById(R.id.meditation)
        meditation_btn.setOnClickListener {
            val intent = Intent(applicationContext, MeditationActivity::class.java)
            startActivity(intent)

            //show interstitial ad
            showInterstitialAd()
        }
        // end of meditation_btn
        val hydration_alert_btn : Button = findViewById(R.id.hydration_alert)
        hydration_alert_btn.setOnClickListener {
            val intent = Intent(applicationContext, HydrationAlertActivity::class.java)
            startActivity(intent)

            //show interstitial ad
            showInterstitialAd()
        }
        // end of hydration_alert_btn
        val start_excercise_btn : Button = findViewById(R.id.start_exercise)
        start_excercise_btn.setOnClickListener {
            val intent = Intent(applicationContext, StartExerciseActivity::class.java)
            startActivity(intent)

            //show interstitial
            showInterstitialAd()
        }
        // end of start_exercise_btn
        val daily_motivation_btn : Button = findViewById(R.id.daily_motivation)
        daily_motivation_btn.setOnClickListener {
            val intent = Intent(applicationContext, DailyMotivationActivity::class.java)
            startActivity(intent)

            //show interstitial
            showInterstitialAd()
        }
        // end of daily_motivation_btn
        val weekly_goals_btn : Button = findViewById(R.id.weekly_goals)
        weekly_goals_btn.setOnClickListener {
            val intent = Intent(applicationContext, WeeklyGoalsActivity::class.java)
            startActivity(intent)
        }
        // end of weekly_goals_btn
        val check_progress_btn : Button = findViewById(R.id.check_progress)
        check_progress_btn.setOnClickListener {
            val intent = Intent(applicationContext, CheckProgressActivity::class.java)
            startActivity(intent)

            //show interstitial ad
            showInterstitialAd()
        }
        // end of check_progress_btn

        val contactBtn : Button = findViewById(R.id.contactus)
        contactBtn.setOnClickListener {
            val intent = Intent(applicationContext, ContactUsActivity::class.java)
        }
    }

    // function to load interstitial ad
    fun loadInterstitialAd () {
        val adRequest = AdRequest.Builder().build()

        InterstitialAd.load(
            this,
            "ca-app-pub-3940256099942544/1033173712",
            adRequest,
            object : InterstitialAdLoadCallback () {
                override fun onAdLoaded(ad: InterstitialAd) {
                    myInterstitialAd = ad
                }

                override fun onAdFailedToLoad(error: LoadAdError) {
                    myInterstitialAd = null
                }

            }
            
        )
    }

    // function to show the interstitial ad
    fun showInterstitialAd() {
        if (myInterstitialAd !=null) {
            myInterstitialAd?.show(this)
        } else {
            Toast.makeText(this,"Ad not loaded", Toast.LENGTH_SHORT).show()
        }
    }
}