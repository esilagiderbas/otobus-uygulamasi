package com.example.otobusuygulamasi;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

public class DatabaseHelper extends SQLiteOpenHelper {

    private static final String DATABASE_NAME = "OtobusFinalFix.db";
    private static final int DATABASE_VERSION = 1;

    public DatabaseHelper(Context context) {
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        db.execSQL("CREATE TABLE users (id INTEGER PRIMARY KEY AUTOINCREMENT, name TEXT, surname TEXT, phone TEXT, email TEXT, password TEXT)");
        db.execSQL("CREATE TABLE voyages (id INTEGER PRIMARY KEY AUTOINCREMENT, departure TEXT, arrival TEXT, date TEXT, time TEXT, price REAL)");
        db.execSQL("CREATE TABLE tickets (id INTEGER PRIMARY KEY AUTOINCREMENT, user_email TEXT, company TEXT, route TEXT, date_time TEXT, seat_number TEXT, price TEXT)");
        db.execSQL("INSERT INTO voyages (departure, arrival, date, time, price) VALUES ('İstanbul', 'Ankara', '2026-06-01', '12:00', 500.0)");
        db.execSQL("INSERT INTO voyages (departure, arrival, date, time, price) VALUES ('İstanbul', 'Ankara', '2026-06-01', '18:30', 550.0)");
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS users");
        db.execSQL("DROP TABLE IF EXISTS voyages");
        db.execSQL("DROP TABLE IF EXISTS tickets");
        onCreate(db);
    }

    public Cursor getUserTickets(String email) {
        return getReadableDatabase().rawQuery("SELECT * FROM tickets WHERE user_email=?", new String[]{email});
    }

    public Cursor getBookedSeats(String company, String route, String date) {
        return getReadableDatabase().rawQuery("SELECT seat_number FROM tickets WHERE company=? AND route=?", new String[]{company, route});
    }

    public void deleteTicket(int id) {
        getWritableDatabase().delete("tickets", "id=?", new String[]{String.valueOf(id)});
    }

    public boolean insertTicket(String email, String company, String route, String dateTime, String seatNum, String price) {
        ContentValues values = new ContentValues();
        values.put("user_email", email);
        values.put("company", company);
        values.put("route", route);
        values.put("date_time", dateTime);
        values.put("seat_number", seatNum);
        values.put("price", price);
        return getWritableDatabase().insert("tickets", null, values) != -1;
    }

    public double getTotalSalesAmount() {
        Cursor cursor = getReadableDatabase().rawQuery("SELECT SUM(CAST(price AS REAL)) FROM tickets", null);
        double total = 0;
        if (cursor != null && cursor.moveToFirst()) {
            total = cursor.getDouble(0);
            cursor.close();
        }
        return total;
    }
    public boolean checkUser(String email, String password) {
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery("SELECT * FROM users WHERE email=? AND password=?", new String[]{email, password});
        boolean exists = cursor.getCount() > 0;
        cursor.close();
        return exists;
    }
    public boolean registerUser(String name, String surname, String phone, String email, String password) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put("name", name);
        values.put("surname", surname);
        values.put("phone", phone);
        values.put("email", email);
        values.put("password", password);
        long result = db.insert("users", null, values);
        return result != -1;
    }

    public Cursor getVoyagesForList(String from, String to, String date) {
        SQLiteDatabase db = this.getReadableDatabase();
        return db.rawQuery("SELECT * FROM voyages WHERE departure=? AND arrival=? AND date=?",
                new String[]{from, to, date});
    }
}