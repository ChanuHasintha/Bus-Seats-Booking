package com.s22010004.project;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import android.util.Log;

import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;

public class DatabaseHelper extends SQLiteOpenHelper {

    // bus information table
    public static final String DATABASE_NAME = "information.db";
    public static final String TABLE_NAME = "infor_table";
    public static final String Col_1 = "Id";
    public static final String Col_2 = "Name";
    public static final String Col_3 = "Start_Stand";
    public static final String Col_4 = "End_Stand";
    public static final String Col_5 = "Start_Time";
    public static final String Col_6 = "End_Time";
    public static final String Col_7 = "Contact";
    public static final String Col_8 = "Operator_Id";

    // Operator table
    public static final String OPERATOR_TABLE_NAME = "operator_table";
    public static final String OPERATOR_Col_1 = "Operator_Id";
    public static final String OPERATOR_Col_2 = "Email";
    public static final String OPERATOR_Col_3 = "Password";

    // Booking Table
    public static final String BOOKING_TABLE_NAME = "booking_table";
    public static final String BOOKING_Col_1 = "Booking_Id";
    public static final String BOOKING_Col_2 = "User_Name";
    public static final String BOOKING_Col_3 = "Contact_Num";
    public static final String BOOKING_Col_4 = "User_email";
    public static final String BOOKING_Col_5 = "Seats";
    public static final String BOOKING_Col_7 = "Infor_Id";
    public static final String BOOKING_Col_8 = "Is_Confirmed";

    // Notice Table
     public static final String NOTICE_TABLE_NAME = "notice_table";
     public static final String NOTICE_COL_1 = "Notice_Id";
     public static final String NOTICE_COL_2 = "Bus_Name";
     public static final String NOTICE_COL_3 = "Notice";

     //Final Database Version
    private static final int DATABASE_VERSION = 5;

    //create information.db database
    public DatabaseHelper(Context context) {
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
    }



