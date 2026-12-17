package ejemplosarrays;

import java.util.Arrays;
import java.util.Locale;
import java.util.Scanner;

public class EjemploSplit {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		sc.useLocale(Locale.ENGLISH);
		
		String cadena="lunes,martes,miércoles,jueves,viernes,sabado";
		String [] resultado=cadena.split(",");
		for(int i=0; i<resultado.length;i++)
		System.out.println(resultado[i]);
		
		System.out.println(" ");
		
		//LOS CARACTERES MAS RAROS NECESITAN UN CARACTER ESPECIAL DE AYUDA
		String cadena1="lunes$martes$miércoles$jueves$viernes$sabado";
		String [] resultado1=cadena1.split("\\$"); //tambien sirve para .
		for(int i=0; i<resultado1.length;i++)
		System.out.println(resultado1[i]);
		
		System.out.println(" ");
		
		//LOS BLANCOS SOLO NECESITAN UN ESPACIO EN BLANCO
		String cadena2="lunes martes miércoles jueves viernes sabado";
		String [] resultado2=cadena2.split(" ");
		for(int i=0; i<resultado2.length;i++)
		System.out.println(resultado2[i]);
		
		System.out.println(" ");
		
		//Y UN MIX DE SEPARADORES?
		String cadena3="lunes.martes,miércoles,jueves.viernes;sabado";
		String [] resultado3=cadena3.split("[.,;]");
		for(int i=0; i<resultado3.length;i++)
		System.out.println(resultado3[i]);
		
		System.out.println(" ");
		
		/**Lee un String con varios números decimales separados por $. Transforma el String
		en un array de doubles (usando Split) y ordénalos en orden ascendente.*/
		
		String cadena4="7.5$32.14$1a.2$5$32.1$21";
		String [] resultado4=cadena4.split("\\$");
		
		double numBuscar;
		double cadena4N[]=new double[resultado4.length];
		
		System.out.println("Orden normal: ");
		
		for(int i=0; i<resultado4.length;i++) {
			try {
				cadena4N[i]=Double.parseDouble(resultado4[i]);
				System.out.println(cadena4N[i]);
			}catch(NumberFormatException e) {
				System.out.println("Ups, esto no es un número! Lo pasamos a 0");
				cadena4N[i]=0;
			}
		}
		
		System.out.println(" ");
		Arrays.sort(cadena4N);
		
		System.out.println("Orden menor a mayor: ");
		for(int i=0; i<cadena4N.length;i++) {
			System.out.println(cadena4N[i]);
		}
		
		System.out.println("Anota un número para buscar en el array: ");
		numBuscar=sc.nextDouble();
		
		int pos=Arrays.binarySearch(cadena4N, numBuscar);
		if (pos<0)
			System.out.println("No se ha encontrado el numero");
		else
			System.out.println("Se ha encontrado "+numBuscar+" en la posicion: "+pos);
	}

}
