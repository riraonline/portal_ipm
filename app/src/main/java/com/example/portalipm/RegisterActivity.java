package com.example.portalipm;

import android.os.Bundle;
import android.text.InputType;
import android.widget.ArrayAdapter;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.Spinner;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.AppCompatButton;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class RegisterActivity extends AppCompatActivity {

    private boolean isPasswordVisible = false;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_register);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main_register), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        EditText etUsername = findViewById(R.id.etRegUsername);
        EditText etPassword = findViewById(R.id.etRegPassword);
        Spinner spStatus = findViewById(R.id.spRegStatus);
        ImageButton btnToggle = findViewById(R.id.btnRegTogglePassword);
        AppCompatButton btnRegister = findViewById(R.id.btnRegister);
        AppCompatButton btnReset = findViewById(R.id.btnRegReset);
        TextView tvGoLogin = findViewById(R.id.tvGoLogin);

        String[] statusOptions = {"Admin", "User"};
        ArrayAdapter<String> adapter = new ArrayAdapter<>(
                this, R.layout.item_spinner_nb, statusOptions
        );
        adapter.setDropDownViewResource(R.layout.dropdown_spinner_nb);
        spStatus.setAdapter(adapter);

        btnToggle.setOnClickListener(v -> {
            isPasswordVisible = !isPasswordVisible;
            if (isPasswordVisible) {
                etPassword.setInputType(InputType.TYPE_CLASS_TEXT | InputType.TYPE_TEXT_VARIATION_VISIBLE_PASSWORD);
                btnToggle.setImageResource(R.drawable.ic_eye_off);
            } else {
                etPassword.setInputType(InputType.TYPE_CLASS_TEXT | InputType.TYPE_TEXT_VARIATION_PASSWORD);
                btnToggle.setImageResource(R.drawable.ic_eye);
            }
            etPassword.setSelection(etPassword.getText().length());
        });

        // Sengaja tidak diberi aksi apa pun sesuai ketentuan soal UTS poin 2
        btnRegister.setOnClickListener(v -> {
            // No action
        });

        btnReset.setOnClickListener(v -> {
            etUsername.setText("");
            etPassword.setText("");
            spStatus.setSelection(0);
            etUsername.requestFocus();
        });

        // Kembali ke LoginActivity
        tvGoLogin.setOnClickListener(v -> finish());
    }
}
