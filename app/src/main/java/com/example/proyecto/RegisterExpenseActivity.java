package com.example.proyecto;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.Toast;

public class RegisterExpenseActivity extends AppCompatActivity {

    Spinner spCategoria;
    Spinner spTipo;

    EditText etTitulo;
    EditText etMonto;
    EditText etDescripcion;
    EditText etFecha;

    Button btnGuardarMovimiento;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_register_expense);

        spCategoria = findViewById(R.id.spCategoria);
        spTipo = findViewById(R.id.spTipo);

        etTitulo = findViewById(R.id.etTitulo);
        etMonto = findViewById(R.id.etMonto);
        etDescripcion = findViewById(R.id.etDescripcion);
        etFecha = findViewById(R.id.etFecha);

        btnGuardarMovimiento =
                findViewById(R.id.btnGuardarMovimiento);

        String[] categorias = {
                "Servicios",
                "Despensa",
                "Transporte",
                "Salidas"
        };

        String[] tipos = {
                "Gasto",
                "Ingreso"
        };

        ArrayAdapter<String> categoriaAdapter =
                new ArrayAdapter<>(
                        this,
                        android.R.layout.simple_spinner_item,
                        categorias
                );

        categoriaAdapter.setDropDownViewResource(
                android.R.layout.simple_spinner_dropdown_item
        );

        spCategoria.setAdapter(categoriaAdapter);

        ArrayAdapter<String> tipoAdapter =
                new ArrayAdapter<>(
                        this,
                        android.R.layout.simple_spinner_item,
                        tipos
                );

        tipoAdapter.setDropDownViewResource(
                android.R.layout.simple_spinner_dropdown_item
        );

        spTipo.setAdapter(tipoAdapter);

        btnGuardarMovimiento.setOnClickListener(view -> {

            String titulo =
                    etTitulo.getText().toString().trim();

            String montoTexto =
                    etMonto.getText().toString().trim();

            String fecha =
                    etFecha.getText().toString().trim();

            if(titulo.isEmpty()){

                Toast.makeText(
                        this,
                        "Ingresa un título",
                        Toast.LENGTH_SHORT
                ).show();

                return;
            }

            if(montoTexto.isEmpty()){

                Toast.makeText(
                        this,
                        "Ingresa un monto",
                        Toast.LENGTH_SHORT
                ).show();

                return;
            }

            double monto =
                    Double.parseDouble(montoTexto);

            if(monto <= 0){

                Toast.makeText(
                        this,
                        "El monto debe ser mayor a 0",
                        Toast.LENGTH_SHORT
                ).show();

                return;
            }

            if(fecha.isEmpty()){

                Toast.makeText(
                        this,
                        "Ingresa una fecha",
                        Toast.LENGTH_SHORT
                ).show();

                return;
            }

            if(!fecha.matches("\\d{2}/\\d{2}/\\d{4}")){

                Toast.makeText(
                        this,
                        "Formato de fecha: DD/MM/AAAA",
                        Toast.LENGTH_LONG
                ).show();

                return;
            }

            String tipo =
                    spTipo.getSelectedItem().toString();

            String categoria =
                    spCategoria.getSelectedItem().toString();

            SharedPreferences preferences =
                    getSharedPreferences(
                            "FinanzasApp",
                            MODE_PRIVATE
                    );

            String saldoGuardado =
                    preferences.getString(
                            "saldoUsuario",
                            "0"
                    );

            double saldo =
                    Double.parseDouble(
                            saldoGuardado
                    );

            double gastado =
                    preferences.getFloat(
                            "gastadoUsuario",
                            0
                    );

            float gastadoCategoria =
                    preferences.getFloat(
                            "gastado_" + categoria,
                            0
                    );

            float limiteCategoria =
                    preferences.getFloat(
                            "limite_" + categoria,
                            0
                    );

            if(tipo.equals("Gasto")){

                if(gastadoCategoria + monto >
                        limiteCategoria){

                    Toast.makeText(
                            this,
                            "Saldo insuficiente en la categoría",
                            Toast.LENGTH_LONG
                    ).show();

                    return;
                }

                saldo = saldo - monto;

                gastado = gastado + monto;

                gastadoCategoria =
                        gastadoCategoria +
                                (float)monto;

            }else{

                saldo = saldo + monto;

            }

            SharedPreferences.Editor editor =
                    preferences.edit();

            editor.putString(
                    "saldoUsuario",
                    String.valueOf(saldo)
            );

            editor.putFloat(
                    "gastadoUsuario",
                    (float) gastado
            );

            editor.putFloat(
                    "gastado_" + categoria,
                    gastadoCategoria
            );

            String historialAnterior =
                    preferences.getString(
                            "historial",
                            ""
                    );

            String nuevoMovimiento =
                    fecha +
                            " | " +
                            tipo +
                            " | " +
                            categoria +
                            " | $" +
                            monto +
                            " | " +
                            titulo +
                            "\n\n";

            editor.putString(
                    "historial",
                    historialAnterior +
                            nuevoMovimiento
            );

            editor.apply();

            Toast.makeText(
                    this,
                    "Movimiento guardado",
                    Toast.LENGTH_SHORT
            ).show();

            Intent intent =
                    new Intent(
                            RegisterExpenseActivity.this,
                            HomeActivity.class
                    );

            startActivity(intent);

            finish();

        });

    }
}