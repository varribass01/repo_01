/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package t5ej25;

/**
 *
 * @author alumno
 */
public class Ordenador {
    //atributos
    private int cantMemoria;
    private int ram;
    private int capDisc;
    private int modPro;
    private int modGra;
    private int precio;
    
    //constructores
    public Ordenador() {
        this.cantMemoria = 0;
        this.ram = 0;
        this.capDisc = 0;
        this.modPro = 0;
        this.modGra = 0;
        this.precio = 0;
    }
    public Ordenador (int cantMemoria, int ram, int capDisc, int modPro, int modGra, int precio) {
        this.cantMemoria = cantMemoria;
        this.ram = ram;
        this.capDisc = capDisc;
        this.modPro = modPro;
        this.modGra = modGra;
        this.precio = precio;
    }
    
    //getters y setters
    public int getCantMemoria() {
        return cantMemoria;
    }
    public int getRam() {
        return ram;
    }
    public int getCapDisc() {
        return capDisc;
    }
    public int getModPro() {
        return modPro;
    }
    public int getModGra() {
        return modGra;
    }
    public int getPrecio() {
        return precio;
    }
    
    public void setCantMemoria(int cantMem) {
        cantMemoria = cantMem;
    }
    public void setRam(int ra) {
        ram = ra;
    }
    public void setCapDisc(int cdisc) {
        capDisc = cdisc;
    }
    public void setModPro(int mpro) {
        modPro = mpro;
    }
    public void setModGra(int mgra) {
        modGra = mgra;
    }
    public void setPrecio(int p) {
        precio = p;
    }
    
    //mostrar
    public void mostrarOrdenador() {
        System.out.println("Cantidad de memoria: " + cantMemoria);
        System.out.println("RAM: " + ram);
        System.out.println("Capacidad del disco duro: " + capDisc);
        System.out.println("Modelo del procesador: " + modPro);
        System.out.println("Modelo de la gráfica: " + modGra);
        System.out.println("Precio: " + precio);
    }
}
