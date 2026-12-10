package practicarrays;

import java.lang.reflect.Array;
import java.util.Arrays;
import java.util.Scanner;

/**
 * Leed de teclado 2 arrays de 5 números. Decid:
 * 
 * a. Qué números están en los dos arrays.
 * 
 * b. Qué números aparecen sólo en el primer array.
 * */

public class Ejercicio7 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		
		int numeros1[]=new int[5];
		int numeros2[]=new int[5];
		
		System.out.println("ARRAY 1:");
		for (int i = 0; i < numeros1.length; i++) {
			do {
				System.out.println("Anota número positivo: ");
				numeros1[i] = sc.nextInt();

				if (numeros1[i] == 0 ) {
					System.out.println("El número tiene que ser positivo");
					i--;
				}else 
					if(numeros1[i] < 0) 
						System.out.println("El número tiene que ser positivo");
				
			} while (numeros1[i]<0);
			
		}
		
		System.out.println("ARRAY 2:");
		for (int i = 0; i < numeros2.length; i++) {
			do {
				System.out.println("Anota número positivo: ");
				numeros2[i] = sc.nextInt();

				if (numeros2[i] == 0 ) {
					System.out.println("El número tiene que ser positivo");
					i--;
				}else 
					if(numeros2[i] < 0) 
						System.out.println("El número tiene que ser positivo");
				
			} while (numeros2[i]<0);
			
		}
		Arrays.sort(numeros1);
		Arrays.sort(numeros2);
		
		System.out.println(" ");
		System.out.println("----NUMEROS 1 ARRAY ORDENADOS----");
		for(int i=0;i<numeros1.length;i++) {
			System.out.print(numeros1[i]+" ");
		}
		
		System.out.println(" ");
		System.out.println("----NUMEROS 2 ARRAY ORDENADOS----");
		for(int i=0;i<numeros2.length;i++) {
			System.out.print(numeros2[i]+" ");
		}
		
		
	}

}
