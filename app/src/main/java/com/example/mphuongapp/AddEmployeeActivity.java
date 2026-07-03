package com.example.mphuongapp;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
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

import models.Employee;

public class AddEmployeeActivity extends AppCompatActivity {

    EditText edtId,edtName,edtPhone;
    AutoCompleteTextView actBirthplace;
    ArrayList<String>listBirthplace;
    ArrayAdapter<String>adapterBirthplace;

    ImageView imgSave,imgCancel;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_add_employee);
        addViews();
        addEvents();
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.lvOrder), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }

    private void addEvents() {
        imgSave.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                processAddNewEmployee();
            }
        });

    }

    private void processAddNewEmployee() {
        String id=edtId.getText().toString();
        String name=edtName.getText().toString();
        String phone=edtPhone.getText().toString();
        String birthplace=actBirthplace.getText().toString();

        Employee emp=new Employee(id,name,phone,birthplace);
        Intent intent=getIntent();
        intent.putExtra("NEW_EMPLOYEE",emp);
        setResult(888,intent);
        finish();
    }

    private void addViews() {
        edtId=findViewById(R.id.edtId);
        edtName=findViewById(R.id.edtName);
        edtPhone=findViewById(R.id.edtPhone);
        actBirthplace=findViewById(R.id.actBirthplace);
        imgSave=findViewById(R.id.imgSave);
        imgCancel=findViewById(R.id.imgCancel);


        String []arrBirthplace=getResources().getStringArray(R.array.array_birthplace);
        adapterBirthplace=new ArrayAdapter<>(this,
                android.R.layout.simple_list_item_1,
                arrBirthplace);
        actBirthplace.setAdapter(adapterBirthplace);
    }
}