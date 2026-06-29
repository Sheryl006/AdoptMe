package com.example.adoptme;

import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.widget.EditText;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.List;

public class HomeActivity extends BaseActivity {

    private RecyclerView rvPets;
    private PetAdapter adapter;
    private List<Pet> allPets = new ArrayList<>();
    private List<Pet> filteredPets = new ArrayList<>();
    private EditText etSearch;
    private String activeFilter = "All";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_home);

        rvPets   = findViewById(R.id.rvPets);
        etSearch = findViewById(R.id.etSearch);

        // Profile icon in topbar
        if (findViewById(R.id.ivProfile) != null) {
            findViewById(R.id.ivProfile).setOnClickListener(v ->
                    startActivity(new Intent(this, ProfileActivity.class)));
        }

        loadPets();

        adapter = new PetAdapter(this, filteredPets);
        rvPets.setLayoutManager(new LinearLayoutManager(this));
        rvPets.setAdapter(adapter);

        setupFilters();
        setupSearch();
        setupBottomNav();  // from BaseActivity - handles all 4 nav tabs
    }

    private void loadPets() {
        allPets.add(new Pet("Coco",  "Holland Lop",         "8 months", "Female", "Available", "Bunny", R.drawable.pet_bunny1));
        allPets.add(new Pet("Pip",   "Mini Rex",            "6 months", "Male",   "Available", "Bunny", R.drawable.pet_bunny2));
        allPets.add(new Pet("Luna",  "Tabby",               "1 yr",     "Female", "Available", "Cat",   R.drawable.pet_cat1));
        allPets.add(new Pet("Mochi", "Bengal Mix",          "1 yr",     "Female", "Pending",   "Cat",   R.drawable.pet_cat2));
        allPets.add(new Pet("Max",   "Mixed Breed",         "2 months", "Male",   "Available", "Dog",   R.drawable.pet_dog1));
        allPets.add(new Pet("Bruno", "German Shepherd Mix", "2 yrs",    "Male",   "Available", "Dog",   R.drawable.pet_dog2));
        filteredPets.addAll(allPets);
    }

    private void setupFilters() {
        TextView chipAll     = findViewById(R.id.chipAll);
        TextView chipDogs    = findViewById(R.id.chipDogs);
        TextView chipCats    = findViewById(R.id.chipCats);
        TextView chipBunnies = findViewById(R.id.chipBunnies);
        TextView chipOther   = findViewById(R.id.chipOther);

        chipAll.setOnClickListener(v     -> applyFilter("All"));
        chipDogs.setOnClickListener(v    -> applyFilter("Dog"));
        chipCats.setOnClickListener(v    -> applyFilter("Cat"));
        chipBunnies.setOnClickListener(v -> applyFilter("Bunny"));
        chipOther.setOnClickListener(v   -> applyFilter("Other"));
    }

    private void applyFilter(String type) {
        activeFilter = type;
        filteredPets.clear();
        for (Pet p : allPets) {
            if (type.equals("All") || p.getType().equals(type)) {
                filteredPets.add(p);
            }
        }
        adapter.updateList(filteredPets);
    }

    private void setupSearch() {
        etSearch.addTextChangedListener(new TextWatcher() {
            @Override public void beforeTextChanged(CharSequence s, int start, int count, int after) {}
            @Override public void onTextChanged(CharSequence s, int start, int before, int count) {
                filterBySearch(s.toString());
            }
            @Override public void afterTextChanged(Editable s) {}
        });
    }

    private void filterBySearch(String query) {
        filteredPets.clear();
        for (Pet p : allPets) {
            boolean matchesType = activeFilter.equals("All") || p.getType().equals(activeFilter);
            boolean matchesQuery = p.getName().toLowerCase().contains(query.toLowerCase())
                    || p.getBreed().toLowerCase().contains(query.toLowerCase());
            if (matchesType && matchesQuery) filteredPets.add(p);
        }
        adapter.updateList(filteredPets);
    }
}
