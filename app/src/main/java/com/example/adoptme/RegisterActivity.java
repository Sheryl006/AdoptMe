package com.example.adoptme;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.firestore.FirebaseFirestore;
import com.google.firebase.Timestamp;
import java.util.HashMap;
import java.util.Map;

public class RegisterActivity extends AppCompatActivity {

    private EditText etName, etEmail, etPhone, etPassword;
    private Button btnCreateAccount;
    private TextView tvToLogin;
    private ProgressBar progressBar;
    private FirebaseAuth mAuth;
    private FirebaseFirestore db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_register);

        mAuth = FirebaseAuth.getInstance();
        db    = FirebaseFirestore.getInstance();

        etName         = findViewById(R.id.etRegName);
        etEmail        = findViewById(R.id.etRegEmail);
        etPhone        = findViewById(R.id.etRegPhone);
        etPassword     = findViewById(R.id.etRegPassword);
        btnCreateAccount = findViewById(R.id.btnCreateAccount);
        tvToLogin      = findViewById(R.id.tvToLogin);
        progressBar    = findViewById(R.id.progressBar);

        if (tvToLogin != null) {
            tvToLogin.setOnClickListener(v -> {
                startActivity(new Intent(this, LoginActivity.class));
                finish();
            });
        }

        if (btnCreateAccount != null) {
            btnCreateAccount.setOnClickListener(v -> {
                String name     = etName.getText().toString().trim();
                String email    = etEmail.getText().toString().trim();
                String phone    = etPhone.getText().toString().trim();
                String password = etPassword.getText().toString().trim();

                if (TextUtils.isEmpty(name) || TextUtils.isEmpty(email) ||
                        TextUtils.isEmpty(phone) || TextUtils.isEmpty(password)) {
                    Toast.makeText(this, "Please fill in all fields",
                            Toast.LENGTH_SHORT).show();
                    return;
                }

                if (password.length() < 6) {
                    Toast.makeText(this, "Password must be at least 6 characters",
                            Toast.LENGTH_SHORT).show();
                    return;
                }

                if (progressBar != null) progressBar.setVisibility(View.VISIBLE);
                btnCreateAccount.setEnabled(false);

                mAuth.createUserWithEmailAndPassword(email, password)
                        .addOnSuccessListener(result -> {
                            String uid = result.getUser().getUid();
                            saveUserToFirestore(uid, name, email, phone);
                        })
                        .addOnFailureListener(e -> {
                            if (progressBar != null)
                                progressBar.setVisibility(View.GONE);
                            btnCreateAccount.setEnabled(true);
                            Toast.makeText(this,
                                    "Registration failed: " + e.getMessage(),
                                    Toast.LENGTH_LONG).show();
                        });
            });
        }
    }

    private void saveUserToFirestore(String uid, String name,
                                     String email, String phone) {
        Map<String, Object> user = new HashMap<>();
        user.put("uid",       uid);
        user.put("name",      name);
        user.put("email",     email);
        user.put("phone",     phone);
        user.put("role",      "adopter");
        user.put("createdAt", Timestamp.now());

        db.collection("users")
                .document(uid)
                .set(user)
                .addOnSuccessListener(unused -> {
                    if (progressBar != null)
                        progressBar.setVisibility(View.GONE);
                    Toast.makeText(this, "Account created successfully!",
                            Toast.LENGTH_SHORT).show();
                    Intent intent = new Intent(this, HomeActivity.class);
                    intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK |
                            Intent.FLAG_ACTIVITY_CLEAR_TASK);
                    startActivity(intent);
                })
                .addOnFailureListener(e -> {
                    if (progressBar != null)
                        progressBar.setVisibility(View.GONE);
                    btnCreateAccount.setEnabled(true);
                    Toast.makeText(this,
                            "Profile save failed: " + e.getMessage(),
                            Toast.LENGTH_LONG).show();
                });
    }
}