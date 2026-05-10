package com.s22010004.project;

import androidx.appcompat.app.AppCompatActivity;

import android.app.TimePickerDialog;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.Toast;

import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;

import java.util.Calendar;

public class BookingActivity extends AppCompatActivity {

    private EditText editTextUserName, editTextContactNum, editTextEmail, editTextSeats;
    private Button btnBooking;
    private DatabaseHelper myDb;
    private ImageView btnBack;
    private int inforId;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_booking);

        //Initialize DatabaseHelper
        myDb = new DatabaseHelper(this);

        //find id editText , button
        editTextUserName = findViewById(R.id.editTextEnterUserName);
        editTextContactNum = findViewById(R.id.editTextEnterUserContactNum);
        editTextEmail = findViewById(R.id.editTextEnterUserEmail);
        editTextSeats = findViewById(R.id.editTextSeats);
        btnBooking = findViewById(R.id.btnBookingDone);
        btnBack = findViewById(R.id.btnBack);

        //navigation to this UI to searchActivity
        btnBack.setOnClickListener(v -> startActivity(new Intent(BookingActivity.this, SearchActivity.class)));


        //retrieve the string extra "infor_id" from the intent that started this activity
        String inforIdStr = getIntent().getStringExtra("infor_id");

        // check retrieved null or empty
        if (inforIdStr == null || inforIdStr.isEmpty()) {

            //if infor_id invalid show this toast message
            Toast.makeText(this, "Invalid infor ID", Toast.LENGTH_SHORT).show();
            finish();
            return;
        }

        //if infor_id valid parse int inforId and assign variable inforId
        inforId = Integer.parseInt(inforIdStr);



        // insert data booking database
        btnBooking.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                //user input from EditText fields
                String userName = editTextUserName.getText().toString().trim();
                String contactNum = editTextContactNum.getText().toString().trim();
                String email = editTextEmail.getText().toString().trim();
                String seatsStr = editTextSeats.getText().toString().trim();


                //checking required field are empty
                if (TextUtils.isEmpty(userName) || TextUtils.isEmpty(contactNum) || TextUtils.isEmpty(email) || TextUtils.isEmpty(seatsStr)) {

                    // if any field is empty show this message
                    Toast.makeText(BookingActivity.this, "Please fill in all fields", Toast.LENGTH_SHORT).show();
                } else {

                    //if all field are filled parse seatsStr is an integer
                    int seats = Integer.parseInt(seatsStr);


                    //insert booking details local database
                    boolean isInserted = myDb.insertBooking(userName, contactNum, email, seats, inforId);
                    if (isInserted) {
                        // booking is successful show thi toast message
                        Toast.makeText(BookingActivity.this, "Booking successful", Toast.LENGTH_SHORT).show();

                    } else {
                        //booking is not successful show this toast message
                        Toast.makeText(BookingActivity.this, "Failed to book", Toast.LENGTH_SHORT).show();
                    }


                }


            }
        });
    }

}
















