package com.example.otobusuygulamasi;

import android.content.Intent;
import android.database.Cursor;
import android.graphics.Color;
import android.os.Bundle;
import android.view.Gravity;
import android.widget.Button;
import android.widget.GridLayout;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import java.util.ArrayList;

public class SeatSelectionActivity extends AppCompatActivity {
    // Koltuk Seçim Ekranı: SQLite'tan dolu/boş kontrolü yapıp dinamik otobüs şeması çizer.

    TextView tvSeatSeatDetails, tvSeatRoute, tvSelectedSeatNum;
    GridLayout gridSeats;
    Button btnGoToPayment;

    String from, to, date, time, company, price;
    int selectedSeatNumber = -1;
    Button lastSelectedButton = null;

    DatabaseHelper db;
    ArrayList<String> bookedSeatsList = new ArrayList<>();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_seat_selection);

        tvSeatSeatDetails = findViewById(R.id.tvSeatSeatDetails);
        tvSeatRoute = findViewById(R.id.tvSeatRoute);
        tvSelectedSeatNum = findViewById(R.id.tvSelectedSeatNum);
        gridSeats = findViewById(R.id.gridSeats);
        btnGoToPayment = findViewById(R.id.btnGoToPayment);

        from = getIntent().getStringExtra("from");
        to = getIntent().getStringExtra("to");
        date = getIntent().getStringExtra("date");
        time = getIntent().getStringExtra("time");
        company = getIntent().getStringExtra("company");
        price = getIntent().getStringExtra("price");

        tvSeatSeatDetails.setText(company + " - " + time + " (" + price + ")");
        tvSeatRoute.setText(from + " ➔ " + to + " | " + date);

        db = new DatabaseHelper(this);

        Cursor cursor = db.getBookedSeats(company, from + " ➔ " + to, date);
        if (cursor != null) {
            while (cursor.moveToNext()) {
                bookedSeatsList.add(cursor.getString(0));
            }
            cursor.close();
        }

        int totalSeats = 24;
        int seatCounter = 1;

        for (int i = 0; i < 6; i++) {
            for (int j = 0; j < 5; j++) {

                if (j == 2) {
                    TextView spacer = new TextView(this);
                    GridLayout.LayoutParams params = new GridLayout.LayoutParams();
                    params.width = 50;
                    params.height = 100;
                    spacer.setLayoutParams(params);
                    gridSeats.addView(spacer);
                    continue;
                }

                if (seatCounter > totalSeats) break;

                Button seatButton = new Button(this);
                seatButton.setText(String.valueOf(seatCounter));
                seatButton.setTextSize(12);
                seatButton.setTextColor(Color.WHITE);
                seatButton.setGravity(Gravity.CENTER);

                GridLayout.LayoutParams params = new GridLayout.LayoutParams();
                params.width = 120;
                params.height = 120;
                params.setMargins(10, 10, 10, 10);
                seatButton.setLayoutParams(params);

                final int currentSeatNum = seatCounter;

                // KONTROL
                if (bookedSeatsList.contains(String.valueOf(seatCounter))) {
                    seatButton.setBackgroundColor(Color.parseColor("#EB5757")); // Kırmızı
                    seatButton.setOnClickListener(v -> Toast.makeText(this, "Bu koltuk doludur! Başka koltuk seçiniz.", Toast.LENGTH_SHORT).show());
                } else {
                    seatButton.setBackgroundColor(Color.parseColor("#27AE60")); // Yeşil
                    seatButton.setOnClickListener(v -> {
                        if (lastSelectedButton != null) {
                            lastSelectedButton.setBackgroundColor(Color.parseColor("#27AE60"));
                        }
                        seatButton.setBackgroundColor(Color.parseColor("#F2994A")); // Turuncu
                        lastSelectedButton = seatButton;
                        selectedSeatNumber = currentSeatNum;
                        tvSelectedSeatNum.setText("Seçilen Koltuk: " + selectedSeatNumber);
                    });
                }

                gridSeats.addView(seatButton);
                seatCounter++;
            }
        }

        btnGoToPayment.setOnClickListener(v -> {
            if (selectedSeatNumber == -1) {
                Toast.makeText(this, "Lütfen ilerlemek için bir koltuk seçin!", Toast.LENGTH_SHORT).show();
                return;
            }

            Intent intent = new Intent(SeatSelectionActivity.this, PassengerPaymentActivity.class);
            intent.putExtra("from", from);
            intent.putExtra("to", to);
            intent.putExtra("date", date);
            intent.putExtra("time", time);
            intent.putExtra("company", company);
            intent.putExtra("price", price);
            intent.putExtra("seatNum", String.valueOf(selectedSeatNumber));
            startActivity(intent);
        });
    }
}