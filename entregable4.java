
package ArraysPC;

import java.util.Arrays;

public class entregable4 {

    public static void main(String[] args) {
        int x[] = {1, 2, 7, 3, 17, 8, 27};
        int sietes[] = filtraCon7(x);
        for (int i = 0; i < sietes.length; i++){
            System.out.print(sietes[i]+" ");
        }
    }
    
    public static int[] filtraCon7(int x[]){
        int copia[] = Arrays.copyOf(x, x.length);
        int numeros = 0;
        for (int i = 0; i < copia.length; i++){
            if (String.valueOf(copia[i]).contains("7")){
                numeros++;
            }
            else{
                copia[i] = 0;
            }
        }
        int sietes[] = new int[numeros];
        int contador = 0;
        for (int i = 0; i < copia.length; i++) {
            if (copia[i] != 0){
                sietes[contador] = copia[i];
                contador++;
            }
        }
        return sietes;
    }
    
}
