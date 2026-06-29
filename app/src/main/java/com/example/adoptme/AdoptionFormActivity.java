package com.example.adoptme;

import android.os.Bundle;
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

public class AdoptionFormActivity extends AppCompatActivity {

    EditText etFullName, etPhone, etAddress, etReason;
    Button btnSubmit;
    TextView tvPetName;
    ProgressBar progressBar;

    FirebaseFirestore db;
    FirebaseAuth mAuth;
    String petName;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_adoption_form);

        db    = FirebaseFirestore.getInstance();
        mAuth = FirebaseAuth.getInstance();

        petName = getIntent().getStringExtra("pet_name");

        tvPetName   = findViewById(R.id.tvAdoptPetName);
        etFullName  = findViewById(R.id.etApplicantName);
        etPhone     = findViewById(R.id.etPhone);
        etAddress   = findViewById(R.id.etAddress);
        etReason    = findViewById(R.id.etReason);
        btnSubmit   = findViewById(R.id.btnSubmitApplication);
        progressBar = findViewById(R.id.progressBar);

        tvPetName.setText("Applying to adopt: " + petName);

        btnSubmit.setOnClickListener(v -> submitApplication());
    }

    private void submitApplication() {
        String fullName = etFullName.getText().toString().trim();
        String phone    = etPhone.getText().toString().trim();
        String address  = etAddress.getText().toString().trim();
        String reason   = etReason.getText().toString().trim();

        if (fullName.isEmpty() || phone.isEmpty() ||
                address.isEmpty() || reason.isEmpty()) {
            Toast.makeText(this, "Please fill in all fields",
                    Toast.LENGTH_SHORT).show();
            return;
        }

        progressBar.setVisibility(View.VISIBLE);
        btnSubmit.setEnabled(false);

        String userId = mAuth.getCurrentUser() != null
                ? mAuth.getCurrentUser().getUid() : "anonymous";

        Map<String, Object> application = new HashMap<>();
        application.put("petName",    petName);
        application.put("userId",     userId);
        application.put("fullName",   fullName);
        application.put("phone",      phone);
        application.put("address",    address);
        application.put("reason",     reason);
        application.put("status",     "Pending");
        application.put("submittedAt", Timestamp.now());

        db.collection("applications")
                .add(application)
                .addOnSuccessListener(ref -> {
                    progressBar.setVisibility(View.GONE);
                    Toast.makeText(this,
                            "Application submitted! We'll be in touch soon.",
                            Toast.LENGTH_LONG).show();
                    finish();
                })
                .addOnFailureListener(e -> {
                    progressBar.setVisibility(View.GONE);
                    btnSubmit.setEnabled(true);
                    Toast.makeText(this,
                            "Submission failed: " + e.getMessage(),
                            Toast.LENGTH_LONG).show();
                });
    }
}