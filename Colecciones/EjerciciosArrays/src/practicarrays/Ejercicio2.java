package practicarrays;

import java.util.Random;
import java.util.Scanner;

/**
 * Leed 5 números en un array, sólo dejad introducir cada número si es positivo, si no lo es
 * volved a pedirlo hasta que lo sea. Después recorred el array y mostrad
 * sus cuadrados.
 * */

public class Ejercicio2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		
		int numeros[]=new int[5];
		int num,cont=0;
		
		for(int i=0;i<numeros.length;i++) {
			do {
				System.out.println("Anota un número positivo: ");
				num=sc.nextInt();
				
				if(num<=0)
					System.out.println("Tiene que ser un número positivo");
				
			}while(num<=0);
			
			numeros[i]=num;
		}
		
		System.out.println("Vamos a mostrar los cuadrados de los números: ");
		System.out.println(" ");
		
		for(int i=0;i<numeros.length;i++) {
			//System.out.println("El cuadrado de: "+numeros[i]+" es: "+numeros[i]*numeros[i]);
			System.out.println("El cuadrado de: "+numeros[i]+" es: "+Math.pow(numeros[i], 2));
		}
	}

}
