package com.example.adoptme;

import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.widget.EditText;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.List;

public class SearchActivity extends BaseActivity {

    private List<Pet> allPets = new ArrayList<>();
    private List<Pet> filteredPets = new ArrayList<>();
    private SearchPetAdapter adapter;
    private String activeFilter = "All";
    private TextView tvResultCount;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_search);

        RecyclerView rvResults = findViewById(R.id.rvSearchResults);
        EditText etSearch      = findViewById(R.id.etSearch);
        tvResultCount          = findViewById(R.id.tvResultCount);

        findViewById(R.id.ivBack).setOnClickListener(v -> finish());

        loadPets();

        adapter = new SearchPetAdapter(this, filteredPets);
        rvResults.setLayoutManager(new LinearLayoutManager(this));
        rvResults.setAdapter(adapter);

        updateResultCount();
        setupChips();
        setupBottomNav();

        etSearch.addTextChangedListener(new TextWatcher() {
            @Override public void beforeTextChanged(
                    CharSequence s, int start, int count, int after) {}
            @Override public void onTextChanged(
                    CharSequence s, int start, int before, int count) {
                filterBySearch(s.toString());
            }
            @Override public void afterTextChanged(Editable s) {}
        });
    }

    private void loadPets() {
        allPets.add(new Pet("Max",   "Labrador",        "2 yrs",  "Male",   "Available", "Dog",   R.drawable.pet_dog1));
        allPets.add(new Pet("Bella", "German Shepherd", "1 yr",   "Female", "Available", "Dog",   R.drawable.pet_dog2));
        allPets.add(new Pet("Luna",  "Tabby",           "1 yr",   "Female", "Available", "Cat",   R.drawable.pet_cat1));
        allPets.add(new Pet("Mochi", "Bengal Mix",      "1 yr",   "Female", "Pending",   "Cat",   R.drawable.pet_cat2));
        allPets.add(new Pet("Coco",  "Holland Lop",     "8 mths", "Female", "Available", "Bunny", R.drawable.pet_bunny1));
        allPets.add(new Pet("Bruno", "Mixed Breed",     "2 yrs",  "Male",   "Available", "Dog",   R.drawable.pet_dog2));
        allPets.add(new Pet("Pip",   "Mini Rex",        "6 mths", "Male",   "Available", "Bunny", R.drawable.pet_bunny2));
        filteredPets.addAll(allPets);
    }

    private void setupChips() {
        TextView chipAll     = findViewById(R.id.chipAll);
        TextView chipDogs    = findViewById(R.id.chipDogs);
        TextView chipCats    = findViewById(R.id.chipCats);
        TextView chipBunnies = findViewById(R.id.chipBunnies);
        TextView chipOther   = findViewById(R.id.chipOther);

        chipAll.setOnClickListener(v -> {
            setActiveChip(chipAll, chipDogs, chipCats, chipBunnies, chipOther);
            applyFilter("All");
        });
        chipDogs.setOnClickListener(v -> {
            setActiveChip(chipDogs, chipAll, chipCats, chipBunnies, chipOther);
            applyFilter("Dog");
        });
        chipCats.setOnClickListener(v -> {
            setActiveChip(chipCats, chipAll, chipDogs, chipBunnies, chipOther);
            applyFilter("Cat");
        });
        chipBunnies.setOnClickListener(v -> {
            setActiveChip(chipBunnies, chipAll, chipDogs, chipCats, chipOther);
            applyFilter("Bunny");
        });
        chipOther.setOnClickListener(v -> {
            setActiveChip(chipOther, chipAll, chipDogs, chipCats, chipBunnies);
            applyFilter("Other");
        });
    }

    private void setActiveChip(TextView active, TextView... inactive) {
        active.setBackgroundResource(R.drawable.chip_active);
        active.setTextColor(getColor(R.color.white));
        for (TextView chip : inactive) {
            chip.setBackgroundResource(R.drawable.chip_inactive);
            chip.setTextColor(getColor(R.color.text_dark));
        }
    }

    private void applyFilter(String type) {
        activeFilter = type;
        EditText etSearch = findViewById(R.id.etSearch);
        filterBySearch(etSearch.getText().toString());
    }

    private void filterBySearch(String query) {
        filteredPets.clear();
        for (Pet p : allPets) {
            boolean matchesType = activeFilter.equals("All")
                    || p.getType().equals(activeFilter);
            boolean matchesQuery = query.isEmpty()
                    || p.getName().toLowerCase().contains(query.toLowerCase())
                    || p.getBreed().toLowerCase().contains(query.toLowerCase());
            if (matchesType && matchesQuery) {
                filteredPets.add(p);
            }
        }
        adapter.updateList(filteredPets);
        updateResultCount();
    }

    private void updateResultCount() {
        tvResultCount.setText(filteredPets.size()
                + " pet" + (filteredPets.size() == 1 ? "" : "s") + " found");
    }
}