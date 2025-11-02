import java.util.Scanner;

public class Ejercicio27 {
    public static void main(String[] args) throws Exception {
        Scanner sc = new Scanner(System.in);
        int suma = 0;
        System.out.println("Ingrese un numero: ");
        int numero = sc.nextInt();
        System.out.println();
        for (int i = 1; i <= numero; i++) {
            if (i % 3 == 0) {
                System.out.println(i);
                suma += i;
            }
        }
        System.out.println("La suma de todos los multiplos de 3 es: " + suma);
        sc.close();
    }
}
