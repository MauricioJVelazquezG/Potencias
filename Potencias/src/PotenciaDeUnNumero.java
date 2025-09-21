public class PotenciaDeUnNumero {
    public static int potencia (int base, int pote) {
        if (pote == 0) {
            return 1;
        } else {
            return base * potencia(base, pote - 1); 
        }
    }

    public static void main (String [] args){
        int base = 5;
        int pote = 3;
        int respuesta = potencia(base, pote);

        System.out.println("La respuesta de " + base + " a la potencia " + pote + ", es: " + respuesta);
    }
}