    @Override
    public void onCreate(SQLiteDatabase db) {
        db.execSQL("CREATE TABLE " + TABLE_NAME +
                "(Id INTEGER PRIMARY KEY AUTOINCREMENT ,Name TEXT, Start_Stand TEXT, End_Stand TEXT, Start_Time TEXT, End_Time TEXT, Contact TEXT, Operator_Id INTEGER)");
        //create infor_table to adding bus details

        db.execSQL("CREATE TABLE " + OPERATOR_TABLE_NAME +
                "(Operator_Id INTEGER PRIMARY KEY AUTOINCREMENT , Email TEXT, Password TEXT)"); // create operator_table to record operator details

        db.execSQL("CREATE TABLE " + BOOKING_TABLE_NAME +
                "(Booking_Id INTEGER PRIMARY KEY AUTOINCREMENT , User_Name TEXT, Contact_Num TEXT,  User_email TEXT, Seats INTEGER, Infor_Id INTEGER, Is_Confirmed INTEGER DEFAULT 0, FOREIGN KEY(Infor_Id) REFERENCES infor_table(Id))");
        // create booking_table to adding user put booking informations

        db.execSQL("CREATE TABLE " + NOTICE_TABLE_NAME +
                "(Notice_Id INTEGER PRIMARY KEY AUTOINCREMENT , Bus_Name TEXT, Notice TEXT)"); // create notice table adding to notices
    }



    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        if (oldVersion < 2) {
            db.execSQL("ALTER TABLE " + TABLE_NAME + " ADD COLUMN Start_Time TEXT");  // Add new column start time to infor_table
            db.execSQL("ALTER TABLE " + TABLE_NAME + " ADD COLUMN End_Time TEXT"); // Add new column  end time to infor_table
        }
        if (oldVersion < 3){
            db.execSQL("ALTER TABLE " + TABLE_NAME + " ADD COLUMN Operator_Id INTEGER"); // Add new column operator_id to infor_table
        }

// After create booking_table and notice_table drop table if exists to database
        db.execSQL("DROP TABLE IF EXISTS " + BOOKING_TABLE_NAME);
        db.execSQL("DROP TABLE IF EXISTS " + NOTICE_TABLE_NAME);
    }




    // Insert to data in the infor_table to bus details
    public boolean insertData(String name, String start_stand, String end_stand, String start_time, String end_time, String contact, String operatorId) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues contentValues = new ContentValues();
        contentValues.put(Col_2, name);
        contentValues.put(Col_3, start_stand);
        contentValues.put(Col_4, end_stand);
        contentValues.put(Col_5, start_time);
        contentValues.put(Col_6, end_time);
        contentValues.put(Col_7, contact);
        contentValues.put(Col_8, operatorId);

        // check operatorId value
        Log.d("DatabaseHelper", "Operator ID: " + operatorId);

        long result = db.insert(TABLE_NAME, null, contentValues); // Insert to data in the database
        return result != -1; // check results of the insert operation
    }




    // Use operator Email and get operatorId by email
    public Cursor  getOperatorIdByEmail(String email) {
        SQLiteDatabase db = this.getWritableDatabase();
        // return operatorId from operator_table where operator_table column two
        return db.rawQuery("SELECT " + OPERATOR_Col_1 + " FROM " + OPERATOR_TABLE_NAME + " WHERE " + OPERATOR_Col_2 + "=?", new String[]{email});
    }




   // Get operator id to infor_table and move operator_id column
    public String getOperatorId() {
        FirebaseAuth firebaseAuth = FirebaseAuth.getInstance();
        FirebaseUser user = firebaseAuth.getCurrentUser(); //Get current user sign in

        // Check user sign in
        if (user != null) {
            String email = user.getEmail(); // get email of the current sign in user
            Cursor cursor = getOperatorIdByEmail(email);  // Database to get operator_id by email
            if (cursor.moveToFirst()){ // move the first row result set
                return cursor.getString(0); // return the operator_id first column of the cursor
            }
        }
// return null operator_id not found or not sign in any users
        return null;
    }


 // Insert to booking information to booking_table
    public boolean insertBooking(String userName, String contactNum, String email, int seats, int inforId) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues contentValues = new ContentValues();
        contentValues.put(BOOKING_Col_2, userName);
        contentValues.put(BOOKING_Col_3, contactNum);
        contentValues.put(BOOKING_Col_4, email);
        contentValues.put(BOOKING_Col_5, seats);
        contentValues.put(BOOKING_Col_7, inforId);


     // insert to data database
        long result = db.insert(BOOKING_TABLE_NAME, null, contentValues);

        //check data insert
        if (result != -1) {
            Log.d("DatabaseHelper", "Booking inserted successfully"); // insert successfully massage
        } else {
            Log.d("DatabaseHelper", "Failed to insert booking"); // insert fail give this massage
        }
        return result != -1;
    }




    // insert data to notice_table
    public boolean insertNotice(String busName, String notice) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues contentValues = new ContentValues();
        contentValues.put(NOTICE_COL_2, busName);
        contentValues.put(NOTICE_COL_3, notice);

        long result = db.insert(NOTICE_TABLE_NAME, null, contentValues); //insert data to database
        return result != -1;
    }




    // get booking for operator use to check booking
    public Cursor getBookingsForOperator(int operatorId) {
        SQLiteDatabase db = this.getWritableDatabase();

        // select all booking for Booking_table where value of Booking_col_7 matches col_1 Table_name where col_8 Table_name matches provide operatorId
        String query = "SELECT * FROM " + BOOKING_TABLE_NAME + " WHERE " + BOOKING_Col_7 + " IN (SELECT " + Col_1 + " FROM " + TABLE_NAME + " WHERE " + Col_8 + " = ?)";
        Cursor cursor = db.rawQuery(query, new String[]{String.valueOf(operatorId)});

        //check not null and number of booking of the operatorId
        if (cursor != null) {
            Log.d("DatabaseHelper", "Number of bookings for operator " + operatorId + ": " + cursor.getCount());
        }
        // return to results
        return cursor;

    }




    // update to insert data Infor_table
    public boolean updateData(String oldName, String newName, String start_stand , String end_stand, String start_time, String end_time, String contact, String operatorId) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues contentValues = new ContentValues();
        contentValues.put(Col_2, newName);
        contentValues.put(Col_3, start_stand);
        contentValues.put(Col_4, end_stand);
        contentValues.put(Col_5, start_time);
        contentValues.put(Col_6, end_time);
        contentValues.put(Col_7, contact);
        contentValues.put(Col_8, operatorId);

        //identify to update row using bus_name
        int rowsAffected = db.update(TABLE_NAME, contentValues, "Name = ?", new String[]{oldName});
        return rowsAffected > 0;
    }




    // update to insert notice to natice_table
    public int updateNotice(int noticeId, String busName, String notice) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues contentValues = new ContentValues();
        contentValues.put(NOTICE_COL_2, busName);
        contentValues.put(NOTICE_COL_3, notice);

        //identify to update row using notice_id
        return db.update(NOTICE_TABLE_NAME, contentValues, NOTICE_COL_1 + "=?", new String[]{String.valueOf(noticeId)});
    }



    // all view to insert  data to infor_table
    public Cursor getAllData() {
        SQLiteDatabase db = this.getWritableDatabase();
        return db.rawQuery("select * from " + TABLE_NAME, null);
    }




    // all view to insert data to notice_table
    public Cursor getNotices() {
        SQLiteDatabase db = this.getReadableDatabase();
        return db.rawQuery("SELECT * FROM " + NOTICE_TABLE_NAME, null);
    }




    // View update all data infor_table
    public Cursor getSpecificData(String name) {
        SQLiteDatabase db = this.getWritableDatabase();
        return db.rawQuery("SELECT * FROM " + TABLE_NAME + " WHERE Name = ?", new String[]{name});
    }



    // delete insert data to infor_table
    public Integer deleteData(String name) {
        SQLiteDatabase db = this.getWritableDatabase();
        return db.delete(TABLE_NAME,"Name= ?", new String[] {name}); // identify delete row using bus_name
    }



    //delete insert data to notice_table
    public int deleteNotice(int noticeId) {
        SQLiteDatabase db = this.getWritableDatabase();
        return db.delete(NOTICE_TABLE_NAME, NOTICE_COL_1 + "=?", new String[]{String.valueOf(noticeId)}); // identify delete row using notice_id
    }



    //get filtering data to infor_table user get idea booking information
    public Cursor getFilteredData(String startTime, String endStand) {
        SQLiteDatabase db = this.getWritableDatabase();

        // select all table where end_stand and start_time matches to insert data to user
        String query = "SELECT * FROM " + TABLE_NAME + " WHERE End_Stand = ? AND Start_Time = ? ";
        return db.rawQuery(query, new String[]{endStand, startTime});
    }



    // insert data to operator_table
    //get record sign up user information to operator_table
    public boolean insertOperator(String email, String password){
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues contentValues = new ContentValues();
        contentValues.put(OPERATOR_Col_2, email); // insert operator_email
        contentValues.put(OPERATOR_Col_3, password); // insert operator_password

        long result = db.insert(OPERATOR_TABLE_NAME, null, contentValues); // add to data database
        return result != -1;
    }




    // check to operator after register app to show bookings use to registered operator signIn
    public boolean checkIfOperator(String operatorEmail) {
        SQLiteDatabase db = this.getReadableDatabase();

        // operator_table check to col_2 column matches the provide operator_email
        Cursor cursor = db.query(OPERATOR_TABLE_NAME, null, OPERATOR_Col_2 + "=?", new String[]{operatorEmail},null, null, null);

        // count greater than 0 row matching to email indicating that the email exists in the operator_table
        boolean isOperator = cursor.getCount() > 0;
        cursor.close();

        // email was found the operator_table
        return isOperator;
    }


