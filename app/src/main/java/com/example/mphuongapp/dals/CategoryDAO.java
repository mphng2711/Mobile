package com.example.mphuongapp.dals;

import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;

import java.util.ArrayList;

import models.Category;

public class CategoryDAO {
    public static final String DATABASE_NAME = "MPhuong.db";

    private static SQLiteDatabase openDatabase(Context context) {
        return context.openOrCreateDatabase(DATABASE_NAME, Context.MODE_PRIVATE, null);
    }

    public static ArrayList<Category> getCategories(Context context) {
        ArrayList<Category> categories = new ArrayList<>();
        SQLiteDatabase db = openDatabase(context);
        Cursor cursor = db.rawQuery("SELECT CategoryID, CategoryName FROM Category", null);
        while (cursor.moveToNext()) {
            String id = cursor.getString(0);
            String name = cursor.getString(1);
            categories.add(new Category(id, name, ""));
        }
        cursor.close();
        return categories;
    }
}
