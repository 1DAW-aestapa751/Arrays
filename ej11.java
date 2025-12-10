package ArraysPC;

import java.util.Scanner;

public class ej11 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Introduce el número de dígitos");
        int digitos = sc.nextInt();
        int clave[] = new int[digitos];
        clave = arrayRNG(clave, 5);
        int prueba[] = new int[digitos];
        boolean iguales = false;
        while (iguales == false){
            System.out.println("dime una combinación");
            prueba = escribirArray(prueba);
            compararArray(clave, prueba);
            iguales = arraysIguales(clave, prueba);
        }
    }
    
    public static int[] arrayRNG(int t[], int max){
        int a[] = new int[t.length];
        for (int i = 0; i<t.length; i++){
            a[i]=(int) (Math.random()*max+1);
        }
        return a;
    }
    
    public static void leerArray(int a[]){
        for (int i = 0; i < a.length; i++) {
            System.out.print(""+a[i]+", ");
        }
        System.out.println("");
    }
    
    public static int[] escribirArray(int t[]){
        Scanner sc = new Scanner(System.in);
        int a[] = new int[t.length];
        for (int i = 0; i < t.length; i++) {
            a[i] = sc.nextInt();
        }
        return a;
    }
    
    public static void compararArray(int a[], int b[]){
        for (int i = 0; i < a.length; i++) {
            if (a[i] == b[i]){
                System.out.print("igual, ");
            }
            else if(a[i]>b[i]){
                System.out.print("más, ");
            }
            else if(a[i]<b[i]){
                System.out.print("menos, ");
            }
        }
        System.out.println("");
    }
    
    public static boolean arraysIguales(int a[], int b[]){
        boolean iguales = true;
        for (int i = 0; i<a.length; i++) {
            if (!(a[i]==b[i])){
                iguales = false;
            }
        }
        return iguales;
    }
}
