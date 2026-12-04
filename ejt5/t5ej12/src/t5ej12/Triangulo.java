
package t5ej12;

/**
 *
 * @author alumno
 */
public class Triangulo {
    //atributos
    
    private int cateto1;
    private int cateto2;
    
    //constructores
    
    public Triangulo() {
        cateto1 = 0;
        cateto2 = 0;
    }
    
    public Triangulo(int cateto1, int cateto2) {
        this.cateto1 = cateto1;
        this.cateto2 = cateto2;
    }
    
    //getters y setters
    
    public int getCateto1() {
        return cateto1;
    }
    public void setCateto1(int c1) {
        cateto1 = c1;
    }
    
    public int getCateto2() {
        return cateto2;
    }
    public void setCateto2(int c2) {
        cateto2 = c2;
    }
    
    
    //mostrar
    public void mostrarTriangulo() {
        System.out.println("Cateto 1: " + cateto1);
        System.out.println("Cateto 2: " + cateto2);
    }
    
}
