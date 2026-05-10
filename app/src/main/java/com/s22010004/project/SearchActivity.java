package com.s22010004.project;

import android.app.TimePickerDialog;
import android.content.Intent;
import android.database.Cursor;
import android.database.DatabaseUtils;
import android.os.Bundle;
import android.util.Log;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.Calendar;

public class SearchActivity extends AppCompatActivity {

    private Button btnSearch;

    private ImageView btnBack;

    private EditText editTextUserStartTime, editTextUserEndStand ;

    DatabaseHelper myDb;
    String startTime, endStand;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_search);

        // find  editText and button
        editTextUserStartTime = findViewById(R.id.editTextUserStartTime);
        editTextUserEndStand= findViewById(R.id.editTextUserEndStand);
        btnSearch = findViewById(R.id.btnSearch);
        btnBack = findViewById(R.id.btnBack);

        // navigation this UI to StartActivity UI
        btnBack.setOnClickListener(v -> startActivity(new Intent(SearchActivity.this, StartActivity.class)));

        //find database
        myDb = new DatabaseHelper(this);

        //show the time pick dialog when editText
        editTextUserStartTime.setOnClickListener(v -> showTimePickerDialog());

        btnSearch.setOnClickListener(v -> {
            String startTime = editTextUserStartTime.getText().toString(); //input startTime
            String endStand = editTextUserEndStand.getText().toString(); //input endStand

            //checking if empty the field  to startTime and endStand
            if (startTime.isEmpty() || endStand.isEmpty()){
                // is empty show this toast message
                Toast.makeText(this, "Please Enter the details", Toast.LENGTH_SHORT).show();
            }else {

                // connected to bookingInformation UI
                Intent intent = new Intent(SearchActivity.this, BookingInfoActivity.class);
                intent.putExtra("start_time", startTime); // pass start_time next activity
                intent.putExtra("end_stand", endStand); //pass end_stand next activity
                startActivity(intent);
            }
        });






    }
     // show time picker  dialog
    private void showTimePickerDialog() {
        Calendar calendar = Calendar.getInstance();
        int hour = calendar.get(Calendar.HOUR_OF_DAY); //get current hour
        int minute = calendar.get(Calendar.MINUTE); //get current minute

        TimePickerDialog timePickerDialog = new TimePickerDialog(
                this,
                (view, hourOfDay, minute1) -> {
                    Calendar selectedTime = Calendar.getInstance(); //get instance set time
                    selectedTime.set(Calendar.HOUR_OF_DAY, hourOfDay); //set hour
                    selectedTime.set(Calendar.MINUTE, minute1); //set minutes
                    String formattedTime = android.text.format.DateFormat.format("hh:mm a", selectedTime).toString(); // only 24 hour
                    editTextUserStartTime.setText(formattedTime); // set time to string
                },
                hour,
                minute,
                false
        );
        timePickerDialog.show();
    }

}