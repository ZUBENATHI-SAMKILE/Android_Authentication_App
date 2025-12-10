package com.serious.authenticationapp;

import androidx.appcompat.app.AppCompatActivity;
import androidx.annotation.NonNull;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;
import com.google.firebase.auth.UserProfileChangeRequest;

public class EditProfileActivity extends AppCompatActivity{

    EditText editName;
    Button saveBtn;
    FirebaseUser user;

    protected void onCreate (Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_edit_profile);

        editName = findViewById(R.id. editName);
        saveBtn = findViewById(R.id.saveBtn);

        user = FirebaseAuth.getInstance().getCurrentUser();

        if(user != null && user.getDisplayName() != null){
            editName.setText(user.getDisplayName());
        }

        saveBtn.setOnClickListener(v -> {
            String newName = editName.getText().toString().trim();

            if(newName.isEmpty()){
                editName.setError("Name required");
                return;
            }

            UserProfileChangeRequest profileUpdates =
                    new UserProfileChangeRequest.Builder()
                            .setDisplayName(newName)
                            .build();

            user.updateProfile(profileUpdates).addOnCompleteListener(task -> {
                if(task.isSuccessful()){
                    Toast.makeText(this, "Profile Updated", Toast.LENGTH_SHORT).show();
                    finish();
                }else {
                    Toast.makeText(this, "Failed: " + task.getException().getMessage(),
                            Toast.LENGTH_LONG).show();
                }
            });
        });
    }

}
