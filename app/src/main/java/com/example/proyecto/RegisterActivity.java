package com.example.proyecto;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.util.Patterns;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

public class RegisterActivity extends AppCompatActivity {

    TextView txtLogin;

    Button btnCreateAccount;

    EditText etName;
    EditText etEmail;
    EditText etPassword;
    EditText etConfirmPassword;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_register);

        txtLogin = findViewById(R.id.txtLogin);

        btnCreateAccount =
                findViewById(R.id.btnCreateAccount);

        etName =
                findViewById(R.id.etName);

        etEmail =
                findViewById(R.id.etEmail);

        etPassword =
                findViewById(R.id.etPassword);

        etConfirmPassword =
                findViewById(R.id.etConfirmPassword);

        txtLogin.setOnClickListener(view -> {

            Intent intent = new Intent(
                    RegisterActivity.this,
                    MainActivity.class
            );

            startActivity(intent);
            finish();

        });

        btnCreateAccount.setOnClickListener(view -> {

            String nombre =
                    etName.getText().toString().trim();

            String correo =
                    etEmail.getText().toString().trim();

            String password =
                    etPassword.getText().toString();

            String confirmPassword =
                    etConfirmPassword.getText().toString();

            if(nombre.isEmpty()){

                Toast.makeText(
                        this,
                        "Ingresa tu nombre",
                        Toast.LENGTH_SHORT
                ).show();

                return;
            }

            if(!nombre.matches("[A-ZÁÉÍÓÚÑ][a-zA-ZáéíóúÁÉÍÓÚñÑ ]*")){

                Toast.makeText(
                        this,
                        "El nombre debe iniciar con mayúscula y no tener números",
                        Toast.LENGTH_LONG
                ).show();

                return;
            }

            if(correo.isEmpty()){

                Toast.makeText(
                        this,
                        "Ingresa tu correo",
                        Toast.LENGTH_SHORT
                ).show();

                return;
            }

            if(!Patterns.EMAIL_ADDRESS.matcher(correo).matches()){

                Toast.makeText(
                        this,
                        "Ingresa un correo válido",
                        Toast.LENGTH_SHORT
                ).show();

                return;
            }

            if(password.isEmpty()){

                Toast.makeText(
                        this,
                        "Ingresa una contraseña",
                        Toast.LENGTH_SHORT
                ).show();

                return;
            }

            if(password.length() < 6){

                Toast.makeText(
                        this,
                        "La contraseña debe tener mínimo 6 caracteres",
                        Toast.LENGTH_LONG
                ).show();

                return;
            }

            if(confirmPassword.isEmpty()){

                Toast.makeText(
                        this,
                        "Confirma tu contraseña",
                        Toast.LENGTH_SHORT
                ).show();

                return;
            }

            if(!password.equals(confirmPassword)){

                Toast.makeText(
                        this,
                        "Las contraseñas no coinciden",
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

            editor.putString(
                    "nombreUsuario",
                    nombre
            );

            editor.putString(
                    "correoUsuario",
                    correo
            );

            editor.putString(
                    "passwordUsuario",
                    password
            );

            editor.putFloat(
                    "gastadoUsuario",
                    0
            );

            editor.putFloat("limite_Servicios", 0);
            editor.putFloat("gastado_Servicios", 0);

            editor.putFloat("limite_Despensa", 0);
            editor.putFloat("gastado_Despensa", 0);

            editor.putFloat("limite_Transporte", 0);
            editor.putFloat("gastado_Transporte", 0);

            editor.putFloat("limite_Salidas", 0);
            editor.putFloat("gastado_Salidas", 0);

            editor.putString(
                    "saldoUsuario",
                    "0"
            );

            editor.putString(
                    "periodoUsuario",
                    "Mensual"
            );

            editor.apply();

            Intent intent =
                    new Intent(
                            RegisterActivity.this,
                            BudgetActivity.class
                    );

            startActivity(intent);

        });

    }
}