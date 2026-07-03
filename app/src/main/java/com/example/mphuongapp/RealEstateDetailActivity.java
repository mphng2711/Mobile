package com.example.mphuongapp;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.bumptech.glide.Glide;
import com.google.android.material.button.MaterialButton;

public class RealEstateDetailActivity extends AppCompatActivity {

    public static final String EXTRA_TITLE    = "title";
    public static final String EXTRA_THUMB    = "thumb";
    public static final String EXTRA_PRICE    = "price";
    public static final String EXTRA_LOCATION = "location";
    public static final String EXTRA_URL      = "url";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_real_estate_detail);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);
        toolbar.setNavigationOnClickListener(v -> finish());

        String title    = getIntent().getStringExtra(EXTRA_TITLE);
        String thumb    = getIntent().getStringExtra(EXTRA_THUMB);
        String price    = getIntent().getStringExtra(EXTRA_PRICE);
        String location = getIntent().getStringExtra(EXTRA_LOCATION);
        String url      = getIntent().getStringExtra(EXTRA_URL);

        ImageView imgDetail       = findViewById(R.id.imgDetail);
        TextView txtDetailTitle   = findViewById(R.id.txtDetailTitle);
        TextView txtDetailPrice   = findViewById(R.id.txtDetailPrice);
        TextView txtDetailLocation= findViewById(R.id.txtDetailLocation);
        TextView txtDetailUrl     = findViewById(R.id.txtDetailUrl);
        MaterialButton btnOpenUrl = findViewById(R.id.btnOpenUrl);

        Glide.with(this)
                .load(thumb)
                .placeholder(android.R.color.darker_gray)
                .centerCrop()
                .into(imgDetail);

        txtDetailTitle.setText(title);
        txtDetailPrice.setText(price);
        txtDetailLocation.setText(location);
        txtDetailUrl.setText(url);

        btnOpenUrl.setOnClickListener(v -> {
            Intent intent = new Intent(Intent.ACTION_VIEW, Uri.parse(url));
            startActivity(intent);
        });
    }
}