// no use this
    public Cursor getBookingsForOperatorByEmail(String operatorEmail) {
        SQLiteDatabase db = this.getReadableDatabase();
        String query = "SELECT * FROM booking_table WHERE operator_email = ?";
        return db.rawQuery(query, new String[]{operatorEmail});
    }

// no use this
    public int getOperatorID(String userEmail) {
        SQLiteDatabase db = this.getReadableDatabase();
       // Cursor cursor = db.rawQuery("SELECT operator_id FROM operator_table WHERE email = ?", new String[]{userEmail});
        Cursor cursor = db.rawQuery("SELECT " + OPERATOR_Col_1 + " FROM " + OPERATOR_TABLE_NAME + " WHERE " + OPERATOR_Col_2 + " = ?", new String[]{userEmail});
        int operatorID = -1;
        if (cursor != null && cursor.moveToFirst()) {
            int columnIndex = cursor.getColumnIndex(OPERATOR_Col_1);
            if (columnIndex != -1) {
                operatorID = cursor.getInt(columnIndex);
                Log.d("DatabaseHelper", "Operator ID: " + operatorID);
            }
        //if (cursor != null) {
           // if (cursor.moveToFirst()) {
               // operatorID = cursor.getInt(cursor.getColumnIndex(OPERATOR_Col_1));
                //Log.d("DatabaseHelper", "Operator ID: " + operatorID);
           // }
            //int columnIndex = cursor.getColumnIndex(OPERATOR_Col_1);
            //if (cursor.moveToFirst()) {
               // operatorID = cursor.getInt(cursor.getColumnIndex(OPERATOR_Col_1));

            //if (columnIndex >= 0 && cursor.moveToFirst()) {
                //operatorID = cursor.getInt(columnIndex);

            cursor.close();
        }
        return operatorID;

    }


}
