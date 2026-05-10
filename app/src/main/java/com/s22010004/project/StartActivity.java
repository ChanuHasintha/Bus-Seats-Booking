package com.s22010004.project;


import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.ButtonBarLayout;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.google.android.material.bottomnavigation.BottomNavigationMenuView;
import com.google.android.material.bottomnavigation.BottomNavigationView;
import com.google.android.material.color.utilities.Variant;
import com.s22010004.project.R;


public class StartActivity extends AppCompatActivity {

    private Button btnStart;

    private ImageView btnBack;
    private ImageView imgCloud;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_start);


        // find id button , image
        btnStart=findViewById(R.id.btnStart);
        imgCloud=findViewById(R.id.imgCloud);
        btnBack = findViewById(R.id.btnBack);


// Connected to Search UI
        btnStart.setOnClickListener(v -> startActivity(new Intent(StartActivity.this, SearchActivity.class)));

        // Connected to Temparature UI
        imgCloud.setOnClickListener(v -> startActivity(new Intent(StartActivity.this, TemparatureActivity.class)));

        //connected to Main UI
        btnBack.setOnClickListener(v -> startActivity(new Intent(StartActivity.this, MainActivity.class)));

// Add Navigation
        BottomNavigationView bottomNavigationView = findViewById(R.id.bottomNavigationView);
        bottomNavigationView.setSelectedItemId(R.id.start);

        bottomNavigationView.setOnItemSelectedListener(item -> {

            if (item.getItemId() == R.id.start) {
                return true;
            } else if (item.getItemId() == R.id.location) {
                startActivity(new Intent(getApplicationContext(), LocationActivity.class));
                finish();
                return true;

            } else if (item.getItemId() == R.id.on_going) {
                startActivity(new Intent(getApplicationContext(), OnGoingActivity.class));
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













