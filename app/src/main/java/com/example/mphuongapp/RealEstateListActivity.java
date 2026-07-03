package com.example.mphuongapp;

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.ListView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import org.json.JSONArray;
import org.json.JSONObject;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.ArrayList;

import adapters.RealEstateAdapter;
import models.RealEstateItem;

public class RealEstateListActivity extends AppCompatActivity {

    private static final String API_URL = "https://raovat.tuoitre.vn/api/list/list-top-ttorv";

    ListView lvRealEstate;
    LinearLayout layoutLoading;
    LinearLayout layoutError;

    ArrayList<RealEstateItem> items = new ArrayList<>();
    RealEstateAdapter adapter;

    Handler mainHandler = new Handler(Looper.getMainLooper());

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_real_estate_list);

        lvRealEstate = findViewById(R.id.lvRealEstate);
        layoutLoading = findViewById(R.id.layoutLoading);
        layoutError = findViewById(R.id.layoutError);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        adapter = new RealEstateAdapter(this, items);
        lvRealEstate.setAdapter(adapter);

        lvRealEstate.setOnItemClickListener((parent, view, position, id) -> {
            RealEstateItem item = items.get(position);
            Intent intent = new Intent(this, RealEstateDetailActivity.class);
            intent.putExtra(RealEstateDetailActivity.EXTRA_TITLE,    item.getTitle());
            intent.putExtra(RealEstateDetailActivity.EXTRA_THUMB,    item.getThumb());
            intent.putExtra(RealEstateDetailActivity.EXTRA_PRICE,    item.getPrice());
            intent.putExtra(RealEstateDetailActivity.EXTRA_LOCATION, item.getLocation());
            intent.putExtra(RealEstateDetailActivity.EXTRA_URL,      item.getUrl());
            startActivity(intent);
        });

        findViewById(R.id.btnRetry).setOnClickListener(v -> fetchData());

        fetchData();
    }

    private void fetchData() {
        showLoading();
        new Thread(() -> {
            try {
                HttpURLConnection conn = (HttpURLConnection) new URL(API_URL).openConnection();
                conn.setRequestMethod("GET");
                conn.setConnectTimeout(10000);
                conn.setReadTimeout(10000);
                conn.setRequestProperty("Accept", "application/json");

                BufferedReader reader = new BufferedReader(
                        new InputStreamReader(conn.getInputStream()));
                StringBuilder sb = new StringBuilder();
                String line;
                while ((line = reader.readLine()) != null) sb.append(line);
                reader.close();
                conn.disconnect();

                JSONObject json = new JSONObject(sb.toString());
                JSONArray itemsArray = json.getJSONArray("items");

                ArrayList<RealEstateItem> fetched = new ArrayList<>();
                for (int i = 0; i < itemsArray.length(); i++) {
                    JSONObject obj = itemsArray.getJSONObject(i);
                    fetched.add(new RealEstateItem(
                            obj.optString("title", ""),
                            obj.optString("thumb", ""),
                            obj.optString("url", ""),
                            obj.optString("price", ""),
                            obj.optString("location", "")
                    ));
                }

                mainHandler.post(() -> {
                    items.clear();
                    items.addAll(fetched);
                    adapter.notifyDataSetChanged();
                    showList();
                });

            } catch (Exception e) {
                mainHandler.post(this::showError);
            }
        }).start();
    }

    private void showLoading() {
        layoutLoading.setVisibility(View.VISIBLE);
        layoutError.setVisibility(View.GONE);
        lvRealEstate.setVisibility(View.GONE);
    }

    private void showList() {
        layoutLoading.setVisibility(View.GONE);
        layoutError.setVisibility(View.GONE);
        lvRealEstate.setVisibility(View.VISIBLE);
    }

    private void showError() {
        layoutLoading.setVisibility(View.GONE);
        layoutError.setVisibility(View.VISIBLE);
        lvRealEstate.setVisibility(View.GONE);
    }
}
