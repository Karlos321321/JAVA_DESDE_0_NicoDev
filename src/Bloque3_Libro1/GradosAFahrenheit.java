package Bloque3_Libro1;

public class GradosAFahrenheit {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		double celsius = 25.0;
		double fahrenheit = 77.0;
		
		double gradosFahrenheit = celsius*9/5+32;
		double gradosCelsius = (fahrenheit-32)*5/9;
				
		System.out.println(celsius + " ºC equivalen a " + gradosFahrenheit + " ºF");
		System.out.println(fahrenheit + " ºF equivalen a " + gradosCelsius + " ºC");
				

	}

}
