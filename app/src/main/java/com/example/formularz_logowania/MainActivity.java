package com.example.formularz_logowania;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    EditText imie;
    EditText nazwisko;
    EditText email;
    EditText haslo;

    Button przycisk;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        imie = findViewById(R.id.imie);
        nazwisko = findViewById(R.id.nazwisko);
        email = findViewById(R.id.email);
        haslo = findViewById(R.id.haslo);

        przycisk = findViewById(R.id.przyciskRejestracji);

        przycisk.setOnClickListener(v -> sprawdzFormularz());
    }


    private void sprawdzFormularz() {

        String imieTekst = imie.getText().toString().trim();
        String nazwiskoTekst = nazwisko.getText().toString().trim();
        String emailTekst = email.getText().toString().trim();
        String hasloTekst = haslo.getText().toString().trim();

        if (imieTekst.isEmpty() || nazwiskoTekst.isEmpty() || emailTekst.isEmpty() || hasloTekst.isEmpty()) {
            Toast.makeText(this, "Uzupełnij wszystkie pola", Toast.LENGTH_SHORT).show();
            return;
        }

        if (!emailTekst.contains("@") || !emailTekst.contains(".")) {

            Toast.makeText(this, "podaj poprawny adres email", Toast.LENGTH_SHORT).show();
            return;
        }

        boolean dlugosc = hasloTekst.length() >= 8;

        boolean duza = hasloTekst.matches(".*[A-Z].*");

        boolean mala = hasloTekst.matches(".*[a-z].*");

        boolean specjalny = hasloTekst.matches(".*[^A-Za-z0-9].*");

        String komunikat = "";

        if (!dlugosc) {
            komunikat += "minimum 8 znakow, ";
        }

        if (!duza) {
            komunikat += "dużą literę, ";
        }

        if (!mala) {
            komunikat += "małą literę, ";
        }

        if (!specjalny) {
            komunikat += "znak specjalny, ";
        }

        if (!dlugosc || !duza || !mala || !specjalny) {

            komunikat = komunikat.substring(0, komunikat.length() - 2);

            Toast.makeText(this, "Haslo musi mieć co najmniej: " + komunikat, Toast.LENGTH_LONG).show();
            return;
        }

        Toast.makeText(this, "Dane sa poprawne", Toast.LENGTH_SHORT).show();
    }
}

