package com.example.mphuongapp;

import android.content.res.AssetFileDescriptor;
import android.content.res.AssetManager;
import android.graphics.Typeface;
import android.media.MediaPlayer;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.ListView;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;

public class FontAndMusicActivity extends AppCompatActivity {
    String LOG_TAG = "FontAndMusicActivity";
    Button btnPlayAudio1;
    Button btnPlayAudio2;
    TextView txtTitle;
    ListView lvFont;
    ArrayList<String> fonts;
    ArrayAdapter<String> adapterFont;
    MediaPlayer mediaPlayer;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_font_and_music);
        addViews();
        addEvents();
        loadFont();
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }

    private void loadFont() {
        try {
            AssetManager assetManager = getAssets();
            // Folder is "font"
            String[] arrFonts = assetManager.list("font");
            if (arrFonts != null) {
                fonts.clear();
                for (String font : arrFonts) {
                    if (font.endsWith(".ttf") || font.endsWith(".otf")) {
                        fonts.add(font);
                    } else if (font.equals("bisquine-font")) {
                        fonts.add("bisquine-font/Bisquine-Trial.otf");
                    } else if (font.equals("blubly-font")) {
                        fonts.add("blubly-font/Blubly-Demo-BF6a18431b41f46.otf");
                    } else if (font.equals("good-days-font")) {
                        fonts.add("good-days-font/Good-Days-BF6a2b81368c4ec.ttf");
                    } else if (font.equals("ngaco")) {
                        fonts.add("ngaco/Ngaco.ttf");
                    } else if (font.equals("publica")) {
                        fonts.add("publica/Publica Demo.ttf");
                    } else if (font.equals("sweetform-font-duo")) {
                        fonts.add("sweetform-font-duo/Sweetform-Sans-BF6978d7a111876.otf");
                    }
                }
                adapterFont.notifyDataSetChanged();
                Log.d(LOG_TAG, "Loaded " + fonts.size() + " fonts");
            }
        } catch (Exception ex) {
            Log.e(LOG_TAG, "Error loading fonts: " + ex.toString());
        }
    }

    private void addViews() {
        btnPlayAudio1 = findViewById(R.id.btnPlayAudio1);
        btnPlayAudio2 = findViewById(R.id.btnPlayAudio2);
        txtTitle = findViewById(R.id.txtTitle);
        lvFont = findViewById(R.id.lvFont);

        fonts = new ArrayList<>();
        adapterFont = new ArrayAdapter<>(this, android.R.layout.simple_list_item_1, fonts);
        lvFont.setAdapter(adapterFont);
    }

    private void addEvents() {
        btnPlayAudio1.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                playAudio("music/sample-10s.mp3");
            }
        });
        btnPlayAudio2.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                playAudio("music/royalty_free_music-soft-piano-100-bpm-121529.mp3");
            }
        });
        lvFont.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> parent, View view, int position, long id) {
                try {
                    String fontPath = fonts.get(position);
                    Typeface typeface = Typeface.createFromAsset(getAssets(), "font/" + fontPath);
                    txtTitle.setTypeface(typeface);
                    txtTitle.setText("Font Applied: " + fontPath);
                } catch (Exception ex) {
                    Log.e(LOG_TAG, "Error setting font: " + ex.toString());
                }
            }
        });
    }

    private void playAudio(String audioPath) {
        try {
            if (mediaPlayer != null) {
                mediaPlayer.stop();
                mediaPlayer.release();
            }
            AssetFileDescriptor assetFileDescriptor = getAssets().openFd(audioPath);
            mediaPlayer = new MediaPlayer();
            mediaPlayer.setDataSource(
                    assetFileDescriptor.getFileDescriptor(),
                    assetFileDescriptor.getStartOffset(),
                    assetFileDescriptor.getLength());
            assetFileDescriptor.close();
            mediaPlayer.prepare();
            mediaPlayer.start();
        } catch (Exception ex) {
            Log.e(LOG_TAG, "Error playing audio: " + ex.toString());
        }
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        if (mediaPlayer != null) {
            mediaPlayer.release();
            mediaPlayer = null;
        }
    }
}
