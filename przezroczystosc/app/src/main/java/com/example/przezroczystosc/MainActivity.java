package com.example.przezroczystosc;

import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.RadioGroup;
import android.widget.SeekBar;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.ColorUtils;

public class MainActivity extends AppCompatActivity {

    int procentKwadrat = 100;
    int procentPanel = 100;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // 1. Przezroczysty napis
        TextView napisDuzy = findViewById(R.id.napisDuzy);
        TextView procentNapisu = findViewById(R.id.procentNapisu);
        SeekBar suwakNapisu = findViewById(R.id.suwakNapisu);
        int kolorTekstuBazowy = napisDuzy.getCurrentTextColor();

        suwakNapisu.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() {
            @Override
            public void onProgressChanged(SeekBar seekBar, int wartosc, boolean fromUser) {
                int alfa = 255 * wartosc / 100;
                napisDuzy.setTextColor(ColorUtils.setAlphaComponent(kolorTekstuBazowy, alfa));
                procentNapisu.setText(wartosc + "%");
            }

            @Override public void onStartTrackingTouch(SeekBar seekBar) { }
            @Override public void onStopTrackingTouch(SeekBar seekBar) { }
        });

        View kwadratWidok = findViewById(R.id.kwadratWidok);
        TextView procentKwadratu = findViewById(R.id.procentKwadratu);
        Button przyciskMinus = findViewById(R.id.przyciskMinus);
        Button przyciskPlus = findViewById(R.id.przyciskPlus);

        przyciskMinus.setOnClickListener(v -> {
            procentKwadrat = Math.max(0, procentKwadrat - 10);
            kwadratWidok.setAlpha(procentKwadrat / 100f);
            procentKwadratu.setText(procentKwadrat + "%");
            przyciskMinus.setEnabled(procentKwadrat > 0);
            przyciskPlus.setEnabled(procentKwadrat < 100);
        });

        przyciskPlus.setOnClickListener(v -> {
            procentKwadrat = Math.min(100, procentKwadrat + 10);
            kwadratWidok.setAlpha(procentKwadrat / 100f);
            procentKwadratu.setText(procentKwadrat + "%");
            przyciskMinus.setEnabled(procentKwadrat > 0);
            przyciskPlus.setEnabled(procentKwadrat < 100);
        });

        LinearLayout panelTestowy = findViewById(R.id.panelTestowy);
        TextView tekstWPanelu = findViewById(R.id.tekstWPanelu);
        RadioGroup grupaOpcji = findViewById(R.id.grupaOpcji);
        TextView procentPanelu = findViewById(R.id.procentPanelu);
        SeekBar suwakPanelu = findViewById(R.id.suwakPanelu);

        int kolorTlaPanelu = Color.parseColor("#263238");
        int kolorTekstuPanelu = tekstWPanelu.getCurrentTextColor();

        Runnable odswiezPanel = () -> {
            panelTestowy.setBackgroundColor(ColorUtils.setAlphaComponent(kolorTlaPanelu, 255));
            tekstWPanelu.setTextColor(ColorUtils.setAlphaComponent(kolorTekstuPanelu, 255));
            panelTestowy.setAlpha(1f);

            int wybranaOpcja = grupaOpcji.getCheckedRadioButtonId();
            int alfa = 255 * procentPanel / 100;

            if (wybranaOpcja == R.id.opcjaTlo) {
                panelTestowy.setBackgroundColor(ColorUtils.setAlphaComponent(kolorTlaPanelu, alfa));
            } else if (wybranaOpcja == R.id.opcjaTekst) {
                tekstWPanelu.setTextColor(ColorUtils.setAlphaComponent(kolorTekstuPanelu, alfa));
            } else if (wybranaOpcja == R.id.opcjaPanel) {
                panelTestowy.setAlpha(procentPanel / 100f);
            }

            procentPanelu.setText(procentPanel + "%");
        };

        grupaOpcji.setOnCheckedChangeListener((group, checkedId) -> odswiezPanel.run());

        suwakPanelu.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() {
            @Override
            public void onProgressChanged(SeekBar seekBar, int wartosc, boolean fromUser) {
                procentPanel = wartosc;
                odswiezPanel.run();
            }

            @Override public void onStartTrackingTouch(SeekBar seekBar) { }
            @Override public void onStopTrackingTouch(SeekBar seekBar) { }
        });

    }
}