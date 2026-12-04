
package t5ej12;
import java.util.Scanner;
/**
 *
 * @author alumno
 */
public class T5ej12 {

    
    public static int pedirCateto1() {
        //creo el objeto Scanner
        Scanner entrada = new Scanner(System.in);
        //Declaro una variable
        int c1;
        //Le pido el primer cateto al usuario
        System.out.println("Escribe el primer cateto: ");
        c1 = entrada.nextInt();
        return c1;
    }
    
    public static int pedirCateto2() {
        //creo el objeto Scanner
        Scanner entrada = new Scanner(System.in);
        //Declaro una variable
        int c2;
        //Le pido el segundo cateto al usuario
        System.out.println("Escribe el segundo cateto: ");
        c2 = entrada.nextInt();
        return c2;
    }
    
    public static int calcularHipotenusa(int c1, int c2) {
        //Declaro la variable hipotenusa al cuadrado
        int h2 = (c1 * c1) + (c2 * c2);
        //Hago la hipotenusa real
        int h = (int)Math.sqrt(h2);
        return h;
    }
    
    public static void mostrarResultado(int c1, int c2, int h) {
        System.out.println("El primer cateto es: " + c1 +
                           " El segundo cateto es: " + c2 +
                           " La hipotenusa es: " + h);
    }
    
    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        //creo el objeto
        Triangulo t1 = new Triangulo(pedirCateto1(), pedirCateto2());
        
        //declaro variables
        int c1 = t1.getCateto1();
        int c2 = t1.getCateto2();
        int h = calcularHipotenusa(c1, c2);
        
        //enseño el resultado
        mostrarResultado(c1, c2, h);
    }
    
}
