package com.example.coffeshopapp;

import android.graphics.Bitmap;
import android.os.Bundle;
import android.view.MenuItem;
import android.view.View;
import android.view.animation.DecelerateInterpolator;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;
import com.google.zxing.BarcodeFormat;
import com.journeyapps.barcodescanner.BarcodeEncoder;
import java.text.NumberFormat;
import java.util.Locale;

public class QRActivity extends AppCompatActivity {

    private ImageView imgQRCode;
    private TextView tvOrderId, tvTotal;
    private Button btnDone;
    private CardView qrCard, orderInfoCard;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_qr);

        if (getSupportActionBar() != null) {
            getSupportActionBar().hide();
        }

        imgQRCode = findViewById(R.id.imgQr);
        tvOrderId = findViewById(R.id.tvOrderId);
        tvTotal = findViewById(R.id.tvQrTotal);
        btnDone = findViewById(R.id.btnDone);
        qrCard = findViewById(R.id.qrCard);
        orderInfoCard = findViewById(R.id.orderInfoCard);

        String orderId = getIntent().getStringExtra("orderId");
        double totalPrice = getIntent().getDoubleExtra("totalPrice", 0.0);

        if (orderId != null) {
            tvOrderId.setText("#CS-" + orderId.substring(0, 5).toUpperCase());
            generateQR(orderId);
        }

        NumberFormat format = NumberFormat.getCurrencyInstance(new Locale("in", "ID"));
        format.setMaximumFractionDigits(0);
        tvTotal.setText(format.format(totalPrice));

        // --- ANIMATIONS ---
        
        qrCard.setScaleX(0f);
        qrCard.setScaleY(0f);
        qrCard.animate()
                .scaleX(1f)
                .scaleY(1f)
                .setDuration(800)
                .setInterpolator(new DecelerateInterpolator())
                .start();

        orderInfoCard.setTranslationY(200f);
        orderInfoCard.setAlpha(0f);
        orderInfoCard.animate()
                .translationY(0f)
                .alpha(1f)
                .setDuration(600)
                .setStartDelay(400)
                .setInterpolator(new DecelerateInterpolator())
                .start();

        btnDone.setOnClickListener(v -> {
            v.animate().scaleX(0.9f).scaleY(0.9f).setDuration(100).withEndAction(() -> {
                v.animate().scaleX(1f).scaleY(1f).setDuration(100).start();
                CartManager.clearCart();
                finish();
            }).start();
        });
    }

    private void generateQR(String data) {
        try {
            BarcodeEncoder barcodeEncoder = new BarcodeEncoder();
            Bitmap bitmap = barcodeEncoder.encodeBitmap(data, BarcodeFormat.QR_CODE, 400, 400);
            imgQRCode.setImageBitmap(bitmap);
        } catch (Exception e) {
            e.printStackTrace();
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
