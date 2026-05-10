package com.s22010004.project;

import android.content.Intent;
import android.database.Cursor;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.floatingactionbutton.FloatingActionButton;


public class AddInformationActivity extends AppCompatActivity {

    RecyclerView recyclerView;
    FloatingActionButton btnAddButton;
    Button btnBookingCheck;
    Button btnAddNotice;

    ImageView btnBack;


    TextView textViewName , textViewStart , textViewEnd ,textViewStartTime,textViewEndTime, textViewCont ;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_information);


//find id button , textiew
        recyclerView = findViewById(R.id.recyclerView);
        btnAddButton = findViewById(R.id.btnAddButton);
        btnAddNotice = findViewById(R.id.btnAddNotice);

        textViewName = findViewById(R.id.textViewName);
        textViewStart = findViewById(R.id.textViewStart);
        textViewEnd = findViewById(R.id.textViewEnd);
        textViewStartTime = findViewById(R.id.textViewStartTime);
        textViewEndTime = findViewById(R.id.textViewEndTime);
        textViewCont = findViewById(R.id.textViewCont);
        btnBookingCheck = findViewById(R.id.btnBookingCheck);

        btnBack = findViewById(R.id.btnBack);
        //back button naigation to this activity to MainActivity
        btnBack.setOnClickListener(v -> startActivity(new Intent(AddInformationActivity.this, MainActivity.class)));



        // set insert data show to
        String name = getIntent().getStringExtra("name");
        String start_stand = getIntent().getStringExtra("start_stand");
        String end_stand = getIntent().getStringExtra("end_stand");
        String start_time = getIntent().getStringExtra("start_time");
        String end_time = getIntent().getStringExtra("end_time");
        String contact = getIntent().getStringExtra("contact");

        textViewName.setText(name);
        textViewStart.setText(start_stand);
        textViewEnd.setText(end_stand);
        textViewStartTime.setText(start_time);
        textViewEndTime.setText(end_time);
        textViewCont.setText(contact);


        // get operatorId to identify logged in operator
        int operatorId = getIntent().getIntExtra("operator_id", -1);

        // connect to checkBooking UI
        btnBookingCheck.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                //navigation to the this UI to CheckBooking UI
                Intent intent = new Intent(AddInformationActivity.this, CheckBookingActivity.class);
                // Adding operatorId as an extra to the intent for passing to the next activity
                intent.putExtra("operator_id" , operatorId);
                startActivity(intent);
            }
        });

        // Navigatin to this UI to AddData UI
        btnAddButton.setOnClickListener(v -> startActivity(new Intent(AddInformationActivity.this, AddDataActivity.class)));

        // Navigation to this UI to AddNotice UI
        btnAddNotice.setOnClickListener(v -> startActivity(new Intent(AddInformationActivity.this, AddNoticeActivity.class)));



    }
}