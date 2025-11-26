package com.juan.ejemplo_base_de_datos.controller;

import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.google.android.material.button.MaterialButton;
import com.google.android.material.textfield.TextInputEditText;
import com.juan.ejemplo_base_de_datos.R;
import com.juan.ejemplo_base_de_datos.model.ConexioBd;
import com.juan.ejemplo_base_de_datos.model.Datos;
import com.juan.ejemplo_base_de_datos.model.Manager;

public class MainActivity extends AppCompatActivity {

    Manager manager;
    EditText txtNombre, txtApellido, txtCorreo;
    Button btenviar;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        txtNombre = findViewById(R.id.edNombre);
        txtApellido = findViewById(R.id.edApe);
        txtCorreo = findViewById(R.id.edCorr);
        btenviar = findViewById(R.id.btSeguir);

        btenviar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                manager = new Manager(MainActivity.this);

                String nombre = txtNombre.getText().toString();
                String apellido = txtApellido.getText().toString();
                String correo =  txtCorreo.getText().toString();


                //PASAMOS LOS VALORES AL POJO
                Datos datos = new Datos(nombre, apellido, correo);
                //LLAMAMOS AL METODO INSEETAR LOS VALORES
                long resul = manager.inserData(datos);

                if (resul > 0){
                    Toast.makeText(MainActivity.this, "Datos insertados ✅", Toast.LENGTH_SHORT).show();
                }
                else{
                    Toast.makeText(MainActivity.this, "Error al insertar los datos ❎✖️", Toast.LENGTH_SHORT).show();
                }

            }
        });



    }
}