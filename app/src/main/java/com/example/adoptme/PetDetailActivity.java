package com.example.adoptme;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class PetDetailActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_pet_details);

        
        // get data from intent
        String name = getIntent().getStringExtra("pet_name");
        String breed = getIntent().getStringExtra("pet_breed");
        String age = getIntent().getStringExtra("pet_age");
        String gender = getIntent().getStringExtra("pet_gender");
        int imageRes = getIntent().getIntExtra("pet_image", R.drawable.pet_dog1);

        // bind views
        ImageView ivPet = findViewById(R.id.ivPetDetail);
        TextView tvName = findViewById(R.id.tvPetName);
        TextView tvBreed = findViewById(R.id.tvPetBreed);
        TextView tvAge = findViewById(R.id.tvPetAge);
        TextView tvGender = findViewById(R.id.tvGender);
        TextView tvAbout = findViewById(R.id.tvAbout);
        TextView tag1 = findViewById(R.id.tag1);
        TextView tag2 = findViewById(R.id.tag2);
        TextView tag3 = findViewById(R.id.tag3);
        Button btnAdopt = findViewById(R.id.btnAdopt);
        ImageView ivBack = findViewById(R.id.ivBack);

        // set data
        ivPet.setImageResource(imageRes);
        tvName.setText(name);
        tvBreed.setText(breed);
        tvAge.setText(age);
        tvGender.setText(gender);
        tvAbout.setText(name + " is a friendly and loving pet looking for a forever home. They enjoy playtime and cuddles.");
        tag1.setText("Friendly");
        tag2.setText("Playful");
        tag3.setText("Loving");

        btnAdopt.setText("Apply to Adopt " + name);

        ivBack.setOnClickListener(v -> finish());

        btnAdopt.setOnClickListener(v -> {
            Intent intent = new Intent(PetDetailActivity.this, AdoptionFormActivity.class);
            intent.putExtra("pet_name", name);
            startActivity(intent);
        });
    }
}