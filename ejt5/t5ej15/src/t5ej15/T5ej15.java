/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package t5ej15;

/**
 *
 * @author alumno
 */
public class T5ej15 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        //creo los objetos de dirección
        Direccion d1 = new Direccion("Gran Vía", 12, 3, "Madrid");
        Direccion d2 = new Direccion("Plaza V Centenario", 5, 1, "Malpartida de Plasencia");
        Direccion d3 = new Direccion("Rafael Alberti", 2, 4, "Pisos Picados");
    
        //creo los objetos empleado
        Empleado e1 = new Empleado("Lolito", 2500, d1);
        Empleado e2 = new Empleado("David Cánovas", 2000, d2);
        Empleado e3 = new Empleado("Paco", 55, d3);
    
        e1.mostrarEmpleado();
        System.out.println("---------------------");
        e2.mostrarEmpleado();
        System.out.println("---------------------");
        e3.mostrarEmpleado();
    }
    
}
