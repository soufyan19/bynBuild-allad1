package com.thikri.app;

import android.app.Activity;
import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Color;
import android.os.Bundle;
import android.os.Vibrator;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;

public class MainActivity extends Activity {

    private int currentCount = 0;
    private int totalCount = 0;
    private int thikrIndex = 0;
    private boolean isDarkMode = false;

    private final String[] athkarList = {
        "سُبْحَانَ اللَّهِ وَبِحَمْدِهِ، سُبْحَانَ اللَّهِ الْعَظِيمِ",
        "أَسْتَغْفِرُ اللَّهَ الْعَظِيمَ وَأَتُوبُ إِلَيْهِ",
        "لَا إِلَهَ إِلَّا اللَّهُ وَحْدَهُ لَا شَرِيكَ لَهُ، لَهُ الْمُلْكُ وَلَهُ الْحَمْدُ وَهُوَ عَلَى كُلِّ شَيْءٍ قَدِيرٌ",
        "اللَّهُمَّ صَلِّ وَسَلِّمْ عَلَى نَبِيِّنَا مُحَمَّدٍ",
        "لَا حَوْلَ وَلَا قُوَّةَ إِلَّا بِاللَّهِ الْعَلِيِّ الْعَظِيمِ",
        "الْحَمْدُ لِلَّهِ رَبِّ الْعَالَمِينَ حَمْدًا كَثِيرًا طَيِّبًا مُبَارَكًا فِيهِ"
    };

    private TextView tvCounter, tvTotalLabel, tvThikrText, tvTitle;
    private LinearLayout rootLayout, cardThikr;
    private Button btnTheme;
    private SharedPreferences prefs;
    private Vibrator vibrator;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        prefs = getSharedPreferences("ThikriPrefs", MODE_PRIVATE);
        vibrator = (Vibrator) getSystemService(Context.VIBRATOR_SERVICE);

        currentCount = prefs.getInt("currentCount", 0);
        totalCount = prefs.getInt("totalCount", 0);
        isDarkMode = prefs.getBoolean("isDarkMode", false);

        rootLayout = findViewById(R.id.rootLayout);
        cardThikr = findViewById(R.id.cardThikr);
        tvTitle = findViewById(R.id.tvTitle);
        tvCounter = findViewById(R.id.tvCounter);
        tvTotalLabel = findViewById(R.id.tvTotalLabel);
        tvThikrText = findViewById(R.id.tvThikrText);
        btnTheme = findViewById(R.id.btnTheme);
        Button btnTasbeeh = findViewById(R.id.btnTasbeeh);
        Button btnReset = findViewById(R.id.btnReset);
        Button btnNextThikr = findViewById(R.id.btnNextThikr);

        updateUI();
        applyTheme();

        btnTasbeeh.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                currentCount++;
                totalCount++;
                saveData();
                updateUI();
                if (vibrator != null && vibrator.hasVibrator()) {
                    vibrator.vibrate(35);
                }
            }
        });

        btnReset.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                currentCount = 0;
                saveData();
                updateUI();
            }
        });

        btnNextThikr.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                thikrIndex = (thikrIndex + 1) % athkarList.length;
                tvThikrText.setText(athkarList[thikrIndex]);
            }
        });

        btnTheme.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                isDarkMode = !isDarkMode;
                prefs.edit().putBoolean("isDarkMode", isDarkMode).apply();
                applyTheme();
            }
        });
    }

    private void updateUI() {
        tvCounter.setText(String.valueOf(currentCount));
        tvTotalLabel.setText("مجموع التسبيحات الكلي: " + totalCount);
    }

    private void saveData() {
        prefs.edit()
                .putInt("currentCount", currentCount)
                .putInt("totalCount", totalCount)
                .apply();
    }

    private void applyTheme() {
        if (isDarkMode) {
            rootLayout.setBackgroundColor(Color.parseColor("#0F172A"));
            cardThikr.setBackgroundColor(Color.parseColor("#1E293B"));
            tvTitle.setTextColor(Color.parseColor("#F8FAFC"));
            tvThikrText.setTextColor(Color.parseColor("#F1F5F9"));
            tvTotalLabel.setTextColor(Color.parseColor("#94A3B8"));
            btnTheme.setText("الوضع النهاري");
        } else {
            rootLayout.setBackgroundColor(Color.parseColor("#F5F7FA"));
            cardThikr.setBackgroundColor(Color.parseColor("#FFFFFF"));
            tvTitle.setTextColor(Color.parseColor("#1E293B"));
            tvThikrText.setTextColor(Color.parseColor("#0F172A"));
            tvTotalLabel.setTextColor(Color.parseColor("#64748B"));
            btnTheme.setText("الوضع الليلي");
        }
    }
}
