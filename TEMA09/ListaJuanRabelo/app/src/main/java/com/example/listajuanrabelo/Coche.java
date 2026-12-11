package com.example.listajuanrabelo;

public class Coche {

    private int id;
    private String modelo;
    private String marca;
    private String imagen;

    public Coche(int id, String modelo, String marca, String imagen) {
        this.id = id;
        this.modelo = modelo;
        this.marca = marca;
        this.imagen = imagen;
    }

    public int getId() {
        return id;
    }

    public String getModelo() {
        return modelo;
    }

    public String getMarca() {
        return marca;
    }

    public String getImagen() {
        return imagen;
    }
}
