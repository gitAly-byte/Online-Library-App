package com.example.group1app.Sero;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.CursorIndexOutOfBoundsException;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import android.widget.Toast;

import androidx.annotation.Nullable;

public class MyDB extends SQLiteOpenHelper {

    //CTTO: Sero xD
    Context context;

    public static final String dbName = "Cart.db";
    public static final String id = "_id";
    public static final String item = "item_name";
    public static final String itemPrice = "price";
    public static final String tableName = "items";

    public static final String userTable = "users";
    public static final String columnUsername = "username";
    public static final String columnPassword = "password";

    public MyDB(@Nullable Context context) {
        super(context, "Cart.db", null, 1);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        String query = "CREATE TABLE " + tableName + " (" +
                id + " INTEGER PRIMARY KEY AUTOINCREMENT, " +
                item + " TEXT, " +
                itemPrice + " TEXT" +
                ");";
        String secondQuery = "CREATE TABLE " + userTable + " (" +
                columnUsername + " TEXT, " +
                columnPassword + " TEXT" +
                ");";
        db.execSQL(query);
        db.execSQL(secondQuery);
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int i, int i1) {
        db.execSQL("DROP TABLE IF EXISTS " + tableName);
        db.execSQL("DROP TABLE IF EXISTS " + userTable);
    }

    public boolean insertUser(String username, String password) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues cv = new ContentValues();
        cv.put(columnUsername, username);
        cv.put(columnPassword, password);
        long result = db.insert(userTable, null, cv);
        if (result == -1) return false;
        else
            return true;
    }

    public boolean checkUsername(String username) {
        SQLiteDatabase db = this.getWritableDatabase();
        Cursor cursor = db.rawQuery("Select * from " + userTable + " where " + columnUsername + " = ?", new String[]{username});
        if (cursor.getCount() > 0) return true;
        else
            return false;
    }

    public boolean checkUsernamePassword(String username, String password) {
        SQLiteDatabase myDB = this.getWritableDatabase();
        Cursor cursor = myDB.rawQuery("Select * from users where " + columnUsername + " = ? and " + columnPassword + " = ?", new String[]{username, password});
        if (cursor.getCount() > 0) return true;
        else
            return false;
    }

    public boolean insertData(String itemName, String price) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues cv = new ContentValues();
        cv.put(item, itemName);
        cv.put(itemPrice, price);
        long result = db.insert("items", null, cv);
        if (result == -1) return false;
        else
            return true;
    }

    public boolean checkItem(String itemName) {
        SQLiteDatabase db = this.getWritableDatabase();
        Cursor cursor = db.rawQuery("SELECT * FROM " + tableName + " where " + item + " = ?", new String[]{itemName});
        if (cursor.getCount() > 0) return true;
        else
            return false;
    }

    public Cursor readAllData() {
        String query = "SELECT * FROM " + tableName;
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = null;
        if (db != null) {
            cursor = db.rawQuery(query, null);
        }
        return cursor;
    }
     public void removeFromCartDatabase(String itemName) {
         SQLiteDatabase database = getWritableDatabase();
         database.delete(MyDB.tableName, MyDB.item + "=?", new String[]{itemName});
         database.close();
     }
}
