package com.s22010004.project;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.webkit.WebView;

import com.google.android.material.bottomnavigation.BottomNavigationView;

public class OnGoingActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        WebView webschedule; // private get webView

        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_on_going);

        //find id webschedule
        webschedule = findViewById(R.id.webschedule);
        webschedule.getSettings().setJavaScriptEnabled(true); //enable to show web
        webschedule.loadUrl("https://bustimetable.lk/tangalle-to-makumbura-highway-bus-timetable/"); //linked to web site



        // Add Navigation
        BottomNavigationView bottomNavigationView = findViewById(R.id.bottomNavigationView);
        bottomNavigationView.setSelectedItemId(R.id.on_going);

        bottomNavigationView.setOnItemSelectedListener(item -> {

            if (item.getItemId() == R.id.on_going) {
                return true;
            } else if (item.getItemId() == R.id.location) {
                startActivity(new Intent(getApplicationContext(), LocationActivity.class));
                finish();
                return true;

            } else if (item.getItemId() == R.id.start) {
                startActivity(new Intent(getApplicationContext(), StartActivity.class));
                finish();
                return true;

            } else if (item.getItemId() == R.id.about) {
                startActivity(new Intent(getApplicationContext(), AboutActivity.class));
                finish();
                return true;


            } else if (item.getItemId() == R.id.notice) {
                startActivity(new Intent(getApplicationContext(), NoticeActivity.class));
                finish();
                return true;
            }
            return true;

        });

    }
}