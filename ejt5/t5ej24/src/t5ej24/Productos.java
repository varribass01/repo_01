/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package t5ej24;

/**
 *
 * @author alumno
 */
public class Productos {
    //Atributos
    private int fechaCaducidad;
    private int numeroLote;
    
    //Constructor
    public Productos() {
        this.fechaCaducidad = 0;
        this.numeroLote = 0;
    }
    public Productos(int fechaCaducidad, int numeroLote) {
        this.fechaCaducidad = fechaCaducidad;
        this.numeroLote = numeroLote;
    }
    
    //Getters setters
    public int getFechaCaducidad() {
        return fechaCaducidad;
    }
    public void setFechaCaducidad(int fcad) {
        fechaCaducidad = fcad;
    }
    
    public int getNumeroLote() {
        return numeroLote;
    }
    public void setNumeroLote(int numLote) {
        numeroLote = numLote;
    }
    //mostrar
    public void mostrarProductos() {
        System.out.println("Fecha de caducidad: " + fechaCaducidad);
        System.out.println("Número de lote: " + numeroLote);
    }
}
