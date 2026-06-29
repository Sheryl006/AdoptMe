package com.example.adoptme;

import android.content.Intent;
import androidx.appcompat.app.AppCompatActivity;

public class BaseActivity extends AppCompatActivity {

    protected void setupBottomNav() {
        // Home
        if (findViewById(R.id.navHome) != null) {
            findViewById(R.id.navHome).setOnClickListener(v -> {
                if (!(this instanceof HomeActivity)) {
                    startActivity(new Intent(this, HomeActivity.class));
                    overridePendingTransition(0, 0);
                }
            });
        }
        // Search
        if (findViewById(R.id.navSearch) != null) {
            findViewById(R.id.navSearch).setOnClickListener(v -> {
                if (!(this instanceof SearchActivity)) {
                    startActivity(new Intent(this, SearchActivity.class));
                    overridePendingTransition(0, 0);
                }
            });
        }
        // Saved
        if (findViewById(R.id.navSaved) != null) {
            findViewById(R.id.navSaved).setOnClickListener(v -> {
                if (!(this instanceof SavedActivity)) {
                    startActivity(new Intent(this, SavedActivity.class));
                    overridePendingTransition(0, 0);
                }
            });
        }
        // Profile
        if (findViewById(R.id.navProfile) != null) {
            findViewById(R.id.navProfile).setOnClickListener(v -> {
                if (!(this instanceof ProfileActivity)) {
                    startActivity(new Intent(this, ProfileActivity.class));
                    overridePendingTransition(0, 0);
                }
            });
        }
    }

    // Highlights the active tab
    protected void setActiveNav(int activeId) {
        int[] navIds = {R.id.navHome, R.id.navSearch,
                R.id.navSaved, R.id.navProfile};
        for (int id : navIds) {
            if (findViewById(id) != null) {
                android.widget.TextView label =
                        ((android.view.ViewGroup) findViewById(id))
                                .findViewWithTag("label");
            }
        }
    }
}