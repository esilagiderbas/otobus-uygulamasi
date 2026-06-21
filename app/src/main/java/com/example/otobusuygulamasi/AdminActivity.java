package com.example.otobusuygulamasi;

import android.os.Bundle;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class AdminActivity extends AppCompatActivity {

    TextView tvAdminSalesReport;
    DatabaseHelper db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_admin);

        db = new DatabaseHelper(this);
        tvAdminSalesReport = findViewById(R.id.tvAdminSalesReport);

        double totalSales = db.getTotalSalesAmount();
        tvAdminSalesReport.setText("📊 Toplam Günlük Ciro: " + totalSales + " TL");
    }
}