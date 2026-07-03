package com.example.mphuongapp;

import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.google.android.material.progressindicator.LinearProgressIndicator;

import java.util.Random;

public class MultiThreadingActivity extends AppCompatActivity {
    EditText edtNumberButton;
    TextView txtPercent;
    LinearProgressIndicator progressBarPercent;
    LinearLayout linearLayoutButton;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_multi_threading);

        addViews();

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }

    private void addViews() {
        edtNumberButton = findViewById(R.id.edtNumberButton);
        txtPercent = findViewById(R.id.txtPercent);
        progressBarPercent = findViewById(R.id.progressBarPercent);
        linearLayoutButton = findViewById(R.id.LinearLayoutButton);
    }

    // Handler để cập nhật UI từ Thread phụ
    Handler mainThread = new Handler(Looper.getMainLooper(), new Handler.Callback() {
        @Override
        public boolean handleMessage(@NonNull Message msg) {
            int value = msg.arg1;
            int percent = msg.arg2;

            // Cập nhật Progress và Text
            progressBarPercent.setProgress(percent);
            txtPercent.setText(percent + "%");

            // Tạo Button động và thêm vào layout
            Button button = new Button(MultiThreadingActivity.this);
            button.setLayoutParams(new LinearLayout.LayoutParams(
                    LinearLayout.LayoutParams.MATCH_PARENT,
                    LinearLayout.LayoutParams.WRAP_CONTENT));
            button.setText("Giá trị: " + value);
            linearLayoutButton.addView(button);

            return true;
        }
    });

    // Phương thức xử lý khi nhấn nút "Tạo Button" (đã khớp với onClick trong XML)
    public void createButton(View view) {
        String input = edtNumberButton.getText().toString();
        if (input.isEmpty()) {
            Toast.makeText(this, "Vui lòng nhập số lượng button", Toast.LENGTH_SHORT).show();
            return;
        }

        int numberButton = Integer.parseInt(input);

        // Reset UI trước khi chạy
        linearLayoutButton.removeAllViews();
        progressBarPercent.setProgress(0);
        txtPercent.setText("0%");

        Thread thread = new Thread(new Runnable() {
            @Override
            public void run() {
                Random random = new Random();
                for (int i = 1; i <= numberButton; i++) {
                    // Giả lập xử lý nặng
                    int value = random.nextInt(100);

                    // Gửi dữ liệu về Main Thread
                    Message msg = new Message();
                    msg.arg1 = value;
                    msg.arg2 = (i * 100) / numberButton; // Tính % tiến độ
                    mainThread.sendMessage(msg);

                    try {
                        Thread.sleep(200); // Tạm dừng 200ms để quan sát hiệu ứng
                    } catch (InterruptedException e) {
                        e.printStackTrace();
                    }
                }
            }
        });
        thread.start();
    }
}