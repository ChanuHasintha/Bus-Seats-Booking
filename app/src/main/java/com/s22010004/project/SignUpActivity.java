package com.s22010004.project;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.android.material.textfield.TextInputEditText;
import com.google.firebase.auth.AuthResult;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseAuthUserCollisionException;
import com.google.firebase.auth.FirebaseUser;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

public class SignUpActivity extends AppCompatActivity {

    Button btnDone;
    EditText editTextEmail, editTextEnterPS, editTextConPS;

    FirebaseAuth firebaseAuth = FirebaseAuth.getInstance();
    DatabaseHelper myDb = new DatabaseHelper(this);

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_sign_up);

        //find id button and editText
        btnDone = findViewById(R.id.btnDone);
        editTextEmail = findViewById(R.id.editTextEmail);
        editTextEnterPS = findViewById(R.id.editTextEnterPS);
        editTextConPS = findViewById(R.id.editTextConPS);

        btnDone.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String Email = String.valueOf(editTextEmail.getText()); // get operator_email
                String Password = String.valueOf(editTextEnterPS.getText()); // get password
                String ConPassword = String.valueOf(editTextConPS.getText()); // conform password

                //check if the email field is empty
                if (TextUtils.isEmpty(Email)) {
                    //show message Enter your email
                    Toast.makeText(SignUpActivity.this, "Enter Your Email", Toast.LENGTH_SHORT).show();
                    return;
                }


                //check if the password field is empty
                if (TextUtils.isEmpty(Password)) {
                    //show message enter their password
                    Toast.makeText(SignUpActivity.this, "Enter User Password", Toast.LENGTH_SHORT).show();
                    return;
                }

                //check if the Confirm Password field is empty
                if (TextUtils.isEmpty(ConPassword)) {
                    //show message enter their confirm password
                    Toast.makeText(SignUpActivity.this, "Enter Your Confirm Password", Toast.LENGTH_SHORT).show();
                    return;
                }

                //Check if the Password and Confirm Password fields do not match
                if (!Password.equals(ConPassword)) {
                    //show message password do not matching
                    Toast.makeText(SignUpActivity.this, "Passwords Do Not Match", Toast.LENGTH_SHORT).show();
                    return;
                }



                //start creating a operator give email and password
                firebaseAuth.createUserWithEmailAndPassword(Email, Password).addOnCompleteListener(new OnCompleteListener<AuthResult>() {
                    @Override
                    public void onComplete(@NonNull Task<AuthResult> task) {

                        //check if the operator acc creation is successful
                        if (task.isSuccessful()) {

                            //get current authentication firebase
                            FirebaseUser user = firebaseAuth.getCurrentUser();
                            if (user != null) {

                                // Generate a unique identifier for the operator using the user's email
                                String operatorId = appendUniqueIdentifier(user.getEmail());


                                // inert operator details into the database
                                boolean isOperatorInserted = myDb.insertOperator(Email, Password);
                                if (isOperatorInserted) {

                                    //if operator details successful save
                                    Toast.makeText(SignUpActivity.this, "Registration Successful", Toast.LENGTH_SHORT).show();

                                    //navigation to SingIn UI
                                    Intent intent = new Intent(SignUpActivity.this, SingInActivity.class);

                                    //add operator Id as an extra to the intent
                                    intent.putExtra("operator_id", operatorId);
                                    startActivity(intent); // start SignInActivity
                                    finish(); // finish this current activity

                                } else {
                                    //if operator details failed to save show failed to save details message
                                    Toast.makeText(SignUpActivity.this, "Failed to save details", Toast.LENGTH_SHORT).show();
                                }
                            }else {

                                //user is null show authentication failed message
                            Toast.makeText(SignUpActivity.this, "Authentication Failed", Toast.LENGTH_SHORT).show();

                            }

                        }else {

                            //user acc creation failed
                            if (task.getException() instanceof FirebaseAuthUserCollisionException) {

                                // failed to acc creation show this toast message
                                Toast.makeText(SignUpActivity.this, "This email address is already in use.", Toast.LENGTH_SHORT).show();
                            } else {

                                // for other authentication failures
                                String errorMessage = task.getException() != null ? task.getException().getMessage() : "Authentication Failed";
                                Toast.makeText(SignUpActivity.this, errorMessage, Toast.LENGTH_SHORT).show();
                                Log.e("SignUpActivity", "Authentication failed", task.getException());
                            }
                        }
                    }
                });

            }
        });
    }

    // method to generate a unique identifier using the email
    private String appendUniqueIdentifier(String email) {
        // Get the current timestamp
        String timestamp = new SimpleDateFormat("yyyyMMddHHmmss", Locale.getDefault()).format(new Date());

        // Split the email into the username and domain part
        String[] parts = email.split("@");

        // Append the timestamp to the password part
        String uniqueUsername = parts[0] + "_" + timestamp;

        // Reconstruct the email with the unique password
        return uniqueUsername + "@" + parts[1];
    }
}
