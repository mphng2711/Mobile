package com.example.mphuongapp.dals;

import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;

public class AccountDAO {
    public static final String DATABASE_NAME = "MPhuong.db";

    public static boolean login(Context context, String username, String password) {
        SQLiteDatabase db = context.openOrCreateDatabase(DATABASE_NAME, Context.MODE_PRIVATE, null);
        Cursor cursor = db.rawQuery(
                "SELECT * FROM Account WHERE Username=? AND Password=?",
                new String[]{username, password});
        boolean found = cursor.getCount() > 0;
        cursor.close();
        return found;
    }
}
