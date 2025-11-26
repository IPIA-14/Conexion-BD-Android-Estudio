package com.juan.ejemplo_base_de_datos.model;

public class Datos {

    private String nombre;
    private String apellido;
    private String correo;

    public  Datos(String nom, String ape, String co){
        this.nombre = nom;
        this.apellido = ape;
        this.correo = co;
    }
    //METODOS SET PARA DARLE VALOR A LAS VARIABLES

    //si utilizo un metodo que no retonra tiene la palabra reservada void el que si tiene el dato y el return
    public void setNombre(String nombre){
        this.nombre = nombre;
    }
    public void setApellido(String apellido){
        this.apellido = apellido;
    }
    public void  setCorreo(String correo){
        this.correo = correo;
    }

    //METODOS GET PARA OBTENER EL VALOR DE LAS VARIABLES

    public String getNombre(){
        return nombre;
    }
    public  String getApellido(){
        return apellido;
    }
    public  String getCorreo() {
        return correo;
    }

}
