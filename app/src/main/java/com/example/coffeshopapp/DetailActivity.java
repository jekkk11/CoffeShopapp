package com.example.coffeshopapp;

import android.os.Bundle;
import android.view.View;
import android.view.animation.AnticipateOvershootInterpolator;
import android.view.animation.DecelerateInterpolator;
import android.widget.Button;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.SeekBar;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import java.text.NumberFormat;
import java.util.Locale;

public class DetailActivity extends AppCompatActivity {

    private ImageView imgDetail;
    private TextView tvName, tvPrice, tvQuantity, tvDescription;
    private TextView btnMinus, btnPlus;
    private TextView sizeS, sizeM, sizeL;
    private Button btnAddToCart;
    private ImageButton btnBack;
    private Coffee coffee;
    private int quantity = 1;
    private SeekBar sugarSeekBar;
    private TextView tvSugarPercent;
    
    private String selectedSize = "Medium";
    private double sizeMultiplier = 1.0;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        
        overridePendingTransition(android.R.anim.fade_in, android.R.anim.fade_out);
        setContentView(R.layout.activity_detail);

        if (getSupportActionBar() != null) {
            getSupportActionBar().hide();
        }

        imgDetail = findViewById(R.id.imgDetail);
        tvName = findViewById(R.id.tvDetailName);
        tvPrice = findViewById(R.id.tvDetailPrice);
        tvQuantity = findViewById(R.id.tvQuantity);
        tvDescription = findViewById(R.id.tvDescription);
        btnMinus = findViewById(R.id.btnMinus);
        btnPlus = findViewById(R.id.btnPlus);
        sizeS = findViewById(R.id.sizeS);
        sizeM = findViewById(R.id.sizeM);
        sizeL = findViewById(R.id.sizeL);
        btnAddToCart = findViewById(R.id.btnAddToCart);
        btnBack = findViewById(R.id.btnBack);
        sugarSeekBar = findViewById(R.id.sugarSeekBar);
        tvSugarPercent = findViewById(R.id.tvSugarPercent);

        coffee = (Coffee) getIntent().getSerializableExtra("coffee");

        if (coffee != null) {
            imgDetail.setImageResource(coffee.getImageResId());
            tvName.setText(coffee.getName());
            updatePrice();
        }

        // Sugar level listener
        sugarSeekBar.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() {
            @Override
            public void onProgressChanged(SeekBar seekBar, int progress, boolean fromUser) {
                if (tvSugarPercent != null) {
                    tvSugarPercent.setText(progress + "%");
                }
            }

            @Override
            public void onStartTrackingTouch(SeekBar seekBar) {}

            @Override
            public void onStopTrackingTouch(SeekBar seekBar) {}
        });

        // --- ANIMATIONS ---
        
        // Image Scale Animation
        imgDetail.setScaleX(1.2f);
        imgDetail.setScaleY(1.2f);
        imgDetail.animate()
                .scaleX(1f)
                .scaleY(1f)
                .setDuration(1000)
                .setInterpolator(new DecelerateInterpolator())
                .start();

        // Content Slide Up
        View infoSection = findViewById(R.id.infoSection);
        infoSection.setTranslationY(200f);
        infoSection.setAlpha(0f);
        infoSection.animate()
                .translationY(0f)
                .alpha(1f)
                .setDuration(800)
                .setStartDelay(300)
                .setInterpolator(new DecelerateInterpolator())
                .start();

        // Quantity Logic
        btnPlus.setOnClickListener(v -> {
            quantity++;
            tvQuantity.setText(String.valueOf(quantity));
            updatePrice();
            v.animate().scaleX(1.2f).scaleY(1.2f).setDuration(100).withEndAction(() -> 
                v.animate().scaleX(1f).scaleY(1f).setDuration(100).start()
            ).start();
        });

        btnMinus.setOnClickListener(v -> {
            if (quantity > 1) {
                quantity--;
                tvQuantity.setText(String.valueOf(quantity));
                updatePrice();
                v.animate().scaleX(1.2f).scaleY(1.2f).setDuration(100).withEndAction(() -> 
                    v.animate().scaleX(1f).scaleY(1f).setDuration(100).start()
                ).start();
            }
        });

        // Size Selector Logic
        sizeS.setOnClickListener(v -> {
            selectedSize = "Small";
            sizeMultiplier = 0.8;
            selectSize(sizeS);
            updatePrice();
        });
        sizeM.setOnClickListener(v -> {
            selectedSize = "Medium";
            sizeMultiplier = 1.0;
            selectSize(sizeM);
            updatePrice();
        });
        sizeL.setOnClickListener(v -> {
            selectedSize = "Large";
            sizeMultiplier = 1.2;
            selectSize(sizeL);
            updatePrice();
        });

        btnBack.setOnClickListener(v -> onBackPressed());

        btnAddToCart.setOnClickListener(v -> {
            v.animate().scaleX(0.9f).scaleY(0.9f).setDuration(100).withEndAction(() -> {
                v.animate().scaleX(1f).scaleY(1f).setDuration(100).start();
                if (coffee != null) {
                    // Create a modified coffee object with the calculated price for the cart
                    Coffee cartCoffee = new Coffee(
                        coffee.getName() + " (" + selectedSize + ")",
                        coffee.getImageResId(),
                        coffee.getPrice() * sizeMultiplier,
                        coffee.getCategory()
                    );
                    
                    for(int i=0; i<quantity; i++) {
                        CartManager.addItem(cartCoffee);
                    }
                    Toast.makeText(this, "Added to cart", Toast.LENGTH_SHORT).show();
                    finish();
                }
            }).start();
        });
    }

    private void selectSize(TextView selectedSizeView) {
        sizeS.setBackgroundResource(R.drawable.category_bg_inactive);
        sizeS.setTextColor(getResources().getColor(R.color.primary));
        sizeM.setBackgroundResource(R.drawable.category_bg_inactive);
        sizeM.setTextColor(getResources().getColor(R.color.primary));
        sizeL.setBackgroundResource(R.drawable.category_bg_inactive);
        sizeL.setTextColor(getResources().getColor(R.color.primary));

        selectedSizeView.setBackgroundResource(R.drawable.category_bg_active);
        selectedSizeView.setTextColor(getResources().getColor(R.color.white));
        
        selectedSizeView.animate().scaleX(1.1f).scaleY(1.1f).setDuration(150).withEndAction(() -> 
            selectedSizeView.animate().scaleX(1f).scaleY(1f).setDuration(100).start()
        ).start();
    }

    private void updatePrice() {
        if (coffee != null) {
            double totalPrice = (coffee.getPrice() * sizeMultiplier) * quantity;
            NumberFormat format = NumberFormat.getCurrencyInstance(new Locale("in", "ID"));
            format.setMaximumFractionDigits(0);
            tvPrice.setText(format.format(totalPrice));
        }
    }
}
