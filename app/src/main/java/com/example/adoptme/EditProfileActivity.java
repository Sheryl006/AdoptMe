package com.example.adoptme;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;
import com.google.firebase.firestore.FirebaseFirestore;
import java.util.HashMap;
import java.util.Map;

public class EditProfileActivity extends AppCompatActivity {

    EditText etName, etPhone, etEmail;
    Button btnSave;
    FirebaseFirestore db;
    FirebaseUser user;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_edit_profile);

        db   = FirebaseFirestore.getInstance();
        user = FirebaseAuth.getInstance().getCurrentUser();

        etName  = findViewById(R.id.etEditName);
        etPhone = findViewById(R.id.etEditPhone);
        etEmail = findViewById(R.id.etEditEmail);
        btnSave = findViewById(R.id.btnSaveProfile);

        findViewById(R.id.ivBack).setOnClickListener(v -> finish());

        if (user != null) {
            etEmail.setText(user.getEmail());
            // Load existing data from Firestore
            db.collection("users").document(user.getUid())
                    .get()
                    .addOnSuccessListener(doc -> {
                        if (doc.exists()) {
                            etName.setText(doc.getString("name"));
                            etPhone.setText(doc.getString("phone"));
                        }
                    });
        }

        btnSave.setOnClickListener(v -> {
            String name  = etName.getText().toString().trim();
            String phone = etPhone.getText().toString().trim();

            if (name.isEmpty() || phone.isEmpty()) {
                Toast.makeText(this, "Fill in all fields",
                        Toast.LENGTH_SHORT).show();
                return;
            }

            Map<String, Object> updates = new HashMap<>();
            updates.put("name",  name);
            updates.put("phone", phone);

            db.collection("users").document(user.getUid())
                    .update(updates)
                    .addOnSuccessListener(unused -> {
                        Toast.makeText(this, "Profile updated!",
                                Toast.LENGTH_SHORT).show();
                        finish();
                    })
                    .addOnFailureListener(e ->
                            Toast.makeText(this,
                                    "Update failed: " + e.getMessage(),
                                    Toast.LENGTH_LONG).show());
        });
    }
}