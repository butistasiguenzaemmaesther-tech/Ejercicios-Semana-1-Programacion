import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("¿Cómo te llamas? ");
        String nombre = sc.nextLine();

        System.out.print("¿Cuál es el precio del producto? ");
        double precio = sc.nextDouble();

        System.out.println(nombre + ", el producto cuesta $" + precio);

        sc.close();
    }
}