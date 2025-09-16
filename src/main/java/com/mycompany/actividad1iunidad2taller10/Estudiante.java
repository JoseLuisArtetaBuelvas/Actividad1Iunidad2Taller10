/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.actividad1iunidad2taller10;

/**
 *
 * @author Zaduke
 */
public class Estudiante extends Persona{
    private String carrera;
    
    public Estudiante(String nombre, String carrera) {
        super(nombre);
        this.carrera = carrera;
    }
    
    @Override
    public void presentarse() {
        System.out.println("Hola, soy " + nombre + ", estudiante de " + carrera);
    }
}
