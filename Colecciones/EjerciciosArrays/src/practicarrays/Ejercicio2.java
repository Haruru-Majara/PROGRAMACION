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
		
		/**
		 * Pues eso es: Math.pow sirve para las potencias, como te explicaba arriba.
		 * 
		 * Algunos usos típicos en ejercicios de clase:
		 * 
		 * Elevar al cuadrado, por ejemplo el área de un cuadrado: Math.pow(lado, 2)
		 * Elevar al cubo, por ejemplo el volumen de un cubo: Math.pow(lado, 3)
		 * Fórmulas con potencias, como el área de un círculo: Math.PI * Math.pow(radio, 2)
		 * */
	}

}
