package com.example.proyecto;

import androidx.appcompat.app.AppCompatActivity;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.TextView;

public class HistoryActivity extends AppCompatActivity {

    TextView txtHistorial;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_history);

        txtHistorial =
                findViewById(R.id.txtHistorial);

        SharedPreferences preferences =
                getSharedPreferences(
                        "FinanzasApp",
                        MODE_PRIVATE
                );

        String historial =
                preferences.getString(
                        "historial",
                        "No hay movimientos registrados"
                );

        txtHistorial.setText(historial);
    }
}