package com.example.mphuongapp;

import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.google.android.material.progressindicator.LinearProgressIndicator;

import java.util.ArrayList;

import models.DataWarehouse;
import models.Product;

public class MultiThreadingObjectActivity extends AppCompatActivity {
    EditText edtNumberofProduct;
    Button btnDownload;
    TextView txtPercent;
    LinearProgressIndicator progressBarPercent;
    ListView lvProduct;
    ArrayList<Product> listOfProduct;
    ArrayAdapter<Product> adapterProduct;

    // Khai báo main thread
    Handler handler = new Handler(new Handler.Callback() {
        @Override
        public boolean handleMessage(Message message) {
            int percent = message.arg1;
            txtPercent.setText(percent + "%");
            progressBarPercent.setProgress(percent);
            if(message.obj!=null)
            {
                Product product=(Product) message.obj;
                listOfProduct.add(product);
                adapterProduct.notifyDataSetChanged();
            }
            if(percent==100)
            {
                Toast.makeText(MultiThreadingObjectActivity.this, "Download completed", Toast.LENGTH_SHORT).show();
            }
            return false;
        }
    });

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_multi_threading_object);
        addViews();
        addEvents();
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }

    private void addEvents() {
        btnDownload.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                processDownloadProductLongTime();
            }
        });
        lvProduct.setOnItemClickListener((adapterView, view, i, l) -> {
            processRemoveProduct(i);
        });
    }

    private void processRemoveProduct(int index) {
        if (index >= 0 && index < listOfProduct.size()) {
            listOfProduct.remove(index);
            adapterProduct.notifyDataSetChanged();
        }
    }

    private void addViews() {
        edtNumberofProduct = findViewById(R.id.edtNumberofProduct);
        btnDownload = findViewById(R.id.btnDownload);
        txtPercent = findViewById(R.id.txtPercent);
        progressBarPercent = findViewById(R.id.progressBarPercent);
        lvProduct = findViewById(R.id.lvProduct);
        listOfProduct = new ArrayList<>();
    }

    private void processDownloadProductLongTime() {
        int n = Integer.parseInt(edtNumberofProduct.getText().toString());
        progressBarPercent.setMax(n);
        listOfProduct.clear();

        adapterProduct = new ArrayAdapter<>(MultiThreadingObjectActivity.this,
                android.R.layout.simple_list_item_1, listOfProduct);
        lvProduct.setAdapter(adapterProduct);

        Thread thread = new Thread(new Runnable() {
            @Override
            public void run() {
                for (int i = 0; i < n; i++) {
                    // Giả lập tải dữ liệu trên mạng mất thời gian
                    Product product = DataWarehouse.downloadProduct(i);

                    try {
                        Thread.sleep(100);
                    } catch (InterruptedException e) {
                        throw new RuntimeException(e);
                    }

                    // Gửi sản phẩm và phần trăm về main thread
                    Message message = new Message();
                    message.arg1 = (int) (((i + 1) * 100.0) / n);
                    message.obj = product;
                    handler.sendMessage(message);
                }
            }
        });
        thread.start();
    }
}
