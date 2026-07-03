package com.example.mphuongapp.dals;

import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;

import java.util.ArrayList;

import models.Product;

public class ProductDAO {
    public static final String DATABASE_NAME = "MPhuong.db";

    private static SQLiteDatabase openDatabase(Context context) {
        return context.openOrCreateDatabase(DATABASE_NAME, Context.MODE_PRIVATE, null);
    }

    public static ArrayList<Product> getProductsByCategory(Context context, String categoryID) {
        ArrayList<Product> products = new ArrayList<>();
        SQLiteDatabase db = openDatabase(context);
        Cursor cursor = db.rawQuery(
                "SELECT ProductID, ProductName, UnitPrice, ImageLink, CategoryID FROM Products WHERE CategoryID = ?",
                new String[]{categoryID});
        while (cursor.moveToNext()) {
            String id = cursor.getString(0);
            String name = cursor.getString(1);
            double price = cursor.getDouble(2);
            String imageLink = cursor.getString(3);
            String catID = cursor.getString(4);
            products.add(new Product(id, name, price, imageLink, catID));
        }
        cursor.close();
        return products;
    }
}
