/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package t5ej15;

/**
 *
 * @author alumno
 */
public class Direccion {
     //atributos
    private String calle;
    private int numero;
    private int puerta;
    private String ciudad;
    
    //constructores
    public Direccion() {
        calle = "";
        numero = 0;
        puerta = 0;
        ciudad = "";
    }
    public Direccion(String ca, int n, int p, String ci) {
        calle = ca;
        numero = n;
        puerta = p;
        ciudad = ci;
    } 
    
    //getters setters
    public String getCalle() {
        return calle;
    }
    public void setCalle(String ca) {
        calle = ca;
    }
    
    public int getNumero() {
        return numero;
    }
    public void setNumero(int n) {
        numero = n;
    }
    
    public int getPuerta(){
        return puerta;
    }
    public void setPuerta(int p) {
        puerta = p;
    }
    
    public String getCiudad(){
        return ciudad;
    }
    public void setCiudad(String ci) {
        ciudad = ci;
    }
    
    //mostrar
    public void mostrarDireccion() {
        System.out.println("Calle: " + calle);
        System.out.println("Número: " + numero);
        System.out.println("Puerta: " + puerta);
        System.out.println("Ciudad: " + ciudad);
    } 
}
