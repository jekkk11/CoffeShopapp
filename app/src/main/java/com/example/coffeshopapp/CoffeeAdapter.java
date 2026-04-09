package com.example.coffeshopapp;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.appcompat.widget.AppCompatImageButton;
import androidx.core.app.ActivityOptionsCompat;
import androidx.recyclerview.widget.RecyclerView;
import java.text.NumberFormat;
import java.util.List;
import java.util.Locale;

public class CoffeeAdapter extends RecyclerView.Adapter<CoffeeAdapter.CoffeeViewHolder> {

    private Context context;
    private List<Coffee> coffeeList;

    public CoffeeAdapter(Context context, List<Coffee> coffeeList) {
        this.context = context;
        this.coffeeList = coffeeList;
    }

    @NonNull
    @Override
    public CoffeeViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.item_coffee, parent, false);
        return new CoffeeViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull CoffeeViewHolder holder, int position) {
        Coffee coffee = coffeeList.get(position);
        
        holder.name.setText(coffee.getName());
        
        NumberFormat format = NumberFormat.getCurrencyInstance(new Locale("in", "ID"));
        format.setMaximumFractionDigits(0);
        holder.price.setText(format.format(coffee.getPrice()));
        
        holder.imgCoffee.setImageResource(coffee.getImageResId());

        // 4. ANIMASI RECYCLERVIEW (Item fade in + slide up)
        holder.itemView.setAlpha(0f);
        holder.itemView.setTranslationY(100f);
        holder.itemView.animate()
                .alpha(1f)
                .translationY(0f)
                .setDuration(300)
                .setStartDelay(position * 50)
                .setInterpolator(new DecelerateInterpolator())
                .start();

        holder.itemView.setOnClickListener(v -> {
            // 2. ANIMASI KLIK ITEM (SCALE SMOOTH)
            v.animate()
                    .scaleX(0.95f)
                    .scaleY(0.95f)
                    .setDuration(150)
                    .setInterpolator(new DecelerateInterpolator())
                    .withEndAction(() -> {
                        v.animate()
                                .scaleX(1f)
                                .scaleY(1f)
                                .setDuration(150)
                                .setInterpolator(new AccelerateInterpolator())
                                .withEndAction(() -> {
                                    Intent intent = new Intent(context, DetailActivity.class);
                                    intent.putExtra("coffee", coffee);
                                    
                                    // 1. SHARED ELEMENT TRANSITION
                                    ActivityOptionsCompat options = ActivityOptionsCompat.makeSceneTransitionAnimation(
                                            (Activity) context, holder.imgCoffee, "coffee_image");
                                    
                                    context.startActivity(intent, options.toBundle());
                                }).start();
                    }).start();
        });

        holder.btnAddQuick.setOnClickListener(v -> {
            CartManager.addItem(coffee);
            Toast.makeText(context, coffee.getName() + " added to cart", Toast.LENGTH_SHORT).show();
            
            v.animate().scaleX(1.2f).scaleY(1.2f).setDuration(100).withEndAction(() -> 
                v.animate().scaleX(1f).scaleY(1f).setDuration(100).start()
            ).start();
        });
    }

    @Override
    public int getItemCount() {
        return coffeeList.size();
    }

    public static class CoffeeViewHolder extends RecyclerView.ViewHolder {
        ImageView imgCoffee;
        TextView name, price;
        AppCompatImageButton btnAddQuick;

        public CoffeeViewHolder(@NonNull View itemView) {
            super(itemView);
            imgCoffee = itemView.findViewById(R.id.imgCoffee);
            name = itemView.findViewById(R.id.name);
            price = itemView.findViewById(R.id.price);
            btnAddQuick = itemView.findViewById(R.id.btnAddQuick);
        }
    }
}
