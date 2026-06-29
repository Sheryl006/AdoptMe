package com.example.adoptme;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;
import com.google.firebase.firestore.FirebaseFirestore;

public class ProfileActivity extends BaseActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_profile);

        FirebaseUser user = FirebaseAuth.getInstance().getCurrentUser();
        FirebaseFirestore db = FirebaseFirestore.getInstance();

        TextView tvEmail = findViewById(R.id.tvProfileEmail);
        TextView tvName  = findViewById(R.id.tvProfileName);
        Button btnLogout = findViewById(R.id.btnLogout);

        if (user != null) {
            tvEmail.setText(user.getEmail());
            // Load name from Firestore
            db.collection("users").document(user.getUid())
                    .get()
                    .addOnSuccessListener(doc -> {
                        if (doc.exists() && doc.getString("name") != null) {
                            tvName.setText(doc.getString("name"));
                        }
                    });
        }

        // Back arrow
        if (findViewById(R.id.ivBack) != null) {
            findViewById(R.id.ivBack).setOnClickListener(v -> finish());
        }

        // Edit Profile
        findViewById(R.id.btnEditProfile).setOnClickListener(v ->
                startActivity(new Intent(this, EditProfileActivity.class)));

        // My Applications
        findViewById(R.id.btnMyApplications).setOnClickListener(v ->
                startActivity(new Intent(this,
                        MyApplicationsActivity.class)));

        // Saved Pets
        findViewById(R.id.btnSavedPets).setOnClickListener(v ->
                startActivity(new Intent(this, SavedActivity.class)));

        // Logout
        btnLogout.setOnClickListener(v -> {
            FirebaseAuth.getInstance().signOut();
            Intent intent = new Intent(this, LoginActivity.class);
            intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK |
                    Intent.FLAG_ACTIVITY_CLEAR_TASK);
            startActivity(intent);
        });

        setupBottomNav();
    }
}