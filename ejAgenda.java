
package ArraysPC;

import java.util.Scanner;

public class ejAgenda {


    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int eleccion = pintarMenu();
        switch (eleccion) {
            case 1: 
                
        }
    }
    
    public static int pintarMenu(){
    System.out.println("-----AGENDA-----");
    System.out.println("OPCIONES:");
    System.out.println("1. nuevo contacto");
    System.out.println("2. buscar contacto");
    System.out.println("3. ver lista");
    Scanner sc = new Scanner(System.in);
    int eleccion = sc.nextInt();
    return eleccion;
    }
}
