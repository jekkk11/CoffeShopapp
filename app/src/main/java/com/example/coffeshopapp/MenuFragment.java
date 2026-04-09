package com.example.coffeshopapp;

import android.os.Bundle;
import android.os.Handler;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.DecelerateInterpolator;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.List;

public class MenuFragment extends Fragment {

    private RecyclerView rvCoffee;
    private List<Coffee> allItems;
    private List<Coffee> filteredList;
    private CoffeeAdapter adapter;
    private View catAll, catDessert, catIceCream;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_menu, container, false);

        rvCoffee = view.findViewById(R.id.rvCoffee);
        catAll = view.findViewById(R.id.catAll);
        catDessert = view.findViewById(R.id.catDessert);
        catIceCream = view.findViewById(R.id.catIceCream);

        initData();

        filteredList = new ArrayList<>(allItems);
        adapter = new CoffeeAdapter(getContext(), filteredList);

        rvCoffee.setLayoutManager(new GridLayoutManager(getContext(), 2));
        rvCoffee.setAdapter(adapter);

        catAll.setOnClickListener(v -> filterCategory("All"));
        catDessert.setOnClickListener(v -> filterCategory("Dessert"));
        catIceCream.setOnClickListener(v -> filterCategory("Ice Cream"));

        return view;
    }

    private void initData() {
        allItems = new ArrayList<>();
        allItems.add(new Coffee("Cappuccino", R.drawable.capucino, 25000, "Coffee"));
        allItems.add(new Coffee("Latte", R.drawable.latte, 28000, "Coffee"));
        allItems.add(new Coffee("Espresso", R.drawable.expreeso, 20000, "Coffee"));
        allItems.add(new Coffee("Mocha", R.drawable.mocha, 30000, "Coffee"));
        allItems.add(new Coffee("Cheesecake", R.drawable.chescake, 35000, "Dessert"));
        allItems.add(new Coffee("Brownies", R.drawable.brownies, 25000, "Dessert"));
        allItems.add(new Coffee("Vanilla Ice", R.drawable.vanila, 22000, "Ice Cream"));
        allItems.add(new Coffee("Choco Ice", R.drawable.icecream, 22000, "Ice Cream"));
    }

    private void filterCategory(String category) {
        filteredList.clear();
        if (category.equals("All")) {
            filteredList.addAll(allItems);
        } else {
            for (Coffee item : allItems) {
                if (item.getCategory().equals(category)) {
                    filteredList.add(item);
                }
            }
        }
        adapter.notifyDataSetChanged();
        updateCategoryStyles(category);
    }

    private void updateCategoryStyles(String selected) {
        updateStyle(catAll, selected.equals("All"));
        updateStyle(catDessert, selected.equals("Dessert"));
        updateStyle(catIceCream, selected.equals("Ice Cream"));
    }

    private void updateStyle(View view, boolean isActive) {
        TextView tv = null;
        if (view instanceof TextView) {
            tv = (TextView) view;
        } else if (view instanceof android.view.ViewGroup) {
            android.view.ViewGroup vg = (android.view.ViewGroup) view;
            for (int i = 0; i < vg.getChildCount(); i++) {
                if (vg.getChildAt(i) instanceof TextView) {
                    tv = (TextView) vg.getChildAt(i);
                    break;
                }
            }
        }

        if (tv == null) return;

        if (isActive) {
            tv.setTextColor(getResources().getColor(R.color.orange));
            View dot = null;
            if (view instanceof android.view.ViewGroup) {
                android.view.ViewGroup vg = (android.view.ViewGroup) view;
                if (vg.getChildCount() > 1) {
                    dot = vg.getChildAt(1);
                }
            }
            if (dot != null) dot.setVisibility(View.VISIBLE);
        } else {
            tv.setTextColor(getResources().getColor(R.color.gray));
            View dot = null;
            if (view instanceof android.view.ViewGroup) {
                android.view.ViewGroup vg = (android.view.ViewGroup) view;
                if (vg.getChildCount() > 1) {
                    dot = vg.getChildAt(1);
                }
            }
            if (dot != null) dot.setVisibility(View.INVISIBLE);
        }
    }
}