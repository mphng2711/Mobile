package com.example.mphuongapp;

import android.content.Intent;
import android.os.Bundle;
import android.speech.RecognizerIntent;
import android.view.View;
import android.webkit.WebChromeClient;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Locale;
import java.util.Set;

public class MyUELQueryActivity extends AppCompatActivity {

    private static final String URL_TMDT =
            "https://myuel.uel.edu.vn/Default.aspx?ModuleId=f92f39b2-dea3-4185-8cbb-56c1c49c5226&OlogyID=411&DepartmentID=05&GraduateLevelID=DH&StudyTypeID=CQ";
    private static final String URL_HTTTQL =
            "https://myuel.uel.edu.vn/Default.aspx?ModuleId=f92f39b2-dea3-4185-8cbb-56c1c49c5226&OlogyID=7340405&DepartmentID=05&GraduateLevelID=DH&StudyTypeID=CQ";
    private static final String URL_KDSAI =
            "https://myuel.uel.edu.vn/Default.aspx?ModuleId=f92f39b2-dea3-4185-8cbb-56c1c49c5226&OlogyID=416&DepartmentID=05&GraduateLevelID=DH&StudyTypeID=CQ";

    private static final String[] PROGRAM_NAMES = {
            "Thương mại điện tử",
            "Hệ thống thông tin quản lý",
            "Kinh doanh số và Trí tuệ nhân tạo"
    };
    private static final String[] PROGRAM_URLS = {URL_TMDT, URL_HTTTQL, URL_KDSAI};

    // Mô tả đại diện cho từng ngành — dùng làm vector so sánh
    private static final String[] PROGRAM_DESCRIPTIONS = {
            "thuong mai dien tu ban hang truc tuyen e commerce ecommerce marketing online " +
            "logistics thuong mai quoc te kinh doanh mang xa hoi chieu thi quang cao " +
            "ngoai thuong thanh toan dien tu website thi truong so nen tang so",
            "he thong thong tin quan ly mis phan mem database co so du lieu lap trinh " +
            "cong nghe thong tin erp quan tri he thong ung dung quan ly doanh nghiep " +
            "phan tich thiet ke he thong bao mat thong tin mang may tinh",
            "kinh doanh so tri tue nhan tao ai machine learning hoc may deep learning " +
            "mang than kinh du lieu lon big data khai pha du lieu phan tich du lieu " +
            "tu dong hoa robot chuyen doi so digital transformation cong nghe 4 0"
    };

    private EditText edtQuery;
    private Button btnVoice, btnGetData;
    private TextView tvProgramLabel;
    private ProgressBar progressBar;
    private WebView webView;

