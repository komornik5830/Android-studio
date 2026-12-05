package com.example.sortowanie; // podmień na swoją nazwę pakietu

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    EditText txtLiczby;
    Button btnSortuj;
    Button btnWyczysc;
    TextView tvWynik;
    TextView tvBlad;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        txtLiczby = findViewById(R.id.txtLiczby);
        btnSortuj = findViewById(R.id.btnSortuj);
        btnWyczysc = findViewById(R.id.btnWyczysc);
        tvWynik = findViewById(R.id.tvWynik);
        tvBlad = findViewById(R.id.tvBlad);

        btnSortuj.setOnClickListener(v -> {
            tvBlad.setText("");
            String tekstWejsciowy = txtLiczby.getText().toString().trim();

            if (tekstWejsciowy.isEmpty()) {
                tvBlad.setText("Błąd: wpisz 10 liczb.");
                return;
            }

            String[] elementy = tekstWejsciowy.split("[,\\s]+");
            if (elementy.length != 10) {
                tvBlad.setText("Błąd: musisz podać dokładnie 10 liczb.");
                return;
            }

            int[] liczby = new int[10];
            try {
                for (int i = 0; i < 10; i++) {
                    liczby[i] = Integer.parseInt(elementy[i]);
                }
            } catch (NumberFormatException e) {
                tvBlad.setText("Błąd: wszystkie wartości muszą być liczbami całkowitymi.");
                return;
            }

            for (int i = 0; i < liczby.length - 1; i++) {
                for (int j = 0; j < liczby.length - 1 - i; j++) {
                    if (liczby[j] < liczby[j + 1]) {
                        int pomocnicza = liczby[j];
                        liczby[j] = liczby[j + 1];
                        liczby[j + 1] = pomocnicza;
                    }
                }
            }

            String wynikTekst = "Wynik sortowania: ";
            for (int i = 0; i < liczby.length; i++) {
                wynikTekst += liczby[i];
                if (i < liczby.length - 1) {
                    wynikTekst += ", ";
                }
            }
            tvWynik.setText(wynikTekst);
        });

        btnWyczysc.setOnClickListener(v -> {
            txtLiczby.setText("");
            tvWynik.setText("Wynik sortowania:");
            tvBlad.setText("");
        });
    }
}