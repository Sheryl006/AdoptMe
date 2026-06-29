package com.example.adoptme;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.firestore.FirebaseFirestore;
import com.google.firebase.firestore.QueryDocumentSnapshot;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class MyApplicationsActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_my_applications);

        findViewById(R.id.ivBack).setOnClickListener(v -> finish());

        RecyclerView rv = findViewById(R.id.rvApplications);
        rv.setLayoutManager(new LinearLayoutManager(this));

        String uid = FirebaseAuth.getInstance().getCurrentUser() != null
                ? FirebaseAuth.getInstance().getCurrentUser().getUid()
                : null;

        if (uid == null) return;

        FirebaseFirestore.getInstance()
                .collection("applications")
                .whereEqualTo("userId", uid)
                .get()
                .addOnSuccessListener(snapshot -> {
                    List<Map<String, Object>> apps = new ArrayList<>();
                    for (QueryDocumentSnapshot doc : snapshot) {
                        apps.add(doc.getData());
                    }

                    if (apps.isEmpty()) {
                        findViewById(R.id.layoutEmpty)
                                .setVisibility(View.VISIBLE);
                        rv.setVisibility(View.GONE);
                    } else {
                        rv.setAdapter(new RecyclerView.Adapter<RecyclerView.ViewHolder>() {
                            @NonNull
                            @Override
                            public RecyclerView.ViewHolder onCreateViewHolder(
                                    @NonNull ViewGroup parent, int viewType) {
                                View v = LayoutInflater.from(parent.getContext())
                                        .inflate(R.layout.item_application,
                                                parent, false);
                                return new RecyclerView.ViewHolder(v) {};
                            }

                            @Override
                            public void onBindViewHolder(
                                    @NonNull RecyclerView.ViewHolder holder,
                                    int position) {
                                Map<String, Object> app = apps.get(position);
                                ((TextView) holder.itemView
                                        .findViewById(R.id.tvAppPetName))
                                        .setText((String) app.get("petName"));
                                ((TextView) holder.itemView
                                        .findViewById(R.id.tvAppStatus))
                                        .setText((String) app.get("status"));
                                ((TextView) holder.itemView
                                        .findViewById(R.id.tvAppReason))
                                        .setText((String) app.get("reason"));
                                ((TextView) holder.itemView
                                        .findViewById(R.id.tvAppDate))
                                        .setText("Submitted · Pending review");
                            }

                            @Override
                            public int getItemCount() { return apps.size(); }
                        });
                    }
                });
    }
}