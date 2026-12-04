/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package t5ej24;

/**
 *
 * @author alumno
 */
public class ProductosFrescos extends Productos {
    //atributos
    private int fechaEnvasado;
    private String paisOrigen;
    
    //constructores
    public ProductosFrescos() {
        super();
        this.fechaEnvasado = 0;
        this.paisOrigen = "";
    }
    public ProductosFrescos(int fechaCaducidad, int numeroLote, int fechaEnvasado, String paisOrigen) {
        super(fechaCaducidad, numeroLote);
        this.fechaEnvasado = fechaEnvasado;
        this.paisOrigen = paisOrigen;
    }
    
    //getters y setters
    public int getFechaEnvasado() {
        return fechaEnvasado;
    }
    public void setFechaEnvasado(int fenv) {
        fechaEnvasado = fenv;
    }
    
    public String getPaisOrigen() {
        return paisOrigen;
    }
    public void setPaisOrigen(String porg) {
        paisOrigen = porg;
    }
    //mostrar
    public void mostrarProductosFrescos() {
        super.mostrarProductos();
        System.out.println("Fecha de envasado: " + fechaEnvasado);
        System.out.println("País de origen: " + paisOrigen);
    }
}
