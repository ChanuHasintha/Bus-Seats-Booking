package com.s22010004.project;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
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

public class SingInActivity extends AppCompatActivity {

     Button btnSignIn;
     Button btnSignUp;
     Button btnForgotPassword;

    EditText editTextPassword, editTextUserEmail;

    FirebaseAuth firebaseAuth = FirebaseAuth.getInstance();
    DatabaseHelper myDb = new DatabaseHelper(this);

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_sing_in);

        //find id by button and editText
        btnSignIn = findViewById(R.id.btnSignIn);
        btnSignUp = findViewById(R.id.btnSingUP);
        btnForgotPassword = findViewById(R.id.btnForgotPassword);
        editTextUserEmail = findViewById(R.id.editTextUserEmail);
        editTextPassword = findViewById(R.id.editTextPassWard);

        btnSignIn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String UserName = String.valueOf(editTextUserEmail.getText()); // input operator email
                String Password = String.valueOf(editTextPassword.getText()); //input operator password

                   // Get operator email
                if (TextUtils.isEmpty(UserName)) {
                    Toast.makeText(SingInActivity.this, "Enter User Email", Toast.LENGTH_SHORT).show(); // empty to this field show this message
                    return;
                }

                if (TextUtils.isEmpty(Password)) {
                    Toast.makeText(SingInActivity.this, "Enter Your Password", Toast.LENGTH_SHORT).show(); // empty to this field show this message
                    return;
                }

                //  Authenticate the user with email and password using FirebaseAuth
                firebaseAuth.signInWithEmailAndPassword(UserName, Password).addOnCompleteListener(new OnCompleteListener<AuthResult>() {
                    @Override
                    public void onComplete(@NonNull Task<AuthResult> task) {

                        //check authentication was successful
                        if (task.isSuccessful()) {
                            //retrieve the email currently authenticated user
                            String operatorEmail = firebaseAuth.getCurrentUser().getEmail();
                           // System.out.println("print12" + operatorEmail); using this debugging

                            //check if the authentication in an operator
                            boolean isOperator = myDb.checkIfOperator(operatorEmail);


                            // check user in an operator
                            if (isOperator) {

                                //get operator id and convert it integer
                                int logOperatorId = Integer.parseInt(myDb.getOperatorId());
                                //System.out.println("cha" + logOperatorId); use this debugging

                                // create an Intent to start the checkBookingActivity
                                Intent intent = new Intent(SingInActivity.this, CheckBookingActivity.class);

                                // Pass the operator ID to the CheckBookingActivity using the Intent
                                intent.putExtra("operator_id" , logOperatorId);

                                //start CheckBookingActivity
                                startActivity(intent);

                            } else {

                                // user authentication successful show SignIn successful message
                                Toast.makeText(SingInActivity.this, "SignIn Successful", Toast.LENGTH_SHORT).show();
                                Intent intent = new Intent(SingInActivity.this, AddInformationActivity.class);
                                startActivity(intent);
                            }
                            finish();
                        } else {
                            //authentication failed show Authentication failed message 1st if
                            Toast.makeText(SingInActivity.this, "Authentication Failed", Toast.LENGTH_SHORT).show();
                        }
                    }


                });
            }
        });


        // connect to the SingUp UI
        btnSignUp.setOnClickListener(v -> startActivity(new Intent(SingInActivity.this, SignUpActivity.class)));

        // connect to FrogotPasswordActivity
        btnForgotPassword.setOnClickListener(v -> startActivity(new Intent(SingInActivity.this, FrogotPasswordActivity.class)));



    }
}
