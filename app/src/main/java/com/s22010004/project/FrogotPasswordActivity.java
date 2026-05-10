package com.s22010004.project;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.firebase.auth.FirebaseAuth;

public class FrogotPasswordActivity extends AppCompatActivity {

    EditText editTextResetEmail;
    Button btnResetPassword;
    FirebaseAuth firebaseAuth = FirebaseAuth.getInstance();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_frogot_password);

        //find EditText and Button
        editTextResetEmail = findViewById(R.id.editTextResetEmail);
        btnResetPassword = findViewById(R.id.btnResetPassword);
        
        btnResetPassword.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String email = editTextResetEmail.getText().toString().trim();

             // check and get user registered email to app
                if (TextUtils.isEmpty(email)) {
                    Toast.makeText(FrogotPasswordActivity.this, "Enter your app registered email", Toast.LENGTH_SHORT).show();
                    return;
                }

            // firebase Authonication for reset to froget password
            firebaseAuth.sendPasswordResetEmail(email).addOnCompleteListener(new OnCompleteListener<Void>() {
                @Override
                public void onComplete(@NonNull Task<Void> task) {
                    //check if reset is successful
                    if (task.isSuccessful()){
                        // reset successful to show send password reset email
                        Toast.makeText(FrogotPasswordActivity.this, "Sent password reset email", Toast.LENGTH_SHORT).show();

                    }else {
                        //failed to reset send message send failed to reset email
                        Toast.makeText(FrogotPasswordActivity.this, "Send Failed to reset email", Toast.LENGTH_SHORT).show();
                    }
                       
                }
            });
        }

    });

}
}
