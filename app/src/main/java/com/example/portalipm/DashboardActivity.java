package com.example.portalipm;

import android.content.Intent;
import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.AppCompatButton;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.fragment.app.Fragment;

import com.google.android.material.bottomnavigation.BottomNavigationView;

public class DashboardActivity extends AppCompatActivity {

    private String nama, username, status;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_dashboard);

        // Terapkan inset kiri/atas/kanan saja agar BottomNavigationView menangani inset bawah sendiri
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main_dashboard), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, 0);
            return insets;
        });

        nama = getIntent().getStringExtra(LoginActivity.EXTRA_NAMA);
        username = getIntent().getStringExtra(LoginActivity.EXTRA_USERNAME);
        status = getIntent().getStringExtra(LoginActivity.EXTRA_STATUS);

        if (nama == null) nama = "Pengguna IPM";
        if (username == null) username = "user";
        if (status == null) status = "User";

        AppCompatButton btnLogout = findViewById(R.id.btnLogout);
        btnLogout.setOnClickListener(v -> showLogoutDialog());

        BottomNavigationView bottomNav = findViewById(R.id.bottomNavigationView);
        bottomNav.setOnItemSelectedListener(item -> {
            int itemId = item.getItemId();
            if (itemId == R.id.nav_beranda) {
                loadFragment(BerandaFragment.newInstance(nama, username, status));
                return true;
            } else if (itemId == R.id.nav_agenda) {
                loadFragment(AgendaFragment.newInstance(nama, username, status));
                return true;
            } else if (itemId == R.id.nav_profil) {
                loadFragment(ProfilFragment.newInstance(nama, username, status));
                return true;
            }
            return false;
        });

        if (savedInstanceState == null) {
            loadFragment(BerandaFragment.newInstance(nama, username, status));
        }
    }

    private void loadFragment(Fragment fragment) {
        getSupportFragmentManager()
                .beginTransaction()
                .replace(R.id.fragment_container, fragment)
                .commit();
    }

    private void showLogoutDialog() {
        new AlertDialog.Builder(this)
                .setTitle("Konfirmasi Logout")
                .setMessage("Yakin ingin keluar dari akun " + status + "?")
                .setPositiveButton("Ya, Logout", (dialog, which) -> {
                    Intent intent = new Intent(DashboardActivity.this, LoginActivity.class);
                    intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
                    startActivity(intent);
                    finish();
                })
                .setNegativeButton("Batal", null)
                .show();
    }
}
