/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.actividad1iunidad2taller10;

/**
 *
 * @author Zaduke
 */
public class Profesor extends Persona{
    private String materia;
    
    public Profesor(String nombre, String materia) {
        super(nombre);
        this.materia = materia;
    }
    
    @Override
    public void presentarse() {
        System.out.println("Hola, soy el profesor " + nombre + ", enseño " + materia);
    }
}
