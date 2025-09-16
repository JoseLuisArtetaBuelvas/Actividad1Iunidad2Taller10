/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.actividad1iunidad2taller10;

/**
 *
 * @author Zaduke
 */
public class Actividad1Iunidad2Taller10 {

    public static void main(String[] args) {
         System.out.println("=====================================");
        System.out.println("TALLER SOBRESCRITURA DE MÉTODOS JAVA");
        System.out.println("Estudiante: [Tu Nombre Aquí]");
        System.out.println("Tutor: JOHN CARLOS ARRIETA ARRIETA");
        System.out.println("=====================================\n");
        
        // ============= EJERCICIO 1 =============
        System.out.println("=== EJERCICIO 1: CLASE PERSONA Y DERIVADAS ===");
        
        // Crear objetos individuales
        Persona persona = new Persona("Juan");
        Estudiante estudiante = new Estudiante("María", "Ingeniería de Sistemas");
        Profesor profesor = new Profesor("Carlos", "Programación Orientada a Objetos");
        
        System.out.println("1.1 Instanciación directa:");
        persona.presentarse();
        estudiante.presentarse();
        profesor.presentarse();
        
        // Polimorfismo con arreglo
        System.out.println("\n1.2 Polimorfismo con arreglo:");
        Persona[] personas = {persona, estudiante, profesor};
        for (Persona p : personas) {
            p.presentarse();
        }
        
        // ============= EJERCICIO 2 =============
        System.out.println("\n\n=== EJERCICIO 2: CLASE VEHICULO Y BICICLETA ===");
        
        // Instanciar objetos
        Vehiculo vehiculo = new Vehiculo("Toyota");
        Bicicleta bicicleta = new Bicicleta("Trek", "de montaña");
        
        System.out.println("2.1 Método base:");
        vehiculo.moverse();
        
        System.out.println("\n2.2 Método sobrescrito:");
        bicicleta.moverse();
        
        System.out.println("\n2.3 Polimorfismo:");
        Vehiculo vehiculoPolimorf = new Bicicleta("Giant", "urbana");
        vehiculoPolimorf.moverse(); // Llama al método de Bicicleta
        
        // ============= EJERCICIO 3 =============
        System.out.println("\n\n=== EJERCICIO 3: USO INCORRECTO DE SOBRESCRITURA ===");
        
        // Crear objeto para demostrar errores
        Perro perro = new Perro("Rex");
        
        System.out.println("3.1 Sobrescritura correcta con @Override:");
        perro.hacerSonido();
        
        System.out.println("\n3.2 Método sin @Override (FUNCIONA PERO ES MALA PRÁCTICA):");
        perro.caminar(5);
        
        System.out.println("\n3.3 Problema del polimorfismo sin @Override:");
        Animal animalPerro = new Perro("Buddy");
        System.out.println("Usando referencia Animal:");
        animalPerro.caminar(3); // ¿Se ejecuta el método de Animal o Perro?
        animalPerro.hacerSonido(); // Con @Override funciona correctamente
        
        // ============= ANÁLISIS FINAL =============
        System.out.println("\n\n=== ANÁLISIS DE ERRORES COMUNES ===");
        System.out.println("❌ ERROR 1 - CAMBIO DE FIRMA:");
        System.out.println("   • No se puede cambiar parámetros en sobrescritura");
        System.out.println("   • Eso crea SOBRECARGA, no SOBRESCRITURA");
        System.out.println("   • El compilador detecta error con @Override");
        
        System.out.println("\n❌ ERROR 2 - NO USAR @Override:");
        System.out.println("   • Funciona pero es PELIGROSO");
        System.out.println("   • Sin verificación del compilador");
        System.out.println("   • Errores tipográficos pasan desapercibidos");
        System.out.println("   • Mantenimiento del código más difícil");
        
        System.out.println("\n✅ MEJORES PRÁCTICAS:");
        System.out.println("   • SIEMPRE usar @Override al sobrescribir");
        System.out.println("   • Mantener firma exacta del método padre");
        System.out.println("   • Probar con polimorfismo");
        System.out.println("   • Documentar cambios de comportamiento");
        
        System.out.println("\n=====================================");
        System.out.println("FIN DEL TALLER - TODOS LOS EJERCICIOS COMPLETADOS");
        System.out.println("=====================================");
    }
}
