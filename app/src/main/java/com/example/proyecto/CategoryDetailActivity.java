package com.example.proyecto;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.Color;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.Toast;

public class CategoryDetailActivity extends AppCompatActivity {

    TextView txtCategoria;
    TextView txtLimite;
    TextView txtGastado;
    TextView txtRestante;

    ProgressBar progressCategoria;

    EditText etLimiteCategoria;

    Button btnGuardarLimite;
    Button btnRegistrarGastoCategoria;

    String categoria;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_category_detail);

        txtCategoria =
                findViewById(R.id.txtCategoria);

        txtLimite =
                findViewById(R.id.txtLimite);

        txtGastado =
                findViewById(R.id.txtGastado);

        txtRestante =
                findViewById(R.id.txtRestante);

        progressCategoria =
                findViewById(R.id.progressCategoria);

        etLimiteCategoria =
                findViewById(R.id.etLimiteCategoria);

        btnGuardarLimite =
                findViewById(R.id.btnGuardarLimite);

        btnRegistrarGastoCategoria =
                findViewById(R.id.btnRegistrarGastoCategoria);

        categoria =
                getIntent().getStringExtra("categoria");

        txtCategoria.setText(categoria);

        cargarDatos();

        btnGuardarLimite.setOnClickListener(v -> {

            String limiteTexto =
                    etLimiteCategoria.getText().toString();

            if(limiteTexto.isEmpty()){

                Toast.makeText(
                        this,
                        "Ingresa un límite",
                        Toast.LENGTH_SHORT
                ).show();

                return;
            }

            SharedPreferences preferences =
                    getSharedPreferences(
                            "FinanzasApp",
                            MODE_PRIVATE
                    );

            SharedPreferences.Editor editor =
                    preferences.edit();

            editor.putFloat(
                    "limite_" + categoria,
                    Float.parseFloat(limiteTexto)
            );

            editor.apply();

            cargarDatos();

        });

        btnRegistrarGastoCategoria.setOnClickListener(v -> {

            Intent intent =
                    new Intent(
                            CategoryDetailActivity.this,
                            RegisterExpenseActivity.class
                    );

            startActivity(intent);

        });

    }

    private void cargarDatos(){

        SharedPreferences preferences =
                getSharedPreferences(
                        "FinanzasApp",
                        MODE_PRIVATE
                );

        float limite =
                preferences.getFloat(
                        "limite_" + categoria,
                        0
                );

        float gastado =
                preferences.getFloat(
                        "gastado_" + categoria,
                        0
                );

        float restante =
                limite - gastado;

        txtLimite.setText("$" + limite);

        txtGastado.setText("$" + gastado);

        txtRestante.setText("$" + restante);

        if(limite > 0){

            int porcentaje =
                    (int)((gastado * 100) / limite);

            progressCategoria.setProgress(
                    porcentaje
            );

            float disponible =
                    (restante * 100) / limite;

            if(disponible > 70){

                txtRestante.setTextColor(
                        Color.GREEN
                );

            }
            else if(disponible >= 50){

                txtRestante.setTextColor(
                        Color.YELLOW
                );

            }
            else if(disponible >= 20){

                txtRestante.setTextColor(
                        Color.rgb(
                                255,
                                165,
                                0
                        )
                );

            }
            else{

                txtRestante.setTextColor(
                        Color.RED
                );

            }

            if(restante <= 0){

                txtRestante.setText(
                        "⚠ SALDO AGOTADO"
                );

                txtRestante.setTextColor(
                        Color.RED
                );

            }

        }
    }

    @Override
    protected void onResume() {
        super.onResume();
        cargarDatos();
    }
}