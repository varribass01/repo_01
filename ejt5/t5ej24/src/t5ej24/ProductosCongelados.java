/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package t5ej24;

/**
 *
 * @author alumno
 */
public class ProductosCongelados extends Productos {
    //atributos
    private int temp;
    
    //constructores
    public ProductosCongelados() {
        super();
        this.temp = 0;
    }
    public ProductosCongelados(int fechaCaducidad, int numeroLote, int temp) {
        super (fechaCaducidad, numeroLote);
        this.temp = temp;
    }
    
    //getters y setters
    public int getTemp() {
        return temp;
    }
    public void setTemp(int t) {
        temp = t;
    }
    
    //mostrar
    public void mostrarProductosCongelados() {
        super.mostrarProductos();
        System.out.println("Temperatura de congelación recomendada: " + temp);
    }
}
