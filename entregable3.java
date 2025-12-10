
package ArraysPC;

import java.util.Scanner;


public class entregable3 {


    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int tabla[][] = new int[4][5];
        int sfilas = 0; 
        int scolum = 0; 
        int total = 0;
        for (int i = 0; i<tabla.length; i++){
            for (int j = 0; j<tabla[i].length; j++){
                System.out.println("("+i+", "+j+")");
                tabla[i][j] = sc.nextInt();
            } 
        }
        for (int i = 0; i<tabla.length; i++){
            for (int j = 0; j<tabla[i].length; j++){
                System.out.print(tabla[i][j]+" ");
            } 
            System.out.println("");
        }
        for (int i = 0; i < 4; i++) {
            sfilas = 0;
            for (int j = 0; j<tabla[i].length; j++){
                sfilas += tabla[i][j];
            } 
            System.out.println("Suma fila "+i+":"+sfilas);
            total += sfilas;
        }
        for (int i = 0; i < 5; i++) {
            scolum = 0;
            for (int j = 0; j<tabla.length; j++){
                scolum += tabla[j][i];
            } 
            System.out.println("Suma columna "+i+":"+scolum);
        }
        System.out.println("");
        System.out.println("El total es:"+total);
    }
    
}
