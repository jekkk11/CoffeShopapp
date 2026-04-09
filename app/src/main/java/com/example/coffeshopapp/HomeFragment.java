package com.example.coffeshopapp;

import android.content.res.ColorStateList;
import android.graphics.Typeface;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.Fragment;
import java.util.ArrayList;
import java.util.List;

public class HomeFragment extends Fragment {

    private LinearLayout recommendationContainer;
    private LinearLayout popularContainer;
    private View btnCoffee, btnCake, btnSnacks;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_home, container, false);

        recommendationContainer = view.findViewById(R.id.recommendationContainer);
        popularContainer = view.findViewById(R.id.popularContainer);
        
        btnCoffee = view.findViewById(R.id.btnCoffee);
        btnCake = view.findViewById(R.id.btnCake);
        btnSnacks = view.findViewById(R.id.btnSnacks);

        updateRecommendations("Coffee", inflater);
        setupPopularItems(inflater);

        btnCoffee.setOnClickListener(v -> updateRecommendations("Coffee", inflater));
        btnCake.setOnClickListener(v -> updateRecommendations("Dessert", inflater));
        btnSnacks.setOnClickListener(v -> updateRecommendations("Snacks", inflater));

        return view;
    }

    private void updateRecommendations(String category, LayoutInflater inflater) {
        recommendationContainer.removeAllViews();
        List<Coffee> recommendations = new ArrayList<>();
        
        if (category.equals("Coffee")) {
            recommendations.add(new Coffee("Iced Americano", R.drawable.expreeso, 25000, "Coffee"));
            recommendations.add(new Coffee("Hot Cappuccino", R.drawable.capucino, 28000, "Coffee"));
            recommendations.add(new Coffee("Iced Coffee Sweet", R.drawable.latte, 30000, "Coffee"));
        } else if (category.equals("Dessert")) {
            recommendations.add(new Coffee("Cheesecake", R.drawable.chescake, 35000, "Dessert"));
            recommendations.add(new Coffee("Brownies", R.drawable.brownies, 25000, "Dessert"));
        } else if (category.equals("Snacks")) {
            // Placeholder for snacks, using some desserts/coffee for now
            recommendations.add(new Coffee("Vanilla Ice", R.drawable.vanila, 22000, "Ice Cream"));
            recommendations.add(new Coffee("Choco Ice", R.drawable.icecream, 22000, "Ice Cream"));
        }

        for (Coffee coffee : recommendations) {
            View itemView = inflater.inflate(R.layout.item_recommendation, recommendationContainer, false);
            ImageView img = itemView.findViewById(R.id.imgCoffee);
            TextView name = itemView.findViewById(R.id.tvName);
            TextView price = itemView.findViewById(R.id.tvPrice);

            img.setImageResource(coffee.getImageResId());
            name.setText(coffee.getName());
            price.setText("Rp " + coffee.getPrice());

            itemView.setOnClickListener(v -> {
                CartManager.addItem(coffee);
            });

            recommendationContainer.addView(itemView);
        }

        updateCategoryUI(category);
    }

    private void updateCategoryUI(String category) {
        resetButtonStyle(btnCoffee);
        resetButtonStyle(btnCake);
        resetButtonStyle(btnSnacks);

        if (category.equals("Coffee")) {
            setSelectedButtonStyle(btnCoffee);
        } else if (category.equals("Dessert")) {
            setSelectedButtonStyle(btnCake);
        } else if (category.equals("Snacks")) {
            setSelectedButtonStyle(btnSnacks);
        }
    }

    private void resetButtonStyle(View view) {
        view.setBackgroundResource(R.drawable.rounded_bg);
        view.getBackground().setTint(ContextCompat.getColor(getContext(), R.color.light_gray));
        
        LinearLayout layout = (LinearLayout) view;
        ImageView img = (ImageView) layout.getChildAt(0);
        TextView tv = (TextView) layout.getChildAt(1);
        
        img.setImageTintList(ColorStateList.valueOf(ContextCompat.getColor(getContext(), R.color.gray)));
        tv.setTextColor(ContextCompat.getColor(getContext(), R.color.gray));
        tv.setTypeface(null, Typeface.NORMAL);
    }

    private void setSelectedButtonStyle(View view) {
        view.setBackgroundResource(R.drawable.button_primary_rounded);
        view.getBackground().setTint(ContextCompat.getColor(getContext(), R.color.primary_dark));
        
        LinearLayout layout = (LinearLayout) view;
        ImageView img = (ImageView) layout.getChildAt(0);
        TextView tv = (TextView) layout.getChildAt(1);
        
        img.setImageTintList(ColorStateList.valueOf(ContextCompat.getColor(getContext(), R.color.white)));
        tv.setTextColor(ContextCompat.getColor(getContext(), R.color.white));
        tv.setTypeface(null, Typeface.BOLD);
    }

    private void setupPopularItems(LayoutInflater inflater) {
        popularContainer.removeAllViews();
        List<Coffee> popular = new ArrayList<>();
        popular.add(new Coffee("Cold Chocolate Coffee", R.drawable.mocha, 35000, "Coffee"));
        popular.add(new Coffee("Caramel Latte", R.drawable.latte, 32000, "Coffee"));

        for (Coffee coffee : popular) {
            View itemView = inflater.inflate(R.layout.item_popular, popularContainer, false);
            ImageView img = itemView.findViewById(R.id.imgCoffee);
            TextView name = itemView.findViewById(R.id.tvName);
            TextView price = itemView.findViewById(R.id.tvPrice);

            img.setImageResource(coffee.getImageResId());
            name.setText(coffee.getName());
            price.setText("Rp " + coffee.getPrice());

            itemView.setOnClickListener(v -> {
                CartManager.addItem(coffee);
            });

            popularContainer.addView(itemView);
        }
    }
}