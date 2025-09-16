/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.actividad1iunidad2taller10;

/**
 *
 * @author Zaduke
 */
public class Bicicleta extends Vehiculo{
    private String tipo;
    
    public Bicicleta(String marca, String tipo) {
        super(marca);
        this.tipo = tipo;
    }
    
    @Override
    public void moverse() {
        System.out.println("La bicicleta " + tipo + " marca " + marca + " se mueve pedaleando");
    }
}
