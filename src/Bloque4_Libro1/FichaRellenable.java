package Bloque4_Libro1;
import java.util.Scanner;

public class FichaRellenable {

  public static void main(String[] args) {
    
    Scanner sc = new Scanner(System.in);
    
    System.out.println("Cual tu nombre ? ");
    String nombre = sc.nextLine();
    
    System.out.println("Cual tu edad ? ");
    int edad = sc.nextInt();
    
    System.out.println("Cual tu altura ? ");
    double altura = sc.nextDouble();
    
    System.out.println("Cual es tu peso? ");
    double peso = sc.nextDouble();
    
    double imc = peso/(altura*altura);
    
    sc.nextLine();
    
    System.out.println("Cual tu Ciudad ? ");
    String ciudad = sc.nextLine();
    
    System.out.println("Tienes carnet de conducir ? ");
    String carnet = sc.nextLine();
    
    System.out.println("====FICHA=====");
    System.out.printf("Nombre: %s%n", nombre);
    System.out.printf("Edad: %4d años%n", edad);
    System.out.printf("Altura: %.2f m%n" , altura);
    System.out.printf("IMC: %8.2f%n" , imc);
    System.out.printf("Ciudad: %s%n" , ciudad);
    System.out.printf("Carnet: %s%n" , carnet);
    System.out.println("===============");
    sc.close();
    
    
  }
}
