package Bloque4_Libro1;
import java.security.PublicKey;
import java.util.Scanner;

public class PresupuestoReforma {
	
	//COLOR TEXTO
	public static final String RESET = "\u001B[0m";
	public static final String AZUL_NEGRITA = "\u001B[1;34m";
	public static final String ROJO = "\u001B[1;31m";
	
	//COLOR FONDO TEXTO
	public static final String TEXTO_SUBRAYADO = "\u001B[4m";
	public static final String FONDO_AMARILLO = "\u001B[43m";
	public static final String FONDO_BLANCO = "\u001B[47m";
	
	public static final int IVA = 21;
	
	public static void main(String[] args) {
		
		Scanner scDatos = new Scanner(System.in);
		
		System.out.println("m2 de la Sala a reformar ? ");
		double salaReformar = scDatos.nextDouble();
		
		System.out.println("PVP/m2 (mano de obra+materiales) ? ");
		double pvpM2 = scDatos.nextDouble();
		
		System.out.println("PVP Gestion y desplazamiento ? ");
		double pvpGestionDesplazamiento = scDatos.nextDouble();
		
		System.out.println("Descuento aplicable % ? ");
		double descuentoAplicable = scDatos.nextDouble();
		
		double subtotalMateriales = salaReformar*pvpM2;
		double baseSinDescuento = subtotalMateriales+pvpGestionDesplazamiento;
		double descuentoTotal = (baseSinDescuento*descuentoAplicable)/100;
		double baseImponible = baseSinDescuento-descuentoTotal;
		double ivaBaseImponible = (baseImponible*IVA)/100;
		
		double total = baseImponible+ivaBaseImponible;
		
		System.out.printf("\n" + FONDO_BLANCO + AZUL_NEGRITA + "%s%n" + RESET , "===PRESUPUESTO DE REFORMA===");
		System.out.printf("Metros cuadrados: %.2f%n" , salaReformar);
		System.out.printf("Precio por m2: %.2f%n" , pvpM2);
		System.out.printf("Coste de Gestion: %.2f%n" , pvpGestionDesplazamiento);
		System.out.printf("Descuento : %.2f%n" , descuentoAplicable);
		
		System.out.println("\n----------DESGLOSE---------");
		System.out.printf("Superficie: %.2f%n" , salaReformar);
		System.out.printf("Precio unitario: %.2f%n" , pvpM2);
		System.out.println("-----------------------------");
		
		System.out.printf("Subtotal materiales: %.2f%n" , subtotalMateriales);
		System.out.printf("Coste de Gestion: %.2f%n" , pvpGestionDesplazamiento);
		System.out.println("------------------------------");
		
		System.out.printf("Base antes del Descuento: %.2f%n" , baseSinDescuento);
		System.out.printf("Descuento%s%.2f%s %.2f%n" , "(" , descuentoAplicable , "%):", descuentoTotal  );
		System.out.printf("Base imponible: %.2f%n" , baseImponible);
		System.out.printf("IVA%s %.2f%n" , "(21%):" , ivaBaseImponible);
		System.out.println("----------------------------");
		System.out.printf(FONDO_AMARILLO + ROJO + "TOTAL: %.2f%n" + RESET , total);
		
		
	}
}
