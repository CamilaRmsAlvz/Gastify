package com.example.proyecto;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

public class MainActivity extends AppCompatActivity {

    Button btnRegister;
    Button btnLogin;

    EditText etCorreo;
    EditText etPassword;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        btnRegister =
                findViewById(R.id.btnRegister);

        btnLogin =
                findViewById(R.id.btnLogin);

        etCorreo =
                findViewById(R.id.etCorreo);

        etPassword =
                findViewById(R.id.etPassword);

        btnRegister.setOnClickListener(view -> {

            Intent intent =
                    new Intent(
                            MainActivity.this,
                            RegisterActivity.class
                    );

            startActivity(intent);

        });

        btnLogin.setOnClickListener(view -> {

            String correo =
                    etCorreo.getText()
                            .toString()
                            .trim();

            String password =
                    etPassword.getText()
                            .toString()
                            .trim();

            if(correo.isEmpty()){

                Toast.makeText(
                        this,
                        "Ingresa tu correo",
                        Toast.LENGTH_SHORT
                ).show();

                return;
            }

            if(password.isEmpty()){

                Toast.makeText(
                        this,
                        "Ingresa tu contraseña",
                        Toast.LENGTH_SHORT
                ).show();

                return;
            }

            SharedPreferences preferences =
                    getSharedPreferences(
                            "FinanzasApp",
                            MODE_PRIVATE
                    );

            String correoGuardado =
                    preferences.getString(
                            "correoUsuario",
                            ""
                    );

            String passwordGuardada =
                    preferences.getString(
                            "passwordUsuario",
                            ""
                    );

            if(correo.equals(correoGuardado)
                    && password.equals(passwordGuardada)){

                Intent intent =
                        new Intent(
                                MainActivity.this,
                                HomeActivity.class
                        );

                startActivity(intent);

                finish();

            }else{

                Toast.makeText(
                        this,
                        "Correo o contraseña incorrectos",
                        Toast.LENGTH_LONG
                ).show();

            }

        });

    }
}