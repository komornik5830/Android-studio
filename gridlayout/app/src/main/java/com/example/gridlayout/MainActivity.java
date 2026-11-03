package com.example.gridlayout;

import android.graphics.Color;
import android.os.Bundle;
import android.view.Gravity;
import android.widget.Button;
import android.widget.EditText;
import android.widget.GridLayout;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;
import java.util.Random;

public class MainActivity extends AppCompatActivity {

    EditText etKostki;
    Button btnLosuj, btnRosnaco, btnMalejaco;
    GridLayout gridKostki;
    TextView tvWyniki;

    ArrayList<Integer> listaWynikow = new ArrayList<>();
    Random rand = new Random();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        etKostki = findViewById(R.id.editTextLiczbaKostek);
        btnLosuj = findViewById(R.id.buttonLosuj);
        btnRosnaco = findViewById(R.id.buttonRosnaco);
        btnMalejaco = findViewById(R.id.buttonMalejaco);
        gridKostki = findViewById(R.id.gridKostki);
        tvWyniki = findViewById(R.id.textViewWyniki);

        btnLosuj.setOnClickListener(v -> losuj());

        btnRosnaco.setOnClickListener(v -> {
            if (listaWynikow.isEmpty()) {
                Toast.makeText(MainActivity.this, "Najpierw wykonaj losowanie!", Toast.LENGTH_SHORT).show();
                return;
            }
            sortUp();
        });

        btnMalejaco.setOnClickListener(v -> {
            if (listaWynikow.isEmpty()) {
                Toast.makeText(MainActivity.this, "Najpierw wykonaj losowanie!", Toast.LENGTH_SHORT).show();
                return;
            }
            sortDown();
        });
    }

    void losuj() {
        String input = etKostki.getText().toString().trim();

        if (input.isEmpty()) {
            Toast.makeText(this, "Błędne dane! Wpisz liczbę.", Toast.LENGTH_SHORT).show();
            return;
        }

        int ile;
        try {
            ile = Integer.parseInt(input);
        } catch (NumberFormatException e) {
            Toast.makeText(this, "Błędne dane! To nie jest prawidłowa liczba.", Toast.LENGTH_SHORT).show();
            return;
        }

        if (ile <= 0) {
            Toast.makeText(this, "Nieprawidłowa liczba! Musi być większa od 0.", Toast.LENGTH_SHORT).show();
            return;
        }

        if (ile > 100) {
            Toast.makeText(this, "przekroczono maksymalną liczbę kostek!", Toast.LENGTH_SHORT).show();
            return;
        }

        listaWynikow.clear();

        for (int i = 0; i < ile; i++) {
            int wynik = rand.nextInt(6) + 1;
            listaWynikow.add(wynik);
        }

        odswiez();
    }

    void sortUp() {
        int n = listaWynikow.size();
        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - i - 1; j++) {
                if (listaWynikow.get(j) > listaWynikow.get(j + 1)) {
                    int temp = listaWynikow.get(j);
                    listaWynikow.set(j, listaWynikow.get(j + 1));
                    listaWynikow.set(j + 1, temp);
                }
            }
        }
        odswiez();
    }

    void sortDown() {
        int n = listaWynikow.size();
        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - i - 1; j++) {
                if (listaWynikow.get(j) < listaWynikow.get(j + 1)) {
                    int temp = listaWynikow.get(j);
                    listaWynikow.set(j, listaWynikow.get(j + 1));
                    listaWynikow.set(j + 1, temp);
                }
            }
        }
        odswiez();
    }

    void odswiez() {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < listaWynikow.size(); i++) {
            sb.append(listaWynikow.get(i));
            if (i < listaWynikow.size() - 1) {
                sb.append(", ");
            }
        }
        tvWyniki.setText(sb.toString());

        gridKostki.removeAllViews();
        gridKostki.setColumnCount(5);

        for (int liczba : listaWynikow) {
            TextView tvKostka = new TextView(this);
            tvKostka.setText(String.valueOf(liczba));
            tvKostka.setTextSize(24);
            tvKostka.setGravity(Gravity.CENTER);
            tvKostka.setTextColor(Color.BLACK);
            tvKostka.setBackgroundColor(Color.LTGRAY);

            GridLayout.LayoutParams params = new GridLayout.LayoutParams();
            params.width = 100;
            params.height = 100;
            params.setMargins(12, 12, 12, 12);
            tvKostka.setLayoutParams(params);

            gridKostki.addView(tvKostka);
        }
    }
}
