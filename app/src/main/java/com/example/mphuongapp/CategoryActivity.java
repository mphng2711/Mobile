package com.example.mphuongapp;

import android.content.Intent;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ListView;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.mphuongapp.dals.CategoryDAO;

import java.util.ArrayList;

import adapters.CategoryAdapter;
import models.Category;

public class CategoryActivity extends AppCompatActivity {

    ListView lvCategory;
    ArrayList<Category> categories;
    CategoryAdapter adapterCategory;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_category);
        addViews();
        addEvents();
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }

    private void addEvents() {
        lvCategory.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> adapterView, View view, int i, long l) {
                Category category = categories.get(i);
                Intent intent = new Intent(CategoryActivity.this, ProductListActivity.class);
                intent.putExtra("CATEGORY_ID", category.getCateID());
                intent.putExtra("CATEGORY_NAME", category.getCateName());
                startActivity(intent);
            }
        });
    }

    private void addViews() {
        lvCategory=findViewById(R.id.lvCategory);
        categories= CategoryDAO.getCategories(this);
        adapterCategory=new CategoryAdapter(this,R.layout.categor_custom_item);
        adapterCategory.addAll(categories);
        lvCategory.setAdapter(adapterCategory);
    }
    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.category_menu, menu);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(@NonNull MenuItem item) {
        if(item.getItemId()==R.id.mnu_new_category)
        {
            Intent intent=new Intent(this,CategoryNewActivity.class);
            startActivityForResult(intent,1);
        }
        return super.onOptionsItemSelected(item);
    }
    @Override
    protected void onActivityResult(int requestCode, int resultCode, Intent data){
        super.onActivityResult(requestCode, resultCode, data);
        if(requestCode==1 && resultCode==2)
        {
            //press cancel
        }
        else if(requestCode==1 && resultCode==3)
        {
            //B1: Truy vấn lại dữ liệu
            categories= CategoryDAO.getCategories(this);
            //B2: Xóa dữ liệu cũ trên Adapter
            adapterCategory.clear();
            //B3: Thêm dữ liệu mới vào Adapter
            adapterCategory=new CategoryAdapter(this,R.layout.categor_custom_item);
            //B4: Thông báo cho
            adapterCategory.addAll(categories);
        }

    }

    private void processRemoveCategory(int i) {
        Category category=categories.get(i);
        long result=CategoryDAO.updateCategory(this,category);
        if(result>0)
        {
            //B1: Truy vấn lại dữ liệu
            categories= CategoryDAO.getCategories(this);
            //B2: Xóa dữ liệu cũ trên Adapter
            adapterCategory.clear();
            //B3: Thêm dữ liệu mới vào Adapter
            adapterCategory=new CategoryAdapter(this,R.layout.categor_custom_item);
            //B4: Thông báo cho
            adapterCategory.addAll(categories);
        }
    }
}
