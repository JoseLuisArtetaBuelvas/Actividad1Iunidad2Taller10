/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.actividad1iunidad2taller10;

/**
 *
 * @author Zaduke
 */
public class Vehiculo {
    protected String marca;
    
    public Vehiculo(String marca) {
        this.marca = marca;
    }
    
    public void moverse() {
        System.out.println("El vehículo " + marca + " se está moviendo");
    }
}
