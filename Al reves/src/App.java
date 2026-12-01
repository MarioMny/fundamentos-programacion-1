public class App {


    public static void main(String[] args) {
        int[] numeros = {5,12,7,20,33,8,15,27,40,3};


        System.out.println("Arreglo 'Numeros':");
        mostrarArreglo1(numeros);
        invertirArreglo1(numeros);

        System.out.println("-----------------------");
        System.out.println("Arreglo invertido:");
        mostrarArreglo1(numeros);

        System.out.println("-----------------------");
        System.out.println("Resultado de buscar el 20: " + busnum(numeros, 20));
        System.out.println("Resultado de buscar el 99: " + busnum(numeros, 99));
    }

    public static void mostrarArreglo1(int[] arreglo) {
        for (int i = 0; i < arreglo.length; i++) {
            System.out.print(arreglo[i]+", ");
            
        }
        System.out.println(" ");
        
    }


    public static void invertirArreglo1(int[] arreglo) {
        for (int i = 0; i < arreglo.length / 2; i++) {
            int posicionFinal = arreglo.length - 1 - i;


            int auxiliar = arreglo[i];
            arreglo[i] = arreglo[posicionFinal];
            arreglo[posicionFinal] = auxiliar;
        }
    }

    public static int busnum(int[] arreglo, int numeroEncontrado) {
        for (int i = 0; i < arreglo.length; i++) {
            if (arreglo[i] == numeroEncontrado) {
                return i + 1;
            }
        }
        return -1;
    }
}
