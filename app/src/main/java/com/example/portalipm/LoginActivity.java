package com.example.portalipm;

import android.content.Intent;
import android.os.Bundle;
import android.text.InputType;
import android.widget.ArrayAdapter;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.AppCompatButton;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class LoginActivity extends AppCompatActivity {

    public static final String EXTRA_NAMA = "extra_nama";
    public static final String EXTRA_USERNAME = "extra_username";
    public static final String EXTRA_STATUS = "extra_status";

    private EditText etUsername, etPassword;
    private Spinner spStatus;
    private ImageButton btnTogglePassword;
    private boolean isPasswordVisible = false;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_login);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main_login), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        etUsername = findViewById(R.id.etLoginUsername);
        etPassword = findViewById(R.id.etLoginPassword);
        spStatus = findViewById(R.id.spLoginStatus);
        btnTogglePassword = findViewById(R.id.btnLoginTogglePassword);
        AppCompatButton btnLogin = findViewById(R.id.btnLogin);
        AppCompatButton btnReset = findViewById(R.id.btnLoginReset);
        TextView tvGoRegister = findViewById(R.id.tvGoRegister);

        // Isi Spinner dengan tepat 2 item: Admin dan User
        String[] statusOptions = {"Admin", "User"};
        ArrayAdapter<String> adapter = new ArrayAdapter<>(
                this, R.layout.item_spinner_nb, statusOptions
        );
        adapter.setDropDownViewResource(R.layout.dropdown_spinner_nb);
        spStatus.setAdapter(adapter);

        // Toggle tampilkan/sembunyikan password
        btnTogglePassword.setOnClickListener(v -> {
            isPasswordVisible = !isPasswordVisible;
            if (isPasswordVisible) {
                etPassword.setInputType(InputType.TYPE_CLASS_TEXT | InputType.TYPE_TEXT_VARIATION_VISIBLE_PASSWORD);
                btnTogglePassword.setImageResource(R.drawable.ic_eye_off);
            } else {
                etPassword.setInputType(InputType.TYPE_CLASS_TEXT | InputType.TYPE_TEXT_VARIATION_PASSWORD);
                btnTogglePassword.setImageResource(R.drawable.ic_eye);
            }
            etPassword.setSelection(etPassword.getText().length());
        });

        // Aksi tombol Login
        btnLogin.setOnClickListener(v -> handleLogin());

        // Aksi tombol Reset
        btnReset.setOnClickListener(v -> {
            etUsername.setText("");
            etPassword.setText("");
            spStatus.setSelection(0);
            etUsername.requestFocus();
        });

        // Pindah ke halaman Register
        tvGoRegister.setOnClickListener(v ->
                startActivity(new Intent(LoginActivity.this, RegisterActivity.class))
        );
    }

    private void handleLogin() {
        String username = etUsername.getText().toString().trim();
        String password = etPassword.getText().toString().trim();
        String status = spStatus.getSelectedItem().toString();

        if (username.isEmpty() || password.isEmpty()) {
            Toast.makeText(this, "Username dan password wajib diisi!", Toast.LENGTH_SHORT).show();
            return;
        }

        String namaPengguna = null;

        if (username.equals("adminipm") && password.equals("admin123") && status.equals("Admin")) {
            namaPengguna = "Richardin Rafsanjani";
        } else if (username.equals("kaderipm") && password.equals("kader123") && status.equals("User")) {
            namaPengguna = "Kader IPM";
        }

        if (namaPengguna != null) {
            Intent intent = new Intent(LoginActivity.this, DashboardActivity.class);
            intent.putExtra(EXTRA_NAMA, namaPengguna);
            intent.putExtra(EXTRA_USERNAME, username);
            intent.putExtra(EXTRA_STATUS, status);
            startActivity(intent);
            finish();
        } else {
            Toast.makeText(
                    this,
                    "Login gagal! Cek username, password, dan kesesuaian status.",
                    Toast.LENGTH_LONG
            ).show();
        }
    }
}
