
package ArraysPC;


public class ejercicio6string {

    public static void main(String[] args) {
        String nombre = "Álvaro Pérez";
        sinvocales(nombre);
    }
    
    public static void sinvocales(String texto){
        StringBuilder nombre2 = new StringBuilder("");
        for (int i = 0; i < texto.length(); i++){
            if (texto.charAt(i) == 'a' || texto.charAt(i) == 'e'|| texto.charAt(i) == 'i'|| texto.charAt(i) == 'o'|| texto.charAt(i) == 'u'|| texto.charAt(i) == 'A'|| texto.charAt(i) == 'E'|| texto.charAt(i) == 'I'|| texto.charAt(i) == 'O'|| texto.charAt(i) == 'U'){
                
            }
            else{
                nombre2.append(texto.charAt(i));
            }
        }
        System.out.println(nombre2.toString());
    }
}
