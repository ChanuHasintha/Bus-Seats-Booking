package com.s22010004.project;

import android.content.Intent;
import android.database.Cursor;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.ListView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.bottomnavigation.BottomNavigationView;

import java.util.ArrayList;

public class BookingInfoActivity extends AppCompatActivity {

    private ListView listView;
    private ArrayList<String> busDetailsList;
    private ArrayList<String> busIdList; // To store the Infor_Id
    private ArrayAdapter<String> adapter;
    private DatabaseHelper myDb;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_booking_info);


        //find id listView
        listView = findViewById(R.id.listViewBusDetails);

        //Initialize DatabaseHelper
        myDb = new DatabaseHelper(this);

        // Initialize the list to store Infor_Id
        busDetailsList = new ArrayList<>();
        busIdList = new ArrayList<>();

        // Get the search parameters from the intent
        String startTime = getIntent().getStringExtra("start_time"); //get destination start_time
        String endStand = getIntent().getStringExtra("end_stand"); //get destination end_stand


        // Log the intent extras for debugging purposes, specifically the start time and end stand values
        Log.d("BookingInfoActivity", "Intent extras - Start Time: " + startTime + ", End Stand: " + endStand);




        // Retrieve the filtered data from the database based on start time and end stand
        Cursor res = myDb.getFilteredData(startTime, endStand);


        // Check if the result cursor is empty (no matching bus found)
        if (res.getCount() == 0) {

            // no matching buses show no matching bus found toast meassage
            Toast.makeText(this, "No matching bus found", Toast.LENGTH_SHORT).show();
            return;
        }


        //The result cursor to process each matching bus record
        while (res.moveToNext()) {

            //string with the bus details
            String busDetails = "Name: " + res.getString(1) + "\nContact: " + res.getString(6) +
                    "\nStart Stand: " + res.getString(2) + "\nEnd Stand: " + res.getString(3) +
                    "\nStart Time: " + res.getString(4) + "\nEnd Time: " + res.getString(5);

            //add the bus details string to the busDetailsList
            busDetailsList.add(busDetails);

            //add the bus infor_id to the bus list
            busIdList.add(res.getString(0));
        }


        // Create an ArrayAdapter to display the bus details in a ListView
        adapter = new ArrayAdapter<>(this, android.R.layout.simple_list_item_1, busDetailsList);

        // Set the adapter to the ListView to display the bus details
        listView.setAdapter(adapter);


        //set an item click listener for the ListView
        listView.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> parent, View view, int position, long id) {

                // Get the selected Infor_Id based on the clicked position
                String selectedInforId = busIdList.get(position);

                //Navigation this UI to BookingActivity UI
                Intent intent = new Intent(BookingInfoActivity.this, BookingActivity.class);
               //Pass the selected Infor_Id to BookingActivity using the intent
                intent.putExtra("infor_id", selectedInforId);

                // Pass the operator ID to BookingActivity using the intent
                intent.putExtra("operator_id", myDb.getOperatorId());
                startActivity(intent);

            }
        });




        //Add Navigation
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
