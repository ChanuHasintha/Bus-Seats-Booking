package com.s22010004.project;

import android.content.Intent;
import android.database.Cursor;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import com.google.android.material.bottomnavigation.BottomNavigationView;

public class NoticeActivity extends AppCompatActivity {

   // Button buttonShowAllNotices;
    DatabaseHelper myDb;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_notice);

       // buttonShowAllNotices = findViewById(R.id.buttonShowAllNotices);

        //intent to database
        myDb = new DatabaseHelper(this);

        // Add Navigation
        BottomNavigationView bottomNavigationView = findViewById(R.id.bottomNavigationView);
        bottomNavigationView.setSelectedItemId(R.id.notice);

        bottomNavigationView.setOnItemSelectedListener(item -> {
            if (item.getItemId() == R.id.notice) {
                return true;
            } else if (item.getItemId() == R.id.location) {
                startActivity(new Intent(getApplicationContext(), LocationActivity.class));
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
            } else if (item.getItemId() == R.id.start) {
                startActivity(new Intent(getApplicationContext(), StartActivity.class));
                finish();
                return true;
            }
            return true;
        });

        // Call method to show all notices
        showAllNotices();
    }

    // Method to fetch and display all notices
    public void showAllNotices() {
        //retrieve to notices for database
        Cursor cursor = myDb.getNotices();

        // to accumulate to notice text StringBuilder
        StringBuilder noticeText = new StringBuilder();

        //check if the cursor is not null or has at least one row
        if (cursor != null && cursor.moveToFirst()) {
            do {
                int noticeId = cursor.getInt(cursor.getColumnIndex(DatabaseHelper.NOTICE_COL_1)); //get id current cursor row
                String busName = cursor.getString(cursor.getColumnIndex(DatabaseHelper.NOTICE_COL_2)); // get bus name current cursor row
                String notice = cursor.getString(cursor.getColumnIndex(DatabaseHelper.NOTICE_COL_3)); //get notice current cursor row

                //append the notice details to the StringBuilder
                noticeText.append("Notice ID: ").append(noticeId)
                        .append("\nBus Name: ").append(busName)
                        .append("\nNotice: ").append(notice)
                        .append("\n\n");
            } while (cursor.moveToNext()); //move to the next row in the cursor

            cursor.close(); //close the cursor to release resources
        }

        // Display notices in a TextView or handle as needed
        TextView textViewNotices = findViewById(R.id.textViewNotices);
        textViewNotices.setText(noticeText.toString());
    }
}
