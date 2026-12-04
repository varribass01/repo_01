/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package t5ej24;

/**
 *
 * @author alumno
 */
public class ProductosRefrigerados extends Productos {
    //atributos
    private int codigoOrganismo;
    
    //constructores
    public ProductosRefrigerados() {
        super();
        this.codigoOrganismo = 0;
    }
    public ProductosRefrigerados(int fechaCaducidad, int numeroLote, int codigoOrganismo) {
        super(fechaCaducidad, numeroLote);
        this.codigoOrganismo = codigoOrganismo;
    }
    
    //getters y setters
    public int getCodigoOrganismo() {
        return codigoOrganismo;
    }
    public void setCodigoOrganismo(int code) {
        codigoOrganismo = code;
    }
    
    //mostrar
    public void mostrarProductosRefrigerados() {
        super.mostrarProductos();
        System.out.println("Código de organismo de supervisión alimenticia: " + codigoOrganismo );
    }
}
