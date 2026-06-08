package com.example.proyecto;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

public class ProfileActivity extends AppCompatActivity {

    TextView txtNombre;
    TextView txtCorreo;

    Button btnCerrarSesion;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_profile);

        txtNombre =
                findViewById(R.id.txtNombre);

        txtCorreo =
                findViewById(R.id.txtCorreo);

        btnCerrarSesion =
                findViewById(R.id.btnCerrarSesion);

        SharedPreferences preferences =
                getSharedPreferences(
                        "FinanzasApp",
                        MODE_PRIVATE
                );

        txtNombre.setText(
                preferences.getString(
                        "nombreUsuario",
                        ""
                )
        );

        txtCorreo.setText(
                preferences.getString(
                        "correoUsuario",
                        ""
                )
        );

        btnCerrarSesion.setOnClickListener(v -> {

            Intent intent =
                    new Intent(
                            ProfileActivity.this,
                            MainActivity.class
                    );

            startActivity(intent);

            finish();

        });
    }
}