package com.example.portalipm;

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.View;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class SplashActivity extends AppCompatActivity {

    private static final long SPLASH_DURATION_MS = 3000L; // tepat 3 detik
    private final Handler handler = new Handler(Looper.getMainLooper());
    private int activeDotIndex = 0;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_splash);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main_splash), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        View[] dots = new View[]{
                findViewById(R.id.dot1),
                findViewById(R.id.dot2),
                findViewById(R.id.dot3)
        };

        // Animasi indikator kotak berjalan tiap 450 ms
        Runnable dotRunnable = new Runnable() {
            @Override
            public void run() {
                for (int i = 0; i < dots.length; i++) {
                    dots[i].setBackgroundResource(
                            i == activeDotIndex ? R.drawable.nb_dot_active : R.drawable.nb_dot_inactive
                    );
                }
                activeDotIndex = (activeDotIndex + 1) % dots.length;
                handler.postDelayed(this, 450L);
            }
        };
        handler.post(dotRunnable);

        // Pindah ke LoginActivity setelah 3 detik
        handler.postDelayed(() -> {
            Intent intent = new Intent(SplashActivity.this, LoginActivity.class);
            startActivity(intent);
            finish();
        }, SPLASH_DURATION_MS);
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        handler.removeCallbacksAndMessages(null);
    }
}
