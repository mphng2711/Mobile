package com.example.mphuongapp;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.EditText;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.mphuongapp.dals.CategoryDAO;

import models.Category;

public class CategoryNewActivity extends AppCompatActivity {
    EditText edtCateID,edtCateName,edtCateDesc;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_category_new);
        addViews();
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }

    private void addViews() {
        edtCateID=findViewById(R.id.edtCateID);
        edtCateName=findViewById(R.id.edtCateName);
        edtCateDesc=findViewById(R.id.edtCateDesc);
    }
public void processCancel(View view)
{
    finish();
}
public void processSave(View view) {
        String cateID=edtCateID.getText().toString();
        String cateName=edtCateName.getText().toString();
        String cateDesc=edtCateDesc.getText().toString();

    Category category=new Category(cateID,cateName,cateDesc);
    long result= CategoryDAO.saveCategory(this,category);
    if(result>0)
    {
        Intent intent=getIntent();
        setResult(3,intent);
        finish();
    }
    else
    {
        android.widget.Toast.makeText(this, "Save failed, please try again!", android.widget.Toast.LENGTH_SHORT).show();
    }
}
}