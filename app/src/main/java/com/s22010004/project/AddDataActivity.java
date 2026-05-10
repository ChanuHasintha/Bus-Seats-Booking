package com.s22010004.project;

import android.app.TimePickerDialog;
import android.content.Intent;
import android.database.Cursor;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;

import java.util.Calendar;

public class AddDataActivity extends AppCompatActivity {
    DatabaseHelper myDb;

    FirebaseAuth firebaseAuth;

    EditText editTextName, editTextStartStand, editTextEndStand, editTextEndTime, editTextStartTime, editTextContact ,editTextUpAndDelete;
    Button btnSave, btnView, btnUpdate, btnDelete;

    String operatorId;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_data);

        // find database
        myDb = new DatabaseHelper(this);

        //checks operator logged in and store operator_id
        firebaseAuth = FirebaseAuth.getInstance();

        //getting current user logged in with firebaseAuth
        FirebaseUser user = firebaseAuth.getCurrentUser();
        //check current user is not null
        if (user != null) {
            //get operator_id logged in user and storing to operatorId column in infor_table
            operatorId = user.getUid();
        }


        // find EditText and Button
        editTextName = findViewById(R.id.editTextName);
        editTextStartStand = findViewById(R.id.editTextStartStand);
        editTextEndStand = findViewById(R.id.editTextEndStand);
        editTextStartTime = findViewById(R.id.editTextStartTime);
        editTextEndTime = findViewById(R.id.editTextEndTime);
        editTextContact = findViewById(R.id.editTextContact);
        editTextUpAndDelete = findViewById(R.id.editTextUpAndDelete);
        btnSave = findViewById(R.id.btnSave);
        btnView = findViewById(R.id.btnView);
        btnUpdate = findViewById(R.id.btnUpdate);
        btnDelete = findViewById(R.id.btnDelete);


        // call methods
        insertData(); //call insert method
        allView(); //call view all method
        updateData(); //call update method
        deleteData(); //call delete method

        // show time picker dialog
        editTextStartTime.setOnClickListener(v -> showTimePickerDialog(editTextStartTime));
        editTextEndTime.setOnClickListener(v -> showTimePickerDialog(editTextEndTime));
    }

    // insert to bus information
    public void insertData() {
        btnSave.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                //getting current user logged in firebaseAuth
                FirebaseUser user = firebaseAuth.getCurrentUser();
                // checking if the current user is not null
                if (user != null) {
                    //get operator id from database
                    String operatorId = myDb.getOperatorId();
                    //checking operator_id null or empty
                    if (operatorId == null || operatorId.isEmpty()){
                        //display toast message invalide operator Id
                        Toast.makeText(AddDataActivity.this, "Invalid operator ID", Toast.LENGTH_LONG).show();
                        return;
                    }

                    //insert to data in the database
                    boolean isInsertData = myDb.insertData(editTextName.getText().toString(), editTextStartStand.getText().toString(),
                            editTextEndStand.getText().toString(), editTextStartTime.getText().toString(),
                            editTextEndTime.getText().toString(), editTextContact.getText().toString(), operatorId);


                    //checking insert data is successful or not
                    if (isInsertData) {

                        //insert successful toast message
                        Toast.makeText(AddDataActivity.this, "Data Inserted Successfully", Toast.LENGTH_LONG).show();
                    } else {
                        //insert not successful message
                        Toast.makeText(AddDataActivity.this, "Data Not Inserted Successfully", Toast.LENGTH_LONG).show();
                        //error message debugging part
                        Log.e("InsertError", "Failed to insert data into infor_table");
                    }
                }else {
                    //Displaying a toast message indicating that the user is not authenticated
                    Toast.makeText(AddDataActivity.this, "User not authenticated", Toast.LENGTH_LONG).show();

                }

                // Move to the insert data addInformation data UI display to inserting data
                String name = editTextName.getText().toString();
                String start = editTextStartStand.getText().toString();
                String end = editTextEndStand.getText().toString();
                String startTime = editTextStartTime.getText().toString();
                String endTime = editTextEndTime.getText().toString();
                String contact = editTextContact.getText().toString();

                //navigation to AddInformation UI show operator insert data this UI
                Intent intent = new Intent(AddDataActivity.this, AddInformationActivity.class);
                intent.putExtra("name", name);
                intent.putExtra("start_stand", start);
                intent.putExtra("end_stand", end);
                intent.putExtra("start_time", startTime);
                intent.putExtra("end_time", endTime);
                intent.putExtra("contact", contact);
                startActivity(intent);
            }
        });
    }

    // all view to insert data
    public void allView() {
        btnView.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                //get all insert data to database
                Cursor results = myDb.getAllData();
                //count is 0 send error message no data found
                if (results.getCount() == 0) {
                    showMassage("Error Message:", "No Data Found");
                    return;
                }

                //store buffer to retrieve data
                StringBuffer buffer = new StringBuffer();
                //set results
                while (results.moveToNext()) {
                    //appending to the data row one by one
                    buffer.append("Name: " + results.getString(0) + "\n");
                    buffer.append("Start Stand: " + results.getString(1) + "\n");
                    buffer.append("End Stand: " + results.getString(2) + "\n");
                    buffer.append("Start Time: " + results.getString(3) + "\n");
                    buffer.append("End Time: " + results.getString(4) + "\n");
                    buffer.append("Contact: " + results.getString(5) + "\n\n");
                }

                //display data stored in the buffer using show message method
                showMassage("List of Data:", buffer.toString());
            }
        });
    }

    // show message alertDialog use all view and update view
    public void showMassage(String title, String message) {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setCancelable(true); // click back button exit showing
        builder.setTitle(title); //setting the title to dialog
        builder.setMessage(message); //setting the message to dialog
        builder.show(); // showing dialog
    }

    // Update to inset data
    public void updateData() {
        btnUpdate.setOnClickListener(v -> {
            // Extract values from EditText fields
            String oldName = editTextUpAndDelete.getText().toString();
            String newName = editTextName.getText().toString();
            String startStand = editTextStartStand.getText().toString();
            String endStand = editTextEndStand.getText().toString();
            String startTime = editTextStartTime.getText().toString();
            String endTime = editTextEndTime.getText().toString();
            String contact = editTextContact.getText().toString();

            // Call the database helper to update the data
            boolean isUpdate = myDb.updateData(oldName, newName, startStand, endStand, startTime, endTime, contact, operatorId);

            // checking the update was successful or not
            if (isUpdate) {
                // update successful message
                Toast.makeText(AddDataActivity.this, "Data Updated", Toast.LENGTH_LONG).show();
                viewUpdatedData(newName);
            } else {
                //update not successful message
                Toast.makeText(AddDataActivity.this, "Data Not Updated", Toast.LENGTH_LONG).show();
            }
        });
    }

    // delete insert data
    public void deleteData() {
        btnDelete.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                //put delete row identify to bus_name
                Integer deleteDatarows = myDb.deleteData(editTextUpAndDelete.getText().toString());
                //checking to data delete or not
                if (deleteDatarows > 0)
                    //delete successful message
                    Toast.makeText(AddDataActivity.this, "Data Deleted", Toast.LENGTH_LONG).show();
                else
                    //delete not successful message
                    Toast.makeText(AddDataActivity.this, "Data Not Deleted", Toast.LENGTH_LONG).show();
            }
        });
    }

    // View Updated Data
    public void viewUpdatedData(String name) {
        //identify to bus_name new view to update data
        Cursor result = myDb.getSpecificData(name);
        //count is 0 show error message no data found
        if (result.getCount() == 0) {
            showMassage("Error Message:", "No Data Found");
            return;
        }
        //store the buffer to update all data
        StringBuffer buffer = new StringBuffer();
        while (result.moveToNext()) {
            //appending to the data row one by one
            buffer.append("Name: " + result.getString(0) + "\n");
            buffer.append("Start Stand: " + result.getString(1) + "\n");
            buffer.append("End Stand: " + result.getString(2) + "\n");
            buffer.append("Start Time: " + result.getString(3) + "\n");
            buffer.append("End Time: " + result.getString(4) + "\n");
            buffer.append("Contact: " + result.getString(5) + "\n\n");
        }

        // view update data
        showMassage("Updated Data:", buffer.toString());
    }



    // show time picker  dialog
    private void showTimePickerDialog(EditText editText) {
        Calendar calendar = Calendar.getInstance(); //get current time
        int hour = calendar.get(Calendar.HOUR_OF_DAY); //set current hour of the day in the calender
        int minute = calendar.get(Calendar.MINUTE); // set current minutes from the calender

        //create timePicker
        TimePickerDialog timePickerDialog = new TimePickerDialog(
                this,
                (view, hourOfDay, minute1) -> {
                    Calendar selectedTime = Calendar.getInstance(); //create new calender to set the selected time
                    selectedTime.set(Calendar.HOUR_OF_DAY, hourOfDay); // set the selected to hour in calender
                    selectedTime.set(Calendar.MINUTE, minute1); //set the selected minute in calender
                    //format to 12 hours format AM and PM
                    String formattedTime = android.text.format.DateFormat.format("hh:mm a", selectedTime).toString();
                    //set the formatted time to editText
                    editText.setText(formattedTime);

                },
                hour, // Initial hour to display in the time picker
                minute, // Initial minute to display in the time picker
                false // time picker should ise 24hour mode
        );
        //show the TimePickerDialog to the user
        timePickerDialog.show();
    }
}
