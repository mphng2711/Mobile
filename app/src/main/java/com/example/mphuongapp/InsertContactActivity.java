package com.example.mphuongapp;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;

import models.MyContact;

public class InsertContactActivity extends AppCompatActivity {
    EditText edtContactId, edtName, edtEmail, edtPhone;
    Button btnInsert;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_insert_contact);
        addViews();
        addEvents();
    }

    private void addViews() {
        edtContactId = findViewById(R.id.edtContactId);
        edtName = findViewById(R.id.edtName);
        edtEmail = findViewById(R.id.edtEmail);
        edtPhone = findViewById(R.id.edtPhone);
        btnInsert = findViewById(R.id.btnInsert);
    }

    private void addEvents() {
        btnInsert.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                processInsert();
            }
        });
    }

    private void processInsert() {
        String contactId = edtContactId.getText().toString();
        String name = edtName.getText().toString();
        String phone = edtPhone.getText().toString();
        // The MyContact model only has name and phone
        MyContact contact = new MyContact(name, phone);

        FirebaseDatabase database = FirebaseDatabase.getInstance();
        DatabaseReference myRef = database.getReference("contacts");

        myRef.child(contactId).setValue(contact, (error, ref) -> {
            if (error == null) {
                Toast.makeText(InsertContactActivity.this, "Insert Success", Toast.LENGTH_SHORT).show();
                finish();
            } else {
                Toast.makeText(InsertContactActivity.this, "Insert Failed: " + error.getMessage(), Toast.LENGTH_SHORT).show();
            }
        });
    }
}