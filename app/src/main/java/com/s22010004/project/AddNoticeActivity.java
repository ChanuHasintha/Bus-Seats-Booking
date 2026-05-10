package com.s22010004.project;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.database.Cursor;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.Toast;

public class AddNoticeActivity extends AppCompatActivity {

    DatabaseHelper myDb;
    EditText editTextAddBusName, editTextTextMultiLine, editTextNoticeUPandDEL;
    Button btnAddNotice, btnViewNotice, btnDeleteNotice, btnUpdateNotice;

    ImageView btnBack;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_notice);

        // find the database helper
        myDb = new DatabaseHelper(this);

        //find the button and editText
        editTextAddBusName = findViewById(R.id.editTextAddBusName);
        editTextTextMultiLine = findViewById(R.id.editTextTextMultiLine);
        editTextNoticeUPandDEL = findViewById(R.id.editTextNoticeUPandDEL);
        btnAddNotice = findViewById(R.id.btnAddNotice);
        btnViewNotice = findViewById(R.id.btnViewNotice);
        btnDeleteNotice = findViewById(R.id.btnDeleteNotice);
        btnUpdateNotice = findViewById(R.id.btnUpdateNotice);
        btnBack= findViewById(R.id.btnBack);


        // navigation to AddInformation UI
        btnBack.setOnClickListener(v -> startActivity(new Intent(AddNoticeActivity.this, AddInformationActivity.class)));

        // call to methods
        insertNotice(); // call insert method
        getNotices(); // call all view method
        updateNotice(); //call update method
        deleteNotice(); //call delete method



    }

    //insert to data notice_table
    public void insertNotice(){
        btnAddNotice.setOnClickListener(
                new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {
                        String busName = editTextAddBusName.getText().toString(); //input to bus name
                        String notice = editTextTextMultiLine.getText().toString(); // input to notice


                        // checking if busName and notice is empty
                        if (TextUtils.isEmpty(busName) || TextUtils.isEmpty(notice)) {
                            // show toast massage fill to all fields
                            Toast.makeText(AddNoticeActivity.this, "Please enter all the fields", Toast.LENGTH_SHORT).show();
                            return;
                        }

                        //insert to notice into database
                        boolean isInserted = myDb.insertNotice(busName, notice);

                        //check insert is successful or not
                        if (isInserted)
                            // insert successful message
                            Toast.makeText(AddNoticeActivity.this, "Notice Added", Toast.LENGTH_LONG).show();
                        else
                            //not insert successful message
                            Toast.makeText(AddNoticeActivity.this, "Notice Not Added", Toast.LENGTH_LONG).show();
                    }



                }
        );
    }


    // all view to add notices
    public void getNotices(){
        btnViewNotice.setOnClickListener(
                new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {
                        Cursor res = myDb.getNotices();

                        //check to empty or not
                        if (res.getCount() == 0) {
                            // Show message empty cursor
                            showMessage("Error", "No notices found");
                            return;
                        }

                        //build to the output string
                        StringBuffer buffer = new StringBuffer();
                        while (res.moveToNext()) {
                            buffer.append("Notice ID: " + res.getString(0) + "\n"); //notice_id to tne buffer
                            buffer.append("Bus Name: " + res.getString(1) + "\n"); //notice_name to the buffer
                            buffer.append("Notice: " + res.getString(2) + "\n\n"); //notice to the buffer
                        }

                        // Show all data
                        showMessage("Notices", buffer.toString());


                    }
                }
        );
    }

    // update to insert notice
    public void updateNotice(){
        btnUpdateNotice.setOnClickListener(
                new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {
                        String noticeId = editTextNoticeUPandDEL.getText().toString(); //input id update to notice for identify to the update notice
                        String busName = editTextAddBusName.getText().toString(); //input to bus_name
                        String notice = editTextTextMultiLine.getText().toString(); //input to notice

                        //checking to the Id , bus_name and notice fields are empty
                        if (TextUtils.isEmpty(noticeId) || TextUtils.isEmpty(busName) || TextUtils.isEmpty(notice)) {

                            //show toast message to all fields are required
                            Toast.makeText(AddNoticeActivity.this, "Please enter Notice ID, Bus Name, and Notice", Toast.LENGTH_SHORT).show();
                            return;
                        }

                        // update to the notice in the database
                        int updated = myDb.updateNotice(Integer.parseInt(noticeId), busName, notice);

                        //checking to the update was successful or not
                        if (updated > 0) {

                            //update successful message
                            Toast.makeText(AddNoticeActivity.this, "Notice updated", Toast.LENGTH_SHORT).show();
                        } else {
                            //not update successful message
                            Toast.makeText(AddNoticeActivity.this, "Failed to update notice", Toast.LENGTH_SHORT).show();
                        }

                    }
                }
        );
    }

    // delete insert notice
    public void deleteNotice(){
        btnDeleteNotice.setOnClickListener(
                new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {

                        // get delete notice_id for identify to the delete notice
                        String noticeId = editTextNoticeUPandDEL.getText().toString();

                        // checking to the input to the noticeId
                        if (TextUtils.isEmpty(noticeId)) {

                            //show toast message to the not input to the notice_id
                            Toast.makeText(AddNoticeActivity.this, "Please enter Notice ID to delete", Toast.LENGTH_SHORT).show();
                            return;
                        }

                        //delete to the notice in database
                        int deleted = myDb.deleteNotice(Integer.parseInt(noticeId));

                        //checking to the delete successful or not
                        if (deleted > 0) {

                            // delete successful message
                            Toast.makeText(AddNoticeActivity.this, "Notice deleted", Toast.LENGTH_SHORT).show();
                        } else {

                            //delete not successful message
                            Toast.makeText(AddNoticeActivity.this, "Failed to delete notice", Toast.LENGTH_SHORT).show();
                        }


                        }
                    }

        );
    }


    //display a message in an AlterDialog ALL VIEW
    public void showMessage(String title, String message){
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setCancelable(true); //move to outside to click the back button
        builder.setTitle(title); //setting the title to dialog
        builder.setMessage(message); //setting the message to dialog
        builder.show(); // showing dialog
    }
}
