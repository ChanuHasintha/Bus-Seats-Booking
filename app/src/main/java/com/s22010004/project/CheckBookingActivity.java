package com.s22010004.project;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.database.Cursor;
import android.net.Uri;
import android.nfc.Tag;
import android.os.Bundle;
import android.provider.ContactsContract;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ListView;
import android.widget.TextView;
import android.widget.Toast;




import java.util.ArrayList;

public class CheckBookingActivity extends AppCompatActivity {


    private ImageView btnBack;
    private LinearLayout bookingsContainer;
    private DatabaseHelper myDb;

    private ArrayList<AddBooking> bookingList;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_check_booking);

        //find id by libearLayoyt , button
        bookingsContainer = findViewById(R.id.bookingsContainer);
        btnBack = findViewById(R.id.btnBack);


        // Retrieve the operatorId from the intent
        int operatorId = getIntent().getIntExtra("operator_id", -1);

        //Initialize DatabaseHelper
        myDb = new DatabaseHelper(this);


        //check if operatorId is valid
        if (operatorId != -1) {
            //create new ArrayList to store booking data
            bookingList = new ArrayList<>();
            //call to displayBookings method to display booking for current operatorId
            displayBookings(operatorId);

        } else {
            //incorrect operatorId show error massage tp invalid operator Id
            Toast.makeText(this, "Invalid operator ID", Toast.LENGTH_SHORT).show();

        }


        //connect to AddInformation UI using btn back button
        btnBack.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                //navigation to this UI to AddInformation UI
                Intent intent = new Intent(CheckBookingActivity.this,AddInformationActivity.class);
                // Adding operatorId as an extra to the intent for passing to the next activity
                intent.putExtra("operator_id" , operatorId);
                startActivity(intent);
            }
        });


    }

    //method to displayBooking for a given operatorId
    private void displayBookings(int operatorId){
        //retrieve bookings form database for the operatorId
        Cursor cursor = myDb.getBookingsForOperator(operatorId);

        //check if there are not booking
        if (cursor.getCount() == 0){
            //show the message have not to booking found
            Toast.makeText(this, "No Booking", Toast.LENGTH_SHORT).show();
            return;
        }


        //cursor to retrieve booking details
        while (cursor.moveToNext()) {
            //extract booking details from cursor
            String userName = cursor.getString(cursor.getColumnIndexOrThrow("User_Name"));
            String contactNumber = cursor.getString(cursor.getColumnIndexOrThrow("Contact_Num"));
            String email = cursor.getString(cursor.getColumnIndexOrThrow("User_email"));
            String seats = cursor.getString(cursor.getColumnIndexOrThrow("Seats"));

            //create a new AddBooking object with retrieved details
            AddBooking booking = new AddBooking( userName, contactNumber, email, seats);
            //add the booking object to booking list
            bookingList.add(booking);

            // call the addBookingToLayout method to add booking details to layout UI
            addBookingToLayout(booking);


        }
        cursor.close();

    }


    //method to abbBookingToLayout add booking details to the UI layout
    private void addBookingToLayout( AddBooking booking) {

        // Inflate the booking item layout
        LayoutInflater inflater = LayoutInflater.from(this);
        View bookingView = inflater.inflate(R.layout.booking_item, null);

        // Find and set the views for the booking details
        TextView userNameView = bookingView.findViewById(R.id.userName);
        TextView contactNumberView = bookingView.findViewById(R.id.contactNumber);
        TextView emailView = bookingView.findViewById(R.id.email);
        TextView seatsView = bookingView.findViewById(R.id.seats);
        Button btnConform = bookingView.findViewById(R.id.btnConform);

        // Set the text for each booking detail
        userNameView.setText("User Name: " + booking.getUserName());
        contactNumberView.setText("Contact Number: " + booking.getContactNumber());
        emailView.setText("Email: " + booking.getEmail());
        seatsView.setText("Seats: " + booking.getSeats());


        // send conform email to user
        btnConform.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                //send confirmation email to the user clicking after btnConform button
                sendEmail(booking.getEmail()); // get the user email

            }
        });


        // Add the booking view to the bookings container
        bookingsContainer.addView(bookingView);
    }




    // method to send an email to the user
    public void sendEmail(String userEmail){
        // Log a debug message to indicate that sendEmail method is called
        Log.d("CheckBookingActivity", "sendEmail");

        //define to the recipient email addresses
        String[] TO_EMAILS = {userEmail};
        //define the carbon copy addresses
        String[] CC = {"hdeprivebapp@gmail.com"};
        //define to the blind carbon copy addresses
        String[] BCC = {"hdeprivebapp@gmail.com"};


        //Create an intent for sending an email
        Intent intent = new Intent(Intent.ACTION_SENDTO);

        //set the data for the intent as mailto URI
        intent.setData(Uri.parse("mailto:"));

        //add the recipient email addresses to the intent
        intent.putExtra(Intent.EXTRA_EMAIL, TO_EMAILS);

        //add to the cc email addresses to the intent
        intent.putExtra(Intent.EXTRA_CC, CC);

        //add to the bcc email addresses to the intent
        intent.putExtra(Intent.EXTRA_BCC, BCC);

        
        //add to subject of the email
        intent.putExtra(Intent.EXTRA_SUBJECT, "Booking Details");
        //add the body text of the email
        intent.putExtra(Intent.EXTRA_TEXT, "Your Booking is successful. Thank you");

        // Start an activity to let the user choose an email client to send the email
        startActivity(Intent.createChooser(intent, "choose one"));


    }


}