package Bloque4_Libro1;

import java.util.Scanner;

public class EdadEnDias {

  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);

    System.out.println("Cual tu edad ? ");
    int edad = sc.nextInt();

    int edadDias = edad * 365;
    int edadHoras = (edad * 365) * 24;
    int edadMinutos = edadHoras * 60;
    long edadSegundos = edadMinutos*60;

    System.out.printf("\nHas vivido aproximadamente: \n%d dias%n%d horas%n%d minutos%n%d segundos%n",edadDias,edadHoras,edadMinutos,edadSegundos);
    
    sc.close();
    
  }
}
