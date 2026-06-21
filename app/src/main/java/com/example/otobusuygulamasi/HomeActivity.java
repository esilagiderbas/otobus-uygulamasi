package com.example.otobusuygulamasi;

import android.app.DatePickerDialog;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import java.util.Calendar;

public class HomeActivity extends AppCompatActivity {
    // Ana Panel Panosu: Sefer arama ve Biletlerim ekranına geçiş köprüsüdür.

    Spinner spinFrom, spinTo;
    Button btnDatePicker, btnSearchVoyage, btnMyTickets, btnLogout;
    TextView tvSelectedDate;
    String selectedDate = "";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_home);

        spinFrom = findViewById(R.id.spinFrom);
        spinTo = findViewById(R.id.spinTo);
        btnDatePicker = findViewById(R.id.btnDatePicker);
        btnSearchVoyage = findViewById(R.id.btnSearchVoyage);
        btnMyTickets = findViewById(R.id.btnMyTickets);
        btnLogout = findViewById(R.id.btnLogout);
        tvSelectedDate = findViewById(R.id.tvSelectedDate);


        btnDatePicker.setOnClickListener(v -> {
            Calendar c = Calendar.getInstance();
            int year = c.get(Calendar.YEAR);
            int month = c.get(Calendar.MONTH);
            int day = c.get(Calendar.DAY_OF_MONTH);

            DatePickerDialog datePicker = new DatePickerDialog(HomeActivity.this, (view, year1, month1, dayOfMonth) -> {
                month1 = month1 + 1;
                String fm = String.format("%02d", month1);
                String fd = String.format("%02d", dayOfMonth);
                selectedDate = year1 + "-" + fm + "-" + fd;
                tvSelectedDate.setText("Seçilen Tarih: " + selectedDate);
            }, year, month, day);
            datePicker.show();
        });

        btnSearchVoyage.setOnClickListener(v -> {
            String from = spinFrom.getSelectedItem().toString();
            String to = spinTo.getSelectedItem().toString();

            if(selectedDate.isEmpty()) {
                Toast.makeText(this, "Lütfen önce tarih seçin!", Toast.LENGTH_SHORT).show();
                return;
            }

            if(from.equals(to)) {
                Toast.makeText(this, "Kalkış ve varış noktası aynı olamaz!", Toast.LENGTH_SHORT).show();
                return;
            }

            Intent intent = new Intent(HomeActivity.this, VoyageListActivity.class);
            intent.putExtra("from", from);
            intent.putExtra("to", to);
            intent.putExtra("date", selectedDate);
            startActivity(intent);
        });

        btnMyTickets.setOnClickListener(v -> startActivity(new Intent(HomeActivity.this, MyTicketsActivity.class)));

        btnLogout.setOnClickListener(v -> {
            SharedPreferences pref = getSharedPreferences("UserPrefs", MODE_PRIVATE);
            SharedPreferences.Editor editor = pref.edit();
            editor.clear();
            editor.apply();

            startActivity(new Intent(HomeActivity.this, LoginActivity.class));
            finish();
        });
    }
}