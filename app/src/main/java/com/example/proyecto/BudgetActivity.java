package com.example.proyecto;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.Toast;

public class BudgetActivity extends AppCompatActivity {

    Button btnGuardarPresupuesto;

    EditText etSaldo;

    RadioGroup radioGroupPeriodo;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_budget);

        btnGuardarPresupuesto =
                findViewById(R.id.btnGuardarPresupuesto);

        etSaldo =
                findViewById(R.id.etSaldo);

        radioGroupPeriodo =
                findViewById(R.id.radioGroupPeriodo);

        btnGuardarPresupuesto.setOnClickListener(view -> {

            String saldo =
                    etSaldo.getText().toString();

            if(saldo.isEmpty()){

                Toast.makeText(
                        this,
                        "Ingresa un saldo",
                        Toast.LENGTH_SHORT
                ).show();

                return;
            }

            double saldoNumero =
                    Double.parseDouble(saldo);

            if(saldoNumero <= 0){

                Toast.makeText(
                        this,
                        "El saldo debe ser mayor a 0",
                        Toast.LENGTH_SHORT
                ).show();

                return;
            }

            int selectedId =
                    radioGroupPeriodo.getCheckedRadioButtonId();

            if(selectedId == -1){

                Toast.makeText(
                        this,
                        "Selecciona un periodo",
                        Toast.LENGTH_SHORT
                ).show();

                return;
            }

            RadioButton radioButton =
                    findViewById(selectedId);

            String periodo =
                    radioButton.getText().toString();

            SharedPreferences preferences =
                    getSharedPreferences(
                            "FinanzasApp",
                            MODE_PRIVATE
                    );

            SharedPreferences.Editor editor =
                    preferences.edit();

            editor.putString(
                    "saldoUsuario",
                    saldo
            );

            editor.putString(
                    "periodoUsuario",
                    periodo
            );

            editor.apply();

            Intent intent =
                    new Intent(
                            BudgetActivity.this,
                            HomeActivity.class
                    );

            startActivity(intent);

        });

    }
}