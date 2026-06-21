// Kullanıcı Giriş Ekranı: Giriş bilgilerini doğrular ve SharedPreferences oturumu açar.
package com.example.otobusuygulamasi;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class LoginActivity extends AppCompatActivity {

    EditText etEmail, etPassword;
    Button btnLogin;
    TextView tvGoToRegister;
    DatabaseHelper db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);

        // Giriş yapmış kullanıcı kontrolü
        SharedPreferences pref = getSharedPreferences("UserPrefs", MODE_PRIVATE);
        if (pref.getBoolean("isLoggedIn", false)) {
            startActivity(new Intent(LoginActivity.this, HomeActivity.class));
            finish();
            return;
        }

        etEmail = findViewById(R.id.etEmail);
        etPassword = findViewById(R.id.etPassword);
        btnLogin = findViewById(R.id.btnLogin);
        tvGoToRegister = findViewById(R.id.tvGoToRegister);
        db = new DatabaseHelper(this);

        // GİRİŞ YAP BUTONU TIKLAMA OLAYI
        btnLogin.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String email = etEmail.getText().toString().trim();
                String pass = etPassword.getText().toString().trim();

                // Boş bırakma kontrolü
                if (email.isEmpty() || pass.isEmpty()) {
                    Toast.makeText(LoginActivity.this, "Lütfen tüm alanları doldurun!", Toast.LENGTH_SHORT).show();
                    return;
                }

                // ==========================================================
                // 🛠️ ADMİN GİRİŞ KAPISI: E-posta: admin | Şifre: admin
                // ==========================================================
                if (email.equalsIgnoreCase("admin") && pass.equals("admin")) {
                    Toast.makeText(LoginActivity.this, "⚙️ Admin Yönetim Paneline Giriş Yapıldı!", Toast.LENGTH_SHORT).show();
                    Intent intent = new Intent(LoginActivity.this, AdminActivity.class);
                    startActivity(intent);
                    finish(); // Arkadaki login ekranını kapatır, temiz geçiş sağlar!
                    return;
                }

                // ==========================================================
                // 👤 NORMAL KULLANICI GİRİŞ KONTROLÜ (Veritabanından sorgular)
                // ==========================================================
                if (db.checkUser(email, pass)) {
                    // Oturumu hafızaya kaydet
                    SharedPreferences.Editor editor = pref.edit();
                    editor.putBoolean("isLoggedIn", true);
                    editor.putString("userEmail", email);
                    editor.apply();

                    Toast.makeText(LoginActivity.this, "Giriş Başarılı!", Toast.LENGTH_SHORT).show();
                    startActivity(new Intent(LoginActivity.this, HomeActivity.class));
                    finish();
                } else {
                    Toast.makeText(LoginActivity.this, "Hatalı E-posta veya Şifre!", Toast.LENGTH_SHORT).show();
                }
            }
        });

        // Kayıt Ol Ekranına Geçiş
        tvGoToRegister.setOnClickListener(v -> {
            startActivity(new Intent(LoginActivity.this, RegisterActivity.class));
        });
    }
}