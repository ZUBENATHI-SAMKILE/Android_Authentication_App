package com.serious.authenticationapp;


import androidx.appcompat.app.AppCompatActivity;
import androidx.annotation.NonNull;


import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import com.google.firebase.auth.EmailAuthProvider;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;


public class ChangePasswordActivity extends AppCompatActivity{

    EditText currentPass, newPass;
    Button btnChangePassword;
    FirebaseAuth auth;
    FirebaseUser user;

    protected void onCreate (Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_change_password);

        currentPass = findViewById(R.id.currentPass);
        newPass = findViewById(R.id.newPass);
        btnChangePassword = findViewById(R.id.btnChangePassword);

        auth = FirebaseAuth.getInstance();
        user = auth.getCurrentUser();


        btnChangePassword.setOnClickListener(view -> {
            String oldP = currentPass.getText().toString().trim();
            String newP = newPass.getText().toString().trim();

            if (oldP.isEmpty() || newP.isEmpty()) {
                Toast.makeText(this, "Fill all fields", Toast.LENGTH_SHORT).show();
                return;
            }

            var credential = EmailAuthProvider
                    .getCredential(user.getEmail(), oldP);

            user.reauthenticate(credential).addOnFailureListener(unused -> {
                user.updatePassword(newP).addOnFailureListener(unused1 -> {
                    Toast.makeText(this, "Password Updated!", Toast.LENGTH_SHORT).show();
                    finish();
                }).addOnFailureListener(e->
                        Toast.makeText(this, e.getMessage(),Toast.LENGTH_LONG).show());
            }).addOnFailureListener(e->
                    Toast.makeText(this,"Incorrect current passsword!", Toast.LENGTH_LONG).show());

        });
    }
}
