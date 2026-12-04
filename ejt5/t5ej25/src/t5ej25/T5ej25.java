/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package t5ej25;
import java.util.Scanner;
/**
 *
 * @author alumno
 */
public class T5ej25 {
    //métodos de la clase ordenador
    public static int pedirCapacidadDisco() {
        //Creo el objeto scanner
        Scanner sc1 = new Scanner(System.in);
        //Le pedimos la capacidad al usuario en un bucle
        boolean pass = false;
        int capDisc;
        do {
            System.out.println("Introduce la capacidad del disco duro, tiene que ser múltiplo de 5:" );
            capDisc = sc1.nextInt();
            if (capDisc % 5 == 0) {
                pass = true;
            }else {
                System.out.println("ERROR: ese número no es múltiplo de 5");
            }
        }while(pass == false);
        return capDisc;
    }
    
    public static int pedirModeloProcesador() {
        //Creo el objeto Scanner
        Scanner sc3 = new Scanner(System.in);
        boolean pass = false;
        int modelo;
        //le pido al usuario el precio mediante un bucle con un if
        do {
            System.out.println("Elige uno de los 10 modelos, cuanto mayor sea el número, mejor el modelo:" );
            modelo = sc3.nextInt();
            if (modelo <= 10) {
                pass = true;
            }else {
                System.out.println("ERROR: has puesto un número que no está entre el 1 y el 10");
            }
        }while(pass == false);
        return modelo;
    }
    
    public static int pedirPrecio() {
        //Creo el objeto Scanner
        Scanner sc2 = new Scanner(System.in);
        boolean pass = false;
        int precio;
        //le pido al usuario el precio mediante un bucle con un if
        do {
            System.out.println("Introduce el precio:" );
            precio = sc2.nextInt();
            if (precio >= 0) {
                pass = true;
            }else {
                System.out.println("ERROR: has puesto un número menor que 0");
            }
        }while(pass == false);
        return precio;
    }
    
    //métodos de la clase Servidor
    public static int pedirTamanioMonitor() {
        //Creo el objeto Scanner
        Scanner sc1 = new Scanner(System.in);
        boolean pass = false;
        int tamanio;
        //le pido al usuario el precio mediante un bucle con un if
        do {
            System.out.println("Elige el tamanio del monitor, tiene que ser mayor que 14:" );
            tamanio = sc1.nextInt();
            if (tamanio > 14) {
                pass = true;
            }else {
                System.out.println("ERROR: has puesto un número menor o igual que 14");
            }
        }while(pass == false);
        return tamanio;
    }
    
    public static void main(String[] args) {
        //creo 2 objetos de Servidor y 2 de portátil con el constructor parametrizado
        Servidor s1 = new Servidor(2, 32, 1, 3, 1, 600, 20, 15, 6);
        Servidor s2 = new Servidor(2, 32, 1, 3, 1, 550, 17, 12, 6);
        Portatil p1 = new Portatil(2, 32, 1, 3, 1, 900, "HP", 20, 9);
        Portatil p2 = new Portatil(2, 32, 1, 3, 1, 950, "ASUS", 23, 10);
        
        //creo un objeto Servidor por defecto y hago sus setters
        Servidor s3 = new Servidor();
        s3.setCantMemoria(2);
        s3.setRam(32);
        s3.setCapDisc(pedirCapacidadDisco());
        s3.setModPro(pedirModeloProcesador());
        s3.setModGra(3);
        s3.setPrecio(pedirPrecio());
        s3.setTMonitor(pedirTamanioMonitor());
        s3.setModTe(6);
        s3.setModRa(7);
        
        //Ahora croe un objeto Portatil por defecto y hago sus setters
        Portatil p3 = new Portatil();
        p3.setCantMemoria(5);
        p3.setRam(32);
        p3.setCapDisc(pedirCapacidadDisco());
        p3.setModPro(pedirModeloProcesador());
        p3.setModGra(7);
        p3.setPrecio(pedirPrecio());
        p3.setMarca("MarcaPredeterminada");
        p3.setTPantalla(40);
        p3.setPeso(11);
        
        //Ahora muestro los 6 objetos
        System.out.println("---SERVIDORES---");
        s1.mostrarServidor();
        System.out.println("------------");
        s2.mostrarServidor();
        System.out.println("------------");
        s3.mostrarServidor();
        System.out.println("------------");
        System.out.println("---PORTÁTILES---");
        p1.mostrarPortatil();
        System.out.println("------------");
        p2.mostrarPortatil();
        System.out.println("------------");
        p3.mostrarPortatil();
    }
}
