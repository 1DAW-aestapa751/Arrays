
package ArraysPC;

public class NewMain {

    public static void main(String[] args) {
        String frase = "Hola que tal estás hoy martes?";
        char arrayfrase[][] = matrizLetras(frase);
        int columnas = 5;
        int filas = (int) Math.ceil((double) frase.replace(" ", "").length() / columnas);
        for (int i = 0; i < filas; i++) {
            for (int j = 0; j < columnas; j++) {
                System.out.print(arrayfrase[i][j]+" ");
            }
            System.out.println("");
        }
    }
    
    public static char[][] matrizLetras(String frase) {
    // 1. Quitamos espacios
    frase = frase.replace(" ", "");

    // 2. Número total de caracteres
    int total = frase.length();

    // 3. Calculamos cuántas filas necesitamos (5 columnas fijas)
    int columnas = 5;
    int filas = (int) Math.ceil((double) total / columnas);

    // 4. Creamos la matriz
    char[][] matriz = new char[filas][columnas];

    // 5. Rellenamos la matriz con los caracteres
    int index = 0;
    for (int i = 0; i < filas; i++) {
        for (int j = 0; j < columnas; j++) {
            if (index < total) {
                matriz[i][j] = frase.charAt(index);
                index++;
            } else {
                // Si se acaban las letras, rellenamos con un espacio o lo que quieras
                matriz[i][j] = ' ';
            }
        }
    }

    return matriz;
    }
}
