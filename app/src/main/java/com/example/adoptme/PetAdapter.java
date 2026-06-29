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

public class PetAdapter extends RecyclerView.Adapter<PetAdapter.PetViewHolder> {

    private Context context;
    private List<Pet> pets;

    public PetAdapter(Context context, List<Pet> pets) {
        this.context = context;
        this.pets = pets;
    }

    @NonNull
    @Override
    public PetViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.item_pet, parent, false);
        return new PetViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull PetViewHolder holder, int position) {
        Pet pet = pets.get(position);

        holder.tvName.setText(pet.getName());
        holder.tvMeta.setText(pet.getBreed() + " · " + pet.getAge() + " · " + pet.getGender());
        holder.tvStatus.setText(pet.getStatus());
        holder.ivPet.setImageResource(pet.getImageRes());

        if (pet.getStatus().equals("Available")) {
            holder.tvStatus.setBackgroundResource(R.drawable.badge_available);
            holder.tvStatus.setTextColor(context.getColor(R.color.teal_dark));
        } else {
            holder.tvStatus.setBackgroundResource(R.drawable.badge_pending);
            holder.tvStatus.setTextColor(context.getColor(R.color.sand_accent));
        }

        holder.itemView.setOnClickListener(v -> {
            Intent intent = new Intent(context, PetDetailActivity.class);
            intent.putExtra("pet_name", pet.getName());
            intent.putExtra("pet_breed", pet.getBreed());
            intent.putExtra("pet_age", pet.getAge());
            intent.putExtra("pet_gender", pet.getGender());
            intent.putExtra("pet_status", pet.getStatus());
            intent.putExtra("pet_image", pet.getImageRes());
            context.startActivity(intent);
        });
    }

    @Override
    public int getItemCount() { return pets.size(); }

    public void updateList(List<Pet> newList) {
        pets = newList;
        notifyDataSetChanged();
    }

    static class PetViewHolder extends RecyclerView.ViewHolder {
        ImageView ivPet;
        TextView tvName, tvMeta, tvStatus;

        public PetViewHolder(@NonNull View itemView) {
            super(itemView);
            ivPet = itemView.findViewById(R.id.ivPet);
            tvName = itemView.findViewById(R.id.tvPetName);
            tvMeta = itemView.findViewById(R.id.tvPetMeta);
            tvStatus = itemView.findViewById(R.id.tvPetStatus);
        }
    }
}
