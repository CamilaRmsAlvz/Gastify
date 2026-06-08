package com.example.proyecto;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.Button;
import android.widget.ProgressBar;
import android.widget.TextView;

public class HomeActivity extends AppCompatActivity {

    Button btnServicios;
    Button btnDespensa;
    Button btnTransporte;
    Button btnSalidas;

    Button btnHistorial;
    Button btnPerfil;

    TextView txtWelcome;
    TextView txtSaldo;
    TextView txtPeriodo;
    TextView txtResumen;

    ProgressBar progressGeneral;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_home);

        btnServicios =
                findViewById(R.id.btnServicios);

        btnDespensa =
                findViewById(R.id.btnDespensa);

        btnTransporte =
                findViewById(R.id.btnTransporte);

        btnSalidas =
                findViewById(R.id.btnSalidas);

        btnHistorial =
                findViewById(R.id.btnHistorial);

        btnPerfil =
                findViewById(R.id.btnPerfil);

        txtWelcome =
                findViewById(R.id.txtWelcome);

        txtSaldo =
                findViewById(R.id.txtSaldo);

        txtPeriodo =
                findViewById(R.id.txtPeriodo);

        txtResumen =
                findViewById(R.id.txtResumen);

        progressGeneral =
                findViewById(R.id.progressGeneral);

        cargarDatos();

        btnHistorial.setOnClickListener(v -> {

            Intent intent =
                    new Intent(
                            HomeActivity.this,
                            HistoryActivity.class
                    );

            startActivity(intent);

        });

        btnPerfil.setOnClickListener(v -> {

            Intent intent =
                    new Intent(
                            HomeActivity.this,
                            ProfileActivity.class
                    );

            startActivity(intent);

        });

        btnServicios.setOnClickListener(v ->
                abrirCategoria("Servicios"));

        btnDespensa.setOnClickListener(v ->
                abrirCategoria("Despensa"));

        btnTransporte.setOnClickListener(v ->
                abrirCategoria("Transporte"));

        btnSalidas.setOnClickListener(v ->
                abrirCategoria("Salidas"));
    }

    private void cargarDatos(){

        SharedPreferences preferences =
                getSharedPreferences(
                        "FinanzasApp",
                        MODE_PRIVATE
                );

        String nombre =
                preferences.getString(
                        "nombreUsuario",
                        "Usuario"
                );

        String saldo =
                preferences.getString(
                        "saldoUsuario",
                        "0"
                );

        String periodo =
                preferences.getString(
                        "periodoUsuario",
                        "Mensual"
                );

        float gastado =
                preferences.getFloat(
                        "gastadoUsuario",
                        0
                );

        txtWelcome.setText(
                "¡Hola, " + nombre + "!"
        );

        txtSaldo.setText(
                "$" + saldo
        );

        txtPeriodo.setText(
                "Periodo: " + periodo
        );

        txtResumen.setText(
                "Gastado: $" +
                        gastado +
                        " | Disponible: $" +
                        saldo
        );

        try {

            double saldoActual =
                    Double.parseDouble(saldo);

            double totalOriginal =
                    saldoActual + gastado;

            int porcentaje =
                    (int)((gastado * 100)
                            / totalOriginal);

            progressGeneral.setProgress(
                    porcentaje
            );

        }
        catch (Exception e){

            progressGeneral.setProgress(0);

        }

        actualizarCategorias();
    }

    private void actualizarCategorias(){

        SharedPreferences preferences =
                getSharedPreferences(
                        "FinanzasApp",
                        MODE_PRIVATE
                );

        float limiteServicios =
                preferences.getFloat(
                        "limite_Servicios",
                        0
                );

        float gastadoServicios =
                preferences.getFloat(
                        "gastado_Servicios",
                        0
                );

        float limiteDespensa =
                preferences.getFloat(
                        "limite_Despensa",
                        0
                );

        float gastadoDespensa =
                preferences.getFloat(
                        "gastado_Despensa",
                        0
                );

        float limiteTransporte =
                preferences.getFloat(
                        "limite_Transporte",
                        0
                );

        float gastadoTransporte =
                preferences.getFloat(
                        "gastado_Transporte",
                        0
                );

        float limiteSalidas =
                preferences.getFloat(
                        "limite_Salidas",
                        0
                );

        float gastadoSalidas =
                preferences.getFloat(
                        "gastado_Salidas",
                        0
                );

        btnServicios.setText(
                "Servicios\n$" +
                        gastadoServicios +
                        " / $" +
                        limiteServicios
        );

        btnDespensa.setText(
                "Despensa\n$" +
                        gastadoDespensa +
                        " / $" +
                        limiteDespensa
        );

        btnTransporte.setText(
                "Transporte\n$" +
                        gastadoTransporte +
                        " / $" +
                        limiteTransporte
        );

        btnSalidas.setText(
                "Salidas\n$" +
                        gastadoSalidas +
                        " / $" +
                        limiteSalidas
        );
    }

    private void abrirCategoria(String categoria){

        Intent intent =
                new Intent(
                        HomeActivity.this,
                        CategoryDetailActivity.class
                );

        intent.putExtra(
                "categoria",
                categoria
        );

        startActivity(intent);
    }

    @Override
    protected void onResume() {
        super.onResume();

        cargarDatos();
    }
}