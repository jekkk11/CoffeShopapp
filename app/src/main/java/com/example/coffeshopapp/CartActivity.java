package com.example.coffeshopapp;

import android.content.Intent;
import android.os.Bundle;
import android.view.MenuItem;
import android.view.View;
import android.widget.Button;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.TextView;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.text.NumberFormat;
import java.util.Locale;
import java.util.UUID;

public class CartActivity extends AppCompatActivity {

    private RecyclerView rvCart;
    private TextView tvTotal;
    private RadioGroup rgPayment;
    private Button btnOrder;
    private CartAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_cart);

        if (getSupportActionBar() != null) {
            getSupportActionBar().hide(); // Hide action bar for modern look
        }

        rvCart = findViewById(R.id.rvCart);
        tvTotal = findViewById(R.id.tvCartTotal);
        rgPayment = findViewById(R.id.rgPayment);
        btnOrder = findViewById(R.id.btnOrder);

        adapter = new CartAdapter(this, CartManager.getCart(), this::updateTotal);
        rvCart.setLayoutManager(new LinearLayoutManager(this));
        rvCart.setAdapter(adapter);

        updateTotal();

        btnOrder.setOnClickListener(v -> {
            if (CartManager.getCart().isEmpty()) {
                Toast.makeText(CartActivity.this, "Cart is empty", Toast.LENGTH_SHORT).show();
                return;
            }
            processOrder();
        });
    }

    private void updateTotal() {
        NumberFormat format = NumberFormat.getCurrencyInstance(new Locale("in","ID"));
        format.setMaximumFractionDigits(0);
        tvTotal.setText(format.format(CartManager.getTotalPrice()));
    }

    private void processOrder() {
        int selectedId = rgPayment.getCheckedRadioButtonId();
        RadioButton rb = findViewById(selectedId);
        String paymentMethod = rb.getText().toString();

        Toast.makeText(CartActivity.this, "Order Placed Successfully via " + paymentMethod, Toast.LENGTH_SHORT).show();

        if (paymentMethod.equals("QRIS")) {
            Intent intent = new Intent(CartActivity.this, QRActivity.class);
            // FIXED: Pass orderId and totalPrice to QRActivity
            intent.putExtra("orderId", UUID.randomUUID().toString());
            intent.putExtra("totalPrice", CartManager.getTotalPrice());
            startActivity(intent);
        } else {
            CartManager.clearCart();
            finish();
        }
    }

    @Override
    public boolean onOptionsItemSelected(@NonNull MenuItem item) {
        if (item.getItemId() == android.R.id.home) {
            onBackPressed();
            return true;
        }
        return super.onOptionsItemSelected(item);
    }
}