    private ActivityResultLauncher<Intent> voiceLauncher;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_myuel_query);

        edtQuery = findViewById(R.id.edtQuery);
        btnVoice = findViewById(R.id.btnVoice);
        btnGetData = findViewById(R.id.btnGetData);
        tvProgramLabel = findViewById(R.id.tvProgramLabel);
        progressBar = findViewById(R.id.progressBar);
        webView = findViewById(R.id.webView);

        setupWebView();

        voiceLauncher = registerForActivityResult(
                new ActivityResultContracts.StartActivityForResult(),
                result -> {
                    if (result.getResultCode() == RESULT_OK && result.getData() != null) {
                        ArrayList<String> matches = result.getData()
                                .getStringArrayListExtra(RecognizerIntent.EXTRA_RESULTS);
                        if (matches != null && !matches.isEmpty()) {
                            edtQuery.setText(matches.get(0));
                        }
                    }
                });

        btnVoice.setOnClickListener(v -> startVoiceRecognition());
        btnGetData.setOnClickListener(v -> getData());
    }

    private void setupWebView() {
        WebSettings settings = webView.getSettings();
        settings.setJavaScriptEnabled(true);
        settings.setDomStorageEnabled(true);
        settings.setLoadWithOverviewMode(true);
        settings.setUseWideViewPort(true);
        settings.setBuiltInZoomControls(true);
        settings.setDisplayZoomControls(false);
        settings.setMixedContentMode(WebSettings.MIXED_CONTENT_ALWAYS_ALLOW);
        settings.setUserAgentString(
                "Mozilla/5.0 (Linux; Android 14; Pixel 7) AppleWebKit/537.36 " +
                "(KHTML, like Gecko) Chrome/120.0.0.0 Mobile Safari/537.36");

        webView.setWebViewClient(new WebViewClient() {
            @Override
            public void onPageFinished(WebView view, String url) {
                progressBar.setVisibility(View.GONE);
            }

            @Override
            public void onReceivedError(WebView view, int errorCode, String description, String failingUrl) {
                progressBar.setVisibility(View.GONE);
                Toast.makeText(MyUELQueryActivity.this,
                        "Lỗi tải trang: " + description, Toast.LENGTH_SHORT).show();
            }
        });

        webView.setWebChromeClient(new WebChromeClient() {
            @Override
            public void onProgressChanged(WebView view, int newProgress) {
                if (newProgress < 100) {
                    progressBar.setVisibility(View.VISIBLE);
                } else {
                    progressBar.setVisibility(View.GONE);
                }
            }
        });
    }

    private void startVoiceRecognition() {
        Intent intent = new Intent(RecognizerIntent.ACTION_RECOGNIZE_SPEECH);
        intent.putExtra(RecognizerIntent.EXTRA_LANGUAGE_MODEL, RecognizerIntent.LANGUAGE_MODEL_FREE_FORM);
        intent.putExtra(RecognizerIntent.EXTRA_LANGUAGE, "vi-VN");
        intent.putExtra(RecognizerIntent.EXTRA_LANGUAGE_PREFERENCE, "vi-VN");
        intent.putExtra(RecognizerIntent.EXTRA_PROMPT, "Nói câu hỏi của bạn...");
        try {
            voiceLauncher.launch(intent);
        } catch (Exception e) {
            Toast.makeText(this, "Thiết bị không hỗ trợ nhận diện giọng nói", Toast.LENGTH_SHORT).show();
        }
    }

    private void getData() {
        String query = edtQuery.getText().toString().trim();
        if (query.isEmpty()) {
            Toast.makeText(this, "Vui lòng nhập câu hỏi", Toast.LENGTH_SHORT).show();
            return;
        }

        int bestIdx = findBestProgram(query);  // setText label bên trong hàm này
        tvProgramLabel.setVisibility(View.VISIBLE);
        progressBar.setVisibility(View.VISIBLE);
        webView.loadUrl(PROGRAM_URLS[bestIdx]);
    }

    private int findBestProgram(String query) {
        String normQuery = normalize(query);
        double bestScore = -1;
        int bestIdx = 0;
        for (int i = 0; i < 3; i++) {
            String normDesc = normalize(PROGRAM_DESCRIPTIONS[i]);
            // Kết hợp bigram similarity + word Jaccard similarity
            double bigramSim = bigramSimilarity(normQuery, normDesc);
            double jaccardSim = wordJaccard(normQuery, normDesc);
            double combined = 0.6 * bigramSim + 0.4 * jaccardSim;
            if (combined > bestScore) {
                bestScore = combined;
                bestIdx = i;
            }
        }
        tvProgramLabel.setText("Chương trình phù hợp: " + PROGRAM_NAMES[bestIdx]
                + String.format(Locale.getDefault(), " (%.0f%%)", bestScore * 100));
        return bestIdx;
    }

    // Bigram character similarity — xử lý được gõ thiếu dấu, gần đúng
    private static double bigramSimilarity(String a, String b) {
        Set<String> bigramsA = getBigrams(a);
        Set<String> bigramsB = getBigrams(b);
        if (bigramsA.isEmpty() || bigramsB.isEmpty()) return 0;
        int intersection = 0;
        for (String bg : bigramsA) {
            if (bigramsB.contains(bg)) intersection++;
        }
        return (2.0 * intersection) / (bigramsA.size() + bigramsB.size());
    }

    private static Set<String> getBigrams(String s) {
        Set<String> bigrams = new java.util.HashSet<>();
        String[] words = s.split("\\s+");
        for (String word : words) {
            for (int i = 0; i < word.length() - 1; i++) {
                bigrams.add(word.substring(i, i + 2));
            }
        }
        return bigrams;
    }

    // Word-level Jaccard — đo mức độ trùng từ giữa query và mô tả ngành
    private static double wordJaccard(String a, String b) {
        Set<String> wordsA = new java.util.HashSet<>(java.util.Arrays.asList(a.split("\\s+")));
        Set<String> wordsB = new java.util.HashSet<>(java.util.Arrays.asList(b.split("\\s+")));
        Set<String> union = new java.util.HashSet<>(wordsA);
        union.addAll(wordsB);
        if (union.isEmpty()) return 0;
        Set<String> inter = new java.util.HashSet<>(wordsA);
        inter.retainAll(wordsB);
        return (double) inter.size() / union.size();
    }

    private static String normalize(String text) {
        return text.toLowerCase(Locale.getDefault())
                .replaceAll("[àáâãäảạắằặẵấầẩẫậăặ]", "a")
                .replaceAll("[èéêëẹẻẽếềểễệ]", "e")
                .replaceAll("[ìíîïịỉĩ]", "i")
                .replaceAll("[òóôõöọỏốồổỗộơớờởỡợ]", "o")
                .replaceAll("[ùúûüụủũứừửữựư]", "u")
                .replaceAll("[ýÿỵỷỹ]", "y")
                .replaceAll("[đ]", "d")
                .replaceAll("[^a-z0-9\\s]", " ")
                .replaceAll("\\s+", " ")
                .trim();
    }

    @Override
    public void onBackPressed() {
        if (webView.canGoBack()) {
            webView.goBack();
        } else {
            super.onBackPressed();
        }
    }
}
