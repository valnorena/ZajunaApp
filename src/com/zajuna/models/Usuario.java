package com.zajuna.models;

public class Usuario {
    private int id;
    private String nombre;
    private String correo;
    private String tipoDoc;
    private String numDoc;
    private String clave;
    private boolean activo;

    public Usuario(int id, String nombre, String correo, String tipoDoc, String numDoc, String clave, boolean activo) {
        this.id = id;
        this.nombre = nombre;
        this.correo = correo;
        this.tipoDoc = tipoDoc;
        this.numDoc = numDoc;
        this.clave = clave;
        this.activo = activo;
    }

    public String getNombre() { return nombre; }
    public String getCorreo() { return correo; }
    public String getTipoDoc() { return tipoDoc; }
    public String getNumDoc() { return numDoc; }
    public String getClave() { return clave; }
    public boolean isActivo() { return activo; }
}