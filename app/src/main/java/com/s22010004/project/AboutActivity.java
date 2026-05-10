package com.s22010004.project;

import android.content.Intent;
import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import com.google.android.material.bottomnavigation.BottomNavigationView;

import com.google.android.material.bottomnavigation.BottomNavigationView;
public class AboutActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_about);

        //Navigation Part
        BottomNavigationView bottomNavigationView = findViewById(R.id.bottomNavigationView);
        bottomNavigationView.setSelectedItemId(R.id.about);

        bottomNavigationView.setOnItemSelectedListener(item -> {

            if (item.getItemId() == R.id.about) {
                return true;
            } else if (item.getItemId() == R.id.location) {
                startActivity(new Intent(getApplicationContext(), LocationActivity.class));
                finish();
                return true;

            } else if (item.getItemId() == R.id.on_going) {
                startActivity(new Intent(getApplicationContext(), OnGoingActivity.class));
                finish();
                return true;

            } else if (item.getItemId() == R.id.start) {
                startActivity(new Intent(getApplicationContext(), StartActivity.class));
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

