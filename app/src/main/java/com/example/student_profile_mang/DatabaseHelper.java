package com.example.student_profile_mang;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import androidx.annotation.Nullable;

public class DatabaseHelper extends SQLiteOpenHelper {

    public static final String Database_Name = "student.db";
    public static final String Table_Name = "student_table";

    public static final String Col_1 = "ID";
    public static final String Col_2 = "NAME";
    public static final String Col_3 = "DESCRIPTION";
    public static final String Col_4 = "MARKS";
    public static final String Image_uri = "image_uri";

    public static final String TABLE_CREATE =
            "CREATE TABLE " + Table_Name + " (" +
                    Col_1 + " INTEGER PRIMARY KEY AUTOINCREMENT, " +
                    Col_2 + " TEXT NOT NULL, " +
                    Col_3 + " TEXT, " +
                    Col_4 + " REAL, " +
                    Image_uri + " TEXT" +
                    ");";

    public DatabaseHelper(@Nullable Context context) {
        super(context, Database_Name, null, 1);
    }

    @Override
    public void onCreate(SQLiteDatabase sqLiteDatabase) {
        sqLiteDatabase.execSQL(TABLE_CREATE);
    }

    @Override
    public void onUpgrade(SQLiteDatabase sqLiteDatabase, int i, int i1) {
        sqLiteDatabase.execSQL("DROP TABLE IF EXISTS " + Table_Name);
        onCreate(sqLiteDatabase);
    }

    // INSERT DATA
    public boolean insertData(
            String id,
            String name,
            String description,
            String marks,
            String image_uri) {

        SQLiteDatabase sqLiteDatabase = this.getWritableDatabase();

        ContentValues contentValues = new ContentValues();

        contentValues.put(Col_1, id);
        contentValues.put(Col_2, name);
        contentValues.put(Col_3, description);
        contentValues.put(Col_4, marks);
        contentValues.put(Image_uri, image_uri);

        long result = sqLiteDatabase.insert(
                Table_Name,
                null,
                contentValues
        );

        return result != -1;
    }

    // GET ALL DATA
    public Cursor getAllData() {

        SQLiteDatabase sqLiteDatabase =
                this.getWritableDatabase();

        Cursor cursor = sqLiteDatabase.rawQuery(
                "SELECT * FROM " + Table_Name,
                null
        );

        return cursor;
    }

    // DELETE DATA
    public Integer deleteData(String id) {

        SQLiteDatabase sqLiteDatabase =
                this.getWritableDatabase();

        return sqLiteDatabase.delete(
                Table_Name,
                Col_1 + "=?",
                new String[]{id}
        );
    }

    // UPDATE DATA
    public boolean updateData(
            String id,
            String name,
            String description,
            String marks,
            String image_uri) {

        SQLiteDatabase sqLiteDatabase =
                this.getWritableDatabase();

        ContentValues contentValues = new ContentValues();

        contentValues.put(Col_2, name);
        contentValues.put(Col_3, description);
        contentValues.put(Col_4, marks);
        contentValues.put(Image_uri, image_uri);

        int result = sqLiteDatabase.update(
                Table_Name,
                contentValues,
                Col_1 + "=?",
                new String[]{id}
        );

        return result > 0;
    }
}