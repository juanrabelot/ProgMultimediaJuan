package com.example.listajuanrabelo;

public class Coche {

    private String modelo;
    private String marca;
    private String imagen;

    public Coche(String modelo, String marca, String imagen) {
        this.modelo = modelo;
        this.marca = marca;
        this.imagen = imagen;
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