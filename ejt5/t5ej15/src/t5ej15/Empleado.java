/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package t5ej15;

/**
 *
 * @author alumno
 */
public class Empleado {
    //atributos
    private String nombre;
    private int salario;
    private Direccion direccion;
    
    //constructores
    public Empleado(){
        nombre = "";
        salario = 0;
        direccion = new Direccion();
    }
    public Empleado(String n, int s, Direccion dir) {
        nombre = n;
        salario = s;
        direccion = dir;
    }
    
    //getters setters
    public String getNombre(){
        return nombre;
    }
    public void setNombre(String n) {
        nombre = n;
    }
    
    public int getSalario(){
        return salario;
    }
    public void setSalario(int s) {
        salario = s;
    }
    
    public Direccion getDireccion(){
        return direccion;
    }
    public void setDireccion(Direccion dir) {
        direccion = dir;
    }
    //mostrar
    public void mostrarEmpleado(){
        System.out.println("Nombre: " + nombre);
        System.out.println("Salario: " + salario);
        System.out.println("Direccion: ");
        direccion.mostrarDireccion();
    }
}
