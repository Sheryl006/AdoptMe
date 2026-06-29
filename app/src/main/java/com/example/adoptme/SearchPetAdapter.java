package com.example.adoptme;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;

public class SearchPetAdapter extends
        RecyclerView.Adapter<SearchPetAdapter.ViewHolder> {

    private final Context context;
    private List<Pet> pets;

    public SearchPetAdapter(Context context, List<Pet> pets) {
        this.context = context;
        this.pets    = pets;
    }

    public void updateList(List<Pet> newList) {
        pets = newList;
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View v = LayoutInflater.from(context)
                .inflate(R.layout.item_pet_search, parent, false);
        return new ViewHolder(v);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        Pet pet = pets.get(position);

        holder.ivPet.setImageResource(pet.getImageRes());
        holder.tvName.setText(pet.getName());
        holder.tvMeta.setText(pet.getBreed() + " · " + pet.getAge()
                + " · " + pet.getGender());
        holder.tvType.setText(pet.getType());
        holder.tvStatus.setText(pet.getStatus());

        if (pet.getStatus().equals("Available")) {
            holder.tvStatus.setBackgroundResource(R.drawable.badge_available);
            holder.tvStatus.setTextColor(context.getColor(R.color.teal_dark));
        } else {
            holder.tvStatus.setBackgroundResource(R.drawable.badge_pending);
            holder.tvStatus.setTextColor(context.getColor(R.color.sand_accent));
        }

        holder.itemView.setOnClickListener(v -> {
            Intent intent = new Intent(context, PetDetailActivity.class);
            intent.putExtra("pet_name",   pet.getName());
            intent.putExtra("pet_breed",  pet.getBreed());
            intent.putExtra("pet_age",    pet.getAge());
            intent.putExtra("pet_gender", pet.getGender());
            intent.putExtra("pet_status", pet.getStatus());
            intent.putExtra("pet_image",  pet.getImageRes());
            context.startActivity(intent);
        });
    }

    @Override
    public int getItemCount() { return pets.size(); }

    static class ViewHolder extends RecyclerView.ViewHolder {
        ImageView ivPet;
        TextView tvName, tvMeta, tvType, tvStatus;

        ViewHolder(@NonNull View itemView) {
            super(itemView);
            ivPet    = itemView.findViewById(R.id.ivSearchPet);
            tvName   = itemView.findViewById(R.id.tvSearchPetName);
            tvMeta   = itemView.findViewById(R.id.tvSearchPetMeta);
            tvType   = itemView.findViewById(R.id.tvSearchPetType);
            tvStatus = itemView.findViewById(R.id.tvSearchPetStatus);
        }
    }
}