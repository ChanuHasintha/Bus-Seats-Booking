package com.s22010004.project;


import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;

import com.s22010004.project.R;

public class MainActivity extends AppCompatActivity {
    private Button btnUser;
    private Button btnOperator;

    private ImageView setting;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        //Connected to start UI
        btnUser=findViewById(R.id.btnSearch);
        btnUser.setOnClickListener(v -> startActivity(new Intent(MainActivity.this,StartActivity.class)));

        //Connected to SingIn UI
        btnOperator=findViewById(R.id.btnOperator);
        btnOperator.setOnClickListener(v -> startActivity(new Intent(MainActivity.this, SingInActivity.class)));

        //Connected to SettingActivity UI
        setting=findViewById(R.id.setting);
        setting.setOnClickListener(v -> startActivity(new Intent(MainActivity.this, SettingActivity.class)));
    }


}