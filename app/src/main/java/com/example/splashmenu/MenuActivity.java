package com.example.splashmenu;
import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;

public class MenuActivity extends AppCompatActivity {

    Button btnUmb;
    Button btnBuscar;
    Button btnMensajes;

    @Override
    protected void onCreate(Bundle savedInstanceState){

        super.onCreate(savedInstanceState);

        setContentView(R.layout.menu);

        btnUmb=findViewById(R.id.btn_umb_page);

        btnBuscar=findViewById(R.id.btn_search_page);

        btnMensajes=findViewById(R.id.btn_messages);

        btnUmb.setOnClickListener(v->{

            startActivity(
                    new Intent(this,paginaumb.class));

        });

        btnBuscar.setOnClickListener(v->{

            startActivity(
                    new Intent(this,BuscarWebActivity.class));

        });

        btnMensajes.setOnClickListener(v->{

            startActivity(
                    new Intent(this,FormularioActivity.class));

        });

    }
}