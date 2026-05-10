package com.s22010004.project;

import android.content.ActivityNotFoundException;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.google.android.material.bottomnavigation.BottomNavigationView;

public class LocationActivity extends AppCompatActivity {

    private EditText editTextFrom;
    private EditText editTextTo;
    private Button btnLocationSearch;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_location);

        //find id editText , button
        editTextFrom = findViewById(R.id.editTextFrom);
        editTextTo = findViewById(R.id.editTextTo);
        btnLocationSearch = findViewById(R.id.btnLocationSearch);


        //Searching button
        btnLocationSearch.setOnClickListener(v -> {
            String startingPoint = editTextFrom.getText().toString(); //input start location
            String endPoint = editTextTo.getText().toString(); // input end location


            //check if the start location and end location is empty
            if (startingPoint.equals("") || endPoint.equals("")){
                // empty of this fields show this toast message
                Toast.makeText(this, "Enter starting point and end pont",
                        Toast.LENGTH_LONG).show();
            } else {

                //if both startingPoint and endPoint are provided, call the getPath method with these parameters
                getPath(startingPoint, endPoint);

            }
        });

        //Add Navigation
        BottomNavigationView bottomNavigationView = findViewById(R.id.bottomNavigationView);
        bottomNavigationView.setSelectedItemId(R.id.location);

        bottomNavigationView.setOnItemSelectedListener(item -> {

            if (item.getItemId() == R.id.location) {
                return true;
            } else if (item.getItemId() == R.id.start) {
                startActivity(new Intent(getApplicationContext(), com.s22010004.project.StartActivity.class));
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

    // Google map connected part

    //use getpath method startPoint and endPoint as parameters
    private void getPath(String startingPoint , String endPoint){
        try {
            //create a URI for Google Maps directions with the starting and ending points
            Uri uri = Uri.parse("https://www.google.com/maps/dir/" + startingPoint + "/" + endPoint);
            Intent intent = new Intent(Intent.ACTION_VIEW, uri); //create intent view URI
            intent.setPackage("com.google.android.apps.maps"); //set the intent to specifically use Google Maps app
            startActivity(intent); //start intent activity
        } catch (ActivityNotFoundException exception) {

            //If Google Maps app is not found, create a URI for the Google Maps app on the Play Store
            Uri uri = Uri.parse("https://play.google.com/store/apps/details?id=com.google.android.apps.maps&hl=en&gl=US");
            Intent intent = new Intent(Intent.ACTION_VIEW, uri); //crete intent view the URI for the play store
            intent.setFlags(Intent.FLAG_ACTIVITY_CLEAR_TASK); //set flags to clear the task
            startActivity(intent); //start activity with the intent play store
        }
    }

}