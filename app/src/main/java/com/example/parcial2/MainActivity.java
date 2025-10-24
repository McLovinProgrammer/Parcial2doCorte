package com.example.parcial2;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.AppCompatButton;

public class MainActivity extends AppCompatActivity {

    EditText etUsuario;
    EditText etContraseña;
    AppCompatButton btnIngresar;

    @SuppressLint("WrongViewCast")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);


        SharedPreferences preferences = getSharedPreferences("datos_usuario", MODE_PRIVATE);
        String usuarioGuardado = preferences.getString("usuario", null);

        if (usuarioGuardado != null) {
            Intent i = new Intent(MainActivity.this, Pantalla2.class);
            i.putExtra("Usuario", usuarioGuardado);
            startActivity(i);
            finish();
            return;
        }

        setContentView(R.layout.activity_main);

        etUsuario = findViewById(R.id.etUsuario);
        etContraseña = findViewById(R.id.etContraseña);
        btnIngresar = findViewById(R.id.btnIngresar);

        btnIngresar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                String val1 = etUsuario.getText().toString().trim();
                String val2 = etContraseña.getText().toString().trim();

                if (val1.isEmpty() || val2.isEmpty()) {
                    Toast.makeText(MainActivity.this, "Los campos están vacíos", Toast.LENGTH_SHORT).show();
                    return;
                }

                if (val1.equals("uac123") && val2.equals("12345678")) {

                    SharedPreferences preferences = getSharedPreferences("datos_usuario", MODE_PRIVATE);
                    SharedPreferences.Editor editor = preferences.edit();
                    editor.putString("usuario", val1);
                    editor.apply();

                    Intent i = new Intent(MainActivity.this, Pantalla2.class);
                    i.putExtra("Usuario", val1);
                    startActivity(i);
                    finish();
                } else {
                    Toast.makeText(MainActivity.this, "Usuario o contraseña incorrectos", Toast.LENGTH_SHORT).show();
                }
            }
        });
    }
}
