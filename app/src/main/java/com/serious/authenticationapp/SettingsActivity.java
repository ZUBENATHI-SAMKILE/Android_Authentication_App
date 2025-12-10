package com.serious.authenticationapp;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Toast;

import com.google.firebase.auth.FirebaseAuth;
import com.google.android.material.card.MaterialCardView;
import com.google.firebase.auth.FirebaseUser;

public class SettingsActivity extends AppCompatActivity {

    MaterialCardView cardProfile, cardChangePassword, cardDeleteAccount, cardLogout;
    FirebaseAuth auth;
    FirebaseUser user;

    protected void onCreate (Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_settings);

        cardProfile = findViewById(R.id.cardProfile);
        cardChangePassword = findViewById(R.id.cardChangePassword);
        cardLogout = findViewById(R.id.cardLogout);
        cardDeleteAccount = findViewById(R.id. cardDeleteAccount);

        auth = FirebaseAuth.getInstance();
        user = auth.getCurrentUser();

        cardProfile.setOnClickListener(v ->
                Toast.makeText(this, "Edit Profile", Toast.LENGTH_SHORT).show()
        );

        cardChangePassword.setOnClickListener(v ->
                Toast.makeText(this, "Change Password", Toast.LENGTH_SHORT).show()
        );

        cardLogout.setOnClickListener(v -> {
            FirebaseAuth.getInstance().signOut();
            finish();
        });

        cardDeleteAccount.setOnClickListener(v -> showDeleteAccountDialog());
    }

    private void showDeleteAccountDialog() {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setTitle("Delete Account");
        builder.setMessage("Are you sure you want to delete this account?");

        builder.setPositiveButton("Delete",(dialog, which) -> {
            if(user != null){
                user.delete().addOnCompleteListener(task -> {
                    if (task.isSuccessful()){
                        Toast.makeText(this, "Account Deleted", Toast.LENGTH_SHORT).show();
                        startActivity(new Intent(SettingsActivity.this, LoginActivity.class));
                        finish();
                    }else {
                        Toast.makeText(this, "Error: " + task.getException().getMessage(),
                                Toast.LENGTH_SHORT).show();
                    }

                });
            }
        });
        builder.setNegativeButton("Cancel", (dialog, which) -> dialog.dismiss());
        builder.show();
    }
}
