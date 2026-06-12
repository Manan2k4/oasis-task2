package com.oasis.todoapp;

import android.app.Activity;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

public class SignUpActivity extends Activity {

    private EditText signupUsername, signupPassword;
    private Button signupButton;
    private DatabaseHelper dbHelper;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_signup);

        dbHelper = new DatabaseHelper(this);

        signupUsername = findViewById(R.id.signupUsername);
        signupPassword = findViewById(R.id.signupPassword);
        signupButton = findViewById(R.id.signupButton);

        signupButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String user = signupUsername.getText().toString().trim();
                String pass = signupPassword.getText().toString().trim();

                if(user.isEmpty() || pass.isEmpty()) {
                    Toast.makeText(SignUpActivity.this, "Inputs cannot be blank", Toast.LENGTH_SHORT).show();
                } else {
                    boolean success = dbHelper.registerUser(user, pass);
                    if(success) {
                        Toast.makeText(SignUpActivity.this, "Registration Succeeded! Please Login.", Toast.LENGTH_LONG).show();
                        finish(); // Returns to previous Login screen
                    } else {
                        Toast.makeText(SignUpActivity.this, "Username already taken", Toast.LENGTH_SHORT).show();
                    }
                }
            }
        });
    }
}