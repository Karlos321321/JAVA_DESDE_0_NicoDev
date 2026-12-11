package Bloque3_Libro1;

//============================
public class CalculadoraCompra {
//============================
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		double precioProducto = 12.50;
		int cantidadComprada = 4;
		double descuentoAplicado = 0.10; // 10%
		double ivaAplicado = 0.21; // 21%
		
		double subtotal = precioProducto*cantidadComprada;
		double descuento = precioProducto*cantidadComprada/10;
		double baseImponible = subtotal-(subtotal/10);
		double ivaCompra = (subtotal-(subtotal/10))*ivaAplicado;
		double totalCompra = baseImponible+ivaCompra;
		
		
		System.out.println("==== TIKET DE COMPRAR ====");
		System.out.println("Precio por unidad: " + precioProducto);
		System.out.println("Unidades: " + cantidadComprada);
		System.out.println("---------------------------");
		System.out.println("Subtotal: " + subtotal);
		System.out.println("Descuento: " + descuento);
		System.out.println("Base imponible: " + baseImponible);
		System.out.println("IVA: " + ivaCompra);
		System.out.println("------------------------");
		System.out.println("Total ---> " + totalCompra);
		


	}
}
