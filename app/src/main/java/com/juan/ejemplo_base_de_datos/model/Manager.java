package com.juan.ejemplo_base_de_datos.model;

import android.content.ContentValues;
import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

public class Manager {
    //declaramos variables para llamar la conexion

    private ConexioBd conexioBd;
    private SQLiteDatabase db;

    public Manager (Context context){

        //llamo la conexion
        conexioBd = new ConexioBd(context);
    }

    //abre la base de datos en mmodo escritura
    public void openBdWr(){
        //escritura
        db = conexioBd.getWritableDatabase();
    }
    public void openBdRd(){
        //lectura
        db = conexioBd.getWritableDatabase();
    }
    public void closeBd(){
        db.close();
    }

    public long inserData(Datos datos) {
        openBdWr();
        ContentValues values = new ContentValues();
        values.put("NOMBRE", datos.getNombre());
        values.put("APELLIDO", datos.getApellido());
        values.put("CORREO", datos.getCorreo());
        long id = db.insert("DATOS", null, values);
        closeBd();
        return id;
    }
}

