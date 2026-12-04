/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package t5ej25;

/**
 *
 * @author alumno
 */
public class Portatil extends Ordenador {
    //atributos
    private String marca;
    private int tPantalla;
    private int peso;
    
    //constructores
    public Portatil() {
        super();
        this.marca= "";
        this.tPantalla = 0;
        this.peso = 0;
    }
    public Portatil(int cantMemoria, int ram, int capDisc, int modPro, int modGra, int precio, String marca, int tPantalla, int peso) {
        super(cantMemoria, ram, capDisc, modPro, modGra, precio);
        this.marca = marca;
        this.tPantalla = tPantalla;
        this.peso = peso;
    }
    
    //getters y setters
    public String getMarca() {
        return marca;
    }
    public int getTPantalla() {
        return tPantalla;
    }
    public int getPeso() {
        return peso;
    }
    
    public void setMarca(String m) {
        marca = m;
    }
    public void setTPantalla(int tp) {
        tPantalla = tp;
    }
    public void setPeso(int p) {
        peso = p;
    }
    
    //mostrar
    public void mostrarPortatil() {
        super.mostrarOrdenador();
        System.out.println("Marca: " + marca);
        System.out.println("Tamanio de pantalla: " + tPantalla);
        System.out.println("Peso: " + peso);
    }
}
