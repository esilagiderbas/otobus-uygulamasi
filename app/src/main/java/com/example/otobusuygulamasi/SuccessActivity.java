package com.example.otobusuygulamasi;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class SuccessActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_success);

        TextView tvDetails = findViewById(R.id.tvSuccessDetails);
        Button btnHome = findViewById(R.id.btnSuccessHome);

        String name = getIntent().getStringExtra("passengerName");
        String route = getIntent().getStringExtra("route");
        String seat = getIntent().getStringExtra("seat");
        String method = getIntent().getStringExtra("method");
        String price = getIntent().getStringExtra("price");

        tvDetails.setText("Yolcu: " + name +
                "\nGüzergah: " + route +
                "\nKoltuk No: " + seat +
                "\nÖdeme Türü: " + method +
                "\nTutar: " + price);

        btnHome.setOnClickListener(view -> {
            Intent intent = new Intent(SuccessActivity.this, HomeActivity.class);
            intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_NEW_TASK);
            startActivity(intent);
            finish();
        });
    }
}