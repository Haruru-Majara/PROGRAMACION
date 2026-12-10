package practicarrays;

import java.lang.reflect.Array;
import java.util.Arrays;
import java.util.Random;
import java.util.Scanner;

/**
 * Leed de teclado 2 arrays de 5 números. Decid:
 * 
 * a. Qué números están en los dos arrays.
 * 
 * b. Qué números aparecen sólo en el primer array.
 * */

public class Ejercicio7Random {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		Random r=new Random();
		
		int numeros1[]=new int[5];
		int numeros2[]=new int[5];
		int cont=0,cont2=0,tamArrayDif=0;
		
		System.out.println("ARRAY 1:");
		for (int i = 0; i < numeros1.length; i++) {
			do {
				/*
				System.out.println("Anota número positivo: ");
				numeros1[i] = sc.nextInt();
				*/
				numeros1[i]=r.nextInt(10);
				System.out.println(numeros1[i]);
				if(numeros1[i] < 0) 
					System.out.println("El número tiene que ser positivo");
				
			} while (numeros1[i]<0);
			
		}
		
		System.out.println("ARRAY 2:");
		for (int i = 0; i < numeros2.length; i++) {
			do {
				/*
				System.out.println("Anota número positivo: ");
				numeros2[i] = sc.nextInt();
				*/
				numeros2[i]=r.nextInt(10);
				System.out.println(numeros2[i]);
				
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
		
		for(int i=0;i<numeros1.length;i++) {
			if( i==numeros1.length-1 || numeros1[i]!=numeros1[i+1] )
				for(int j=0;j<numeros2.length;j++) {
					if(numeros1[i]==numeros2[j]) {
						cont++;
						break;
					}
				}
		}
		
		int iguales[]=new int[cont];
		
		cont=0;
		for(int i=0;i<numeros1.length;i++) {
			if( i==numeros1.length-1 || numeros1[i]!=numeros1[i+1] )
				for(int j=0;j<numeros2.length;j++) {
					if(numeros1[i]==numeros2[j]){
						iguales[cont]=numeros1[i];
						cont++;
						break;
					}
				}
		}
		
		System.out.println(" ");
		System.out.println("Los números que se repiten en ambos arrays son: ");
		
		for(int i=0;i<iguales.length;i++) {
			System.out.println(iguales[i]);
		}
		
		for(int i=0;i<numeros1.length;i++) {
			if( i==numeros1.length-1 || numeros1[i]!=numeros1[i+1] )
				for(int j=0;j<numeros2.length;j++) {
					if(numeros1[i]==numeros2[j]) {
						cont++;
					}
				}
		}
		
		for(int i=0;i<numeros1.length;i++) {
			cont2=0;
			for(int j=0;j<numeros2.length;j++) {
				if(numeros1[i]==numeros2[j])
					cont2++;
			}
			if(cont2==0)
				tamArrayDif+=1;
		}
		
		int diferentes[]=new int[tamArrayDif];
		
		
		tamArrayDif=0;
		for(int i=0;i<numeros1.length;i++) {
			cont2=0;
			for(int j=0;j<numeros2.length;j++) {
				if(numeros1[i]==numeros2[j]){
					cont2++;
				}
				if(cont2==0) {
					diferentes[tamArrayDif]=numeros1[i];
					tamArrayDif++;
				}
			}
		}
		
		System.out.println(" ");
		System.out.println("Los números que solo salen en el array 1 son: ");
		
		for(int i=0;i<diferentes.length;i++) {
			System.out.println(diferentes[i]);
		}
	}

}
