package com.example.splashmenu;

import android.os.Bundle;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class MostrarActivity
        extends AppCompatActivity{

    TextView nombre;

    TextView apellido;

    TextView edad;

    @Override
    protected void onCreate(Bundle savedInstanceState){

        super.onCreate(savedInstanceState);

        setContentView(
                R.layout.activity_mostrar);

        nombre=findViewById(
                R.id.txtNombre);

        apellido=findViewById(
                R.id.txtApellido);

        edad=findViewById(
                R.id.txtEdad);

        nombre.setText(
                "Nombre: "+
                        getIntent()
                                .getStringExtra("nombre"));

        apellido.setText(
                "Apellido: "+
                        getIntent()
                                .getStringExtra("apellido"));

        edad.setText(
                "Edad: "+
                        getIntent()
                                .getStringExtra("edad"));

    }
}
