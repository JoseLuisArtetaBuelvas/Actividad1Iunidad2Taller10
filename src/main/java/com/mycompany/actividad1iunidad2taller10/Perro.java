/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.actividad1iunidad2taller10;

/**
 *
 * @author Zaduke
 */
public class Perro extends Animal{
        public Perro(String nombre) {
        super(nombre);
    }
    
    // ERROR 1: Cambio de firma - añadir parámetro
    // Esto NO es sobrescritura, es sobrecarga
    /*
    @Override
    public void hacerSonido(String intensidad) {
        System.out.println("El perro ladra " + intensidad);
    }
    */
    
    // ERROR 2: Cambio de tipo de retorno incompatible
    /*
    @Override
    public String hacerSonido() {
        return "Guau guau";
    }
    */
    
    // CORRECTO: Sobrescritura adecuada
    @Override
    public void hacerSonido() {
        System.out.println("El perro " + nombre + " ladra: ¡Guau guau!");
    }
    
    // MAL PRÁCTICA: Sin @Override (funciona pero no es recomendado)
    public void caminar(int velocidad) {
        System.out.println("El perro " + nombre + " corre a velocidad " + velocidad);
    }
}
