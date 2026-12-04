/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package t5ej25;

/**
 *
 * @author alumno
 */
public class Servidor extends Ordenador {
    //atributos
    private int tMonitor;
    private int modTe;
    private int modRa;
    
    //constructores
    public Servidor() {
        super();
        this.tMonitor = 0;
        this.modTe = 0;
        this.modRa = 0;
        }
    
    public Servidor(int cantMemoria, int ram, int capDisc, int modPro, int modGra, int precio, int tMonitor, int modTe, int modRa) {
        super(cantMemoria, ram, capDisc, modPro, modGra, precio);
        this.tMonitor = tMonitor;
        this.modTe = modTe;
        this.modRa = modRa;
    }
    
    //getters y setters
    public int getTMonitor() {
        return tMonitor;
    }
    public int getModTe() {
        return modTe;
    }
    public int getModRa() {
        return modRa;
    }
    
    public void setTMonitor(int t) {
        tMonitor = t;
    }
    public void setModTe(int modt) {
        modTe = modt;
    }
    public void setModRa(int modr) {
        modRa = modr;
    }
    //mostrar
    public void mostrarServidor() {
        super.mostrarOrdenador();
        System.out.println("Tamanio del monitor: " + tMonitor);
        System.out.println("Modelo del teclado: " + modTe);
        System.out.println("Modelo del ratón: " + modRa);
    }
}
