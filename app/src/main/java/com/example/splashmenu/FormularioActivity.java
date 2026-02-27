package com.example.splashmenu;
import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;

import androidx.appcompat.app.AppCompatActivity;

public class FormularioActivity
        extends AppCompatActivity{

    EditText nombre;
    EditText apellido;
    EditText edad;

    Button enviar;

    @Override
    protected void onCreate(Bundle savedInstanceState){

        super.onCreate(savedInstanceState);

        setContentView(
                R.layout.activity_formulario);

        nombre=findViewById(R.id.nombreInput);

        apellido=findViewById(R.id.apellidoInput);

        edad=findViewById(R.id.edadInput);

        enviar=findViewById(R.id.btnEnviar);

        enviar.setOnClickListener(v->{

            Intent intent=
                    new Intent(this,
                            MostrarActivity.class);

            intent.putExtra(
                    "nombre",
                    nombre.getText().toString());

            intent.putExtra(
                    "apellido",
                    apellido.getText().toString());

            intent.putExtra(
                    "edad",
                    edad.getText().toString());

            startActivity(intent);

        });

    }
}