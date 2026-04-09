package com.example.coffeshopapp;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

public class ProfileFragment extends Fragment {

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_profile, container, false);

        // Setup menu items
        setupMenu(view.findViewById(R.id.menuAccount), "Edit Profile", R.drawable.profile);
        setupMenu(view.findViewById(R.id.menuFinancial), "Payment Methods", android.R.drawable.ic_menu_agenda);
        setupMenu(view.findViewById(R.id.menuCustomization), "Appearance", android.R.drawable.ic_menu_manage);
        setupMenu(view.findViewById(R.id.menuLinks), "Social Links", android.R.drawable.ic_menu_share);
        
        setupMenu(view.findViewById(R.id.menuSwitching), "Switch Account", android.R.drawable.ic_menu_directions);
        setupMenu(view.findViewById(R.id.menuDelete), "Delete Account", android.R.drawable.ic_menu_delete);
        
        setupMenu(view.findViewById(R.id.menuSearchFAQ), "FAQ", android.R.drawable.ic_menu_search);
        setupMenu(view.findViewById(R.id.menuContactSupport), "Contact Support", android.R.drawable.ic_menu_send);
        
        setupMenu(view.findViewById(R.id.menuAppUpdates), "Check for Updates", android.R.drawable.ic_menu_upload);

        return view;
    }

    private void setupMenu(View menuView, String title, int iconRes) {
        if (menuView == null) return;
        
        TextView tvTitle = menuView.findViewById(R.id.menuTitle);
        android.widget.ImageView imgIcon = menuView.findViewById(R.id.menuIcon);
        
        if (tvTitle != null) tvTitle.setText(title);
        if (imgIcon != null && iconRes != 0) imgIcon.setImageResource(iconRes);
        
        menuView.setOnClickListener(v -> {
            Toast.makeText(getContext(), title + " clicked", Toast.LENGTH_SHORT).show();
            // Anda bisa menambahkan logic Intent di sini, contoh:
            // if (title.equals("Edit Profile")) { 
            //    startActivity(new Intent(getActivity(), EditProfileActivity.class)); 
            // }
        });
    }
}