package com.example.otobusuygulamasi;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class PassengerPaymentActivity extends AppCompatActivity {

    TextView tvPaySummaryTitle, tvPaySummaryDetails;
    EditText etPayPassengerName, etPayPassengerTc, etPayCardNumber, etPayCardExpiry, etPayCardCvv;
    Button btnCompletePayment;
    RadioGroup rgPaymentMethod;
    RadioButton rbCard, rbCash;
    LinearLayout layoutCardForm;
    String from, to, date, time, company, price, seatNum;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_passenger_payment);

        tvPaySummaryTitle = findViewById(R.id.tvPaySummaryTitle);
        tvPaySummaryDetails = findViewById(R.id.tvPaySummaryDetails);
        etPayPassengerName = findViewById(R.id.etPayPassengerName);
        etPayPassengerTc = findViewById(R.id.etPayPassengerTc);
        etPayCardNumber = findViewById(R.id.etPayCardNumber);
        etPayCardExpiry = findViewById(R.id.etPayCardExpiry);
        etPayCardCvv = findViewById(R.id.etPayCardCvv);
        btnCompletePayment = findViewById(R.id.btnCompletePayment);
        rgPaymentMethod = findViewById(R.id.rgPaymentMethod);
        rbCard = findViewById(R.id.rbCard);
        rbCash = findViewById(R.id.rbCash);
        layoutCardForm = findViewById(R.id.layoutCardForm);

        from = getIntent().getStringExtra("from");
        to = getIntent().getStringExtra("to");
        date = getIntent().getStringExtra("date");
        time = getIntent().getStringExtra("time");
        company = getIntent().getStringExtra("company");
        price = getIntent().getStringExtra("price");
        seatNum = getIntent().getStringExtra("seatNum");

        if (company != null) {
            tvPaySummaryTitle.setText(company + " | " + from + " ➔ " + to);
            tvPaySummaryDetails.setText("Tarih: " + date + " " + time + "\nKoltuk No: " + seatNum + " | Ücret: " + price);
        }

        rgPaymentMethod.setOnCheckedChangeListener((group, checkedId) -> {
            if (checkedId == R.id.rbCash) {
                layoutCardForm.setVisibility(View.GONE);
                btnCompletePayment.setText("Rezervasyon Yap (Nakit)");
            } else {
                layoutCardForm.setVisibility(View.VISIBLE);
                btnCompletePayment.setText("Güvenli Ödeme Yap ve Bitir");
            }
        });

        btnCompletePayment.setOnClickListener(clickview -> {
            String name = etPayPassengerName.getText().toString().trim();
            String tc = etPayPassengerTc.getText().toString().trim();
            String paymentMethod = rbCard.isChecked() ? "Kredi Kartı" : "Nakit";

            if (name.isEmpty() || tc.isEmpty()) {
                Toast.makeText(this, "Lütfen yolcu bilgilerini doldurun!", Toast.LENGTH_SHORT).show();
                return;
            }

            SharedPreferences pref = getSharedPreferences("UserPrefs", MODE_PRIVATE);
            String currentUserEmail = pref.getString("userEmail", "test_user@gmail.com");

            DatabaseHelper dbHelper = new DatabaseHelper(PassengerPaymentActivity.this);
            dbHelper.insertTicket(currentUserEmail, company, from + " ➔ " + to, date + " | " + time, String.valueOf(seatNum), price);

            Intent intent = new Intent(PassengerPaymentActivity.this, SuccessActivity.class);
            intent.putExtra("passengerName", name);
            intent.putExtra("route", from + " ➔ " + to);
            intent.putExtra("seat", String.valueOf(seatNum));
            intent.putExtra("method", paymentMethod);
            intent.putExtra("price", price);
            startActivity(intent);
            finish();
        });
    }
}