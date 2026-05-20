package com.example.k234112eapp;

import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.AutoCompleteTextView;
import android.widget.EditText;
import android.widget.ImageView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;

public class AddEmployeeActivity extends AppCompatActivity {
    EditText edtID, edtName, edtPhone;
    AutoCompleteTextView actBirthPlace;
    ArrayList<String>listBirthPlace;
    ArrayAdapter<String>adapterBirthPlace;
    ImageView imgYes, imgCancel;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_add_employee);
        addViews();
        addEvents();
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }

    private void addEvents() {
    }

    private void addViews() {
        edtID = findViewById(R.id.edtID);
        edtName = findViewById(R.id.edtName);
        edtPhone = findViewById(R.id.edtPhone);
        imgYes=findViewById(R.id.imgYes);
        imgCancel=findViewById(R.id.imgCancel);

        String []arrBirthPlace=getResources().getStringArray(R.array.array_birthplace);
        adapterBirthPlace=new ArrayAdapter<>(this,
                android.R.layout.simple_list_item_1,
                arrBirthPlace);
        actBirthPlace.setAdapter(adapterBirthPlace);
    }
}