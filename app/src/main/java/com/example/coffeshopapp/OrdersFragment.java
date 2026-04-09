package com.example.coffeshopapp;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RadioGroup;
import android.widget.TextView;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import java.text.NumberFormat;
import java.util.List;
import java.util.Locale;
import java.util.UUID;

public class OrdersFragment extends Fragment {

    private LinearLayout ordersContainer;
    private View emptyState;
    private TextView tvTotalPrice;
    private Button btnCheckOut;
    private RadioGroup rgPaymentMethod;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_orders, container, false);

        ordersContainer = view.findViewById(R.id.ordersContainer);
        emptyState = view.findViewById(R.id.emptyState);
        tvTotalPrice = view.findViewById(R.id.tvTotalPrice);
        btnCheckOut = view.findViewById(R.id.btnCheckOut);
        rgPaymentMethod = view.findViewById(R.id.rgPaymentMethod);

        refreshCart(inflater);

        btnCheckOut.setOnClickListener(v -> {
            if (CartManager.getCart().isEmpty()) {
                Toast.makeText(getContext(), "Keranjang kosong", Toast.LENGTH_SHORT).show();
                return;
            }

            int checkedId = rgPaymentMethod.getCheckedRadioButtonId();
            if (checkedId == R.id.rbQR) {
                Intent intent = new Intent(getContext(), QRActivity.class);
                intent.putExtra("orderId", UUID.randomUUID().toString());
                intent.putExtra("totalPrice", CartManager.getTotalPrice());
                startActivity(intent);
            } else {
                Toast.makeText(getContext(), "Pesanan berhasil! Silakan bayar di kasir.", Toast.LENGTH_LONG).show();
                CartManager.clearCart();
                refreshCart(inflater);
            }
        });

        return view;
    }

    private void refreshCart(LayoutInflater inflater) {
        ordersContainer.removeAllViews();
        List<CartItem> cartItems = CartManager.getCart();

        if (cartItems.isEmpty()) {
            emptyState.setVisibility(View.VISIBLE);
            tvTotalPrice.setText("Rp 0");
        } else {
            emptyState.setVisibility(View.GONE);
            for (int i = 0; i < cartItems.size(); i++) {
                final int index = i;
                CartItem item = cartItems.get(i);
                Coffee coffee = item.getCoffee();
                View itemView = inflater.inflate(R.layout.item_cart, ordersContainer, false);
                
                ImageView img = itemView.findViewById(R.id.imgCoffee);
                TextView name = itemView.findViewById(R.id.tvName);
                TextView price = itemView.findViewById(R.id.tvPrice);
                TextView quantity = itemView.findViewById(R.id.tvQuantity);
                ImageView btnCancel = itemView.findViewById(R.id.btnCancel);
                ImageView btnPlus = itemView.findViewById(R.id.btnPlus);
                
                img.setImageResource(coffee.getImageResId());
                name.setText(coffee.getName());
                quantity.setText(String.valueOf(item.getQuantity()));
                
                NumberFormat format = NumberFormat.getCurrencyInstance(new Locale("in", "ID"));
                format.setMaximumFractionDigits(0);
                price.setText(format.format(coffee.getPrice() * item.getQuantity()));

                btnCancel.setOnClickListener(v -> {
                    CartManager.removeItem(index);
                    refreshCart(inflater);
                    Toast.makeText(getContext(), coffee.getName() + " dibatalkan", Toast.LENGTH_SHORT).show();
                });

                btnPlus.setOnClickListener(v -> {
                    CartManager.addQuantity(index);
                    refreshCart(inflater);
                });

                ordersContainer.addView(itemView);
            }
            
            NumberFormat format = NumberFormat.getCurrencyInstance(new Locale("in", "ID"));
            format.setMaximumFractionDigits(0);
            tvTotalPrice.setText(format.format(CartManager.getTotalPrice()));
        }
    }

    @Override
    public void onResume() {
        super.onResume();
        if (getView() != null) {
            refreshCart(LayoutInflater.from(getContext()));
        }
    }
}