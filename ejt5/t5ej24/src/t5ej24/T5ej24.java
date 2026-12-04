/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package t5ej24;

/**
 *
 * @author alumno
 */
public class T5ej24 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        //creo un objeto de cada clase
        Productos p1 = new Productos(1227, 3);
        ProductosFrescos p2 = new ProductosFrescos();
        ProductosRefrigerados p3 = new ProductosRefrigerados(1029, 333, 1235);
        ProductosCongelados p4 = new ProductosCongelados();
        
        //meto parámetros a los 2 objetos que no tienen
        p2.setFechaCaducidad(1128);
        p2.setNumeroLote(67);
        p2.setFechaEnvasado(1226);
        p2.setPaisOrigen("Seychelles");
        
        p4.setFechaCaducidad(1230);
        p4.setNumeroLote(666);
        p4.setTemp(2);
        
        //muestro los objetos
        p1.mostrarProductos();
        System.out.println("------------------");
        p2.mostrarProductosFrescos();
        System.out.println("------------------");
        p3.mostrarProductosRefrigerados();
        System.out.println("------------------");
        p4.mostrarProductosCongelados();
        
    }
    
}
