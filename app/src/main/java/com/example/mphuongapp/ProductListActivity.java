package com.example.mphuongapp;

import android.os.Bundle;
import android.widget.ListView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.mphuongapp.dals.ProductDAO;

import java.util.ArrayList;

import adapters.ProductAdapter;
import models.Product;

public class ProductListActivity extends AppCompatActivity {

    ListView lvProducts;
    ArrayList<Product> products;
    ProductAdapter productAdapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_product_list);

        String categoryID = getIntent().getStringExtra("CATEGORY_ID");
        String categoryName = getIntent().getStringExtra("CATEGORY_NAME");

        if (getSupportActionBar() != null) {
            getSupportActionBar().setTitle(categoryName);
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        }

        lvProducts = findViewById(R.id.lvProducts);
        products = ProductDAO.getProductsByCategory(this, categoryID);
        productAdapter = new ProductAdapter(this, R.layout.item_product, products);
        lvProducts.setAdapter(productAdapter);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main_product), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }

    @Override
    public boolean onSupportNavigateUp() {
        finish();
        return true;
    }
}
