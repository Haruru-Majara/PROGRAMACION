package MansoVictoriaArrays;

import java.util.Arrays;
import java.util.Locale;
import java.util.Scanner;

public class MansoVictoriaArrays {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		sc.useLocale(Locale.ENGLISH);
		
		String ciudades[]= {"Madrid","Barcelona","Bilbao","Sevilla","Santander"};
		
		double ventas[]= new double[ciudades.length];
		double ventasSupMedia[]=new double[ventas.length];
		double media=0;
		int contSupMedia=0;
		
		for(int i=0;i<ciudades.length;i++) {
			do {
				System.out.println("Introduce las ventas de "+ciudades[i]+":");
				ventas[i]=sc.nextDouble();
				
				if(ventas[i]<0)
					System.out.println("La cantidad no puede ser negativa.");
				else
					media=media+ventas[i];
			}while(ventas[i]<0);
		}
		System.out.println(" ");
		
		media=media/ciudades.length;
		media=Math.round(media*100.0)/100.0;
		
		System.out.println("Ventas totales: ");
		mostrar(ciudades,ventas);
		
		System.out.println(" ");
		System.out.println("Ventas superiores a la media ("+media+"): ");
		
		for(int i=0;i<ventas.length;i++) {
			if(ventas[i]>media) {
				ventasSupMedia[i]=ventas[i];
				contSupMedia++;
			}
		}
		
		if(contSupMedia==0)
			System.out.println("No hay ventas por encima de la media.");
		else
			for(int i=0;i<ventasSupMedia.length;i++) {
				if(ventasSupMedia[i]>media)
					System.out.println("Las ventas de "+ciudades[i]+": "+ventas[i]);
			}
		
		
		System.out.println(" ");
		Arrays.sort(ventas);
		System.out.println("Venta mayor: "+ventas[ventas.length-1]);
		
	}
	public static void mostrar(String c[], double v[]) {
		for(int i=0;i<c.length;i++) {
			System.out.println("Las ventas en "+c[i]+": "+v[i]);
		}
	}
	
	/*
	public static void mostrarVentasMedia(String c[],double v[],double m) {
		for(int i=0;i<c.length;i++) {
			if(v[i]>m)
				System.out.println("Las ventas en "+c[i]+": "+v[i]);
		}
	}
	*/
	
	/*
	public static void mostrarVentasMayor(double v[]) {
		double mayor=0;
		for(int i=0;i<v.length;i++) {
			if(v[i]>mayor)
				mayor=v[i];
		}
		System.out.println("Venta mayor: "+mayor);
	}
	*/
}
