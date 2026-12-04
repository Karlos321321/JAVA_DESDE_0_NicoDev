package Bloque3_Libro1;

public class CalculadoraCompra {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		double precioProducto = 12.50;
		int cantidadComprada = 4;
		double descuentoAplicado = 0.10;
		double ivaAplicado = 0.21;
		
		System.out.println("==== TIKET DE COMPRAR ====");
		System.out.println("Precio por unidad: " + precioProducto);
		System.out.println("Unidades: " + cantidadComprada);
		System.out.println("---------------------------");
		System.out.println("Subtotal: " + (precioProducto*cantidadComprada));
		System.out.println("Descuento: " + (precioProducto*cantidadComprada)/10);
		System.out.println("Base imponible: " + (precioProducto*cantidadComprada));
		System.out.println("Subtotal: " + (precioProducto*cantidadComprada));


	}

}
