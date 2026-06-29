package com.example.adoptme;

import android.os.Bundle;
import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.List;

public class SavedActivity extends BaseActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_saved);

        findViewById(R.id.ivBack).setOnClickListener(v -> finish());

        RecyclerView rvSaved = findViewById(R.id.rvSaved);
        List<Pet> savedPets  = new ArrayList<>();

        // For now showing sample data
        // Later this will load from Firestore where saved = true for this user
        savedPets.add(new Pet("Luna", "Tabby",    "1 yr",  "Female", "Available", "Cat", R.drawable.pet_cat1));
        savedPets.add(new Pet("Max",  "Labrador", "2 yrs", "Male",   "Available", "Dog", R.drawable.pet_dog1));
        if (savedPets.isEmpty()) {
            findViewById(R.id.layoutEmpty).setVisibility(View.VISIBLE);
            rvSaved.setVisibility(View.GONE);
        } else {
            SearchPetAdapter adapter =
                    new SearchPetAdapter(this, savedPets);
            rvSaved.setLayoutManager(new LinearLayoutManager(this));
            rvSaved.setAdapter(adapter);
        }

        setupBottomNav();
    }
}