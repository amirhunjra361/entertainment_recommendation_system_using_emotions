package com.app.fyp.entertainment_recommendation_system_using_emotions.History;


import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

public class DetectionHistoryDatabase extends SQLiteOpenHelper {

    private static final String DATABASE_NAME = "DetectionHistory.db";
    private static final int DATABASE_VERSION = 1;
    private static final String TABLE_NAME = "history";
    private static final String COLUMN_ID = "id";
    private static final String COLUMN_LABEL = "label";
    private static final String COLUMN_DATE = "date";

    public DetectionHistoryDatabase(Context context) {
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        String createTable =
                "CREATE TABLE " + TABLE_NAME + " (" +
                        COLUMN_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, " +
                        COLUMN_LABEL + " TEXT, " +
                        COLUMN_DATE + " TEXT)";
        db.execSQL(createTable);
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_NAME);
        onCreate(db);
    }

    public void insertDetection(String label, String dateTime) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(COLUMN_LABEL, label);
        values.put(COLUMN_DATE, dateTime);
        db.insert(TABLE_NAME, null, values);
        db.close();
    }
    public void deleteDetectionById(long id) {
        SQLiteDatabase db = this.getWritableDatabase();
        db.delete(TABLE_NAME, COLUMN_ID + "=?", new String[]{String.valueOf(id)});
        db.close();
    }
    public Cursor getAllDetections() {
        SQLiteDatabase db = this.getReadableDatabase();
        // Alias 'id' as '_id' so CursorAdapter won't crash
        return db.rawQuery("SELECT id AS _id, label, date FROM " + TABLE_NAME + " ORDER BY id DESC", null);
    }

}
