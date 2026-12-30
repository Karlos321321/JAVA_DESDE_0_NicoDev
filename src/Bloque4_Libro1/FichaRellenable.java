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
    
    sc.nextLine();
    
    System.out.println("Cual tu Ciudad ? ");
    String ciudad = sc.nextLine();
    
    System.out.println("Tienes carnet de conducir ? ");
    String carnet = sc.nextLine();
    
    System.out.println("\nNombre completo: " + nombre);
    System.out.println("Edad: " + edad);
    System.out.println("Altura(m)): " + altura);
    System.out.println("Ciudad: " + ciudad);
    System.out.println("Tienes carnet ? " + carnet);
    
    sc.close();
    
    
  }
}
