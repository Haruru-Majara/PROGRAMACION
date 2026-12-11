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
		int pos;
		
		
		//En estos dos bucles lo que se quiere es con un random que es del 0-9 que saquen 5 numeros 
		 
		for (int i = 0; i < numeros1.length; i++) {
			do {
				/*
				System.out.println("Anota número positivo: ");
				numeros1[i] = sc.nextInt();
				*/
				numeros1[i]=r.nextInt(10);
				if(numeros1[i] < 0) 
					System.out.println("El número tiene que ser positivo");
				
			} while (numeros1[i]<0);
			
		}
		
		for (int i = 0; i < numeros2.length; i++) {
			do {
				/*
				System.out.println("Anota número positivo: ");
				numeros2[i] = sc.nextInt();
				*/
				numeros2[i]=r.nextInt(10);
				if(numeros2[i] < 0) 
					System.out.println("El número tiene que ser positivo");
				
			} while (numeros2[i]<0);
			
		}
		
		System.out.println(" ");
		System.out.println("----NUMEROS ARRAY 1----");
		for(int i=0;i<numeros1.length;i++) {
			System.out.print(numeros1[i]+" ");
		}
		
		System.out.println(" ");
		System.out.println("----NUMEROS ARRAY 2----");
		for(int i=0;i<numeros2.length;i++) {
			System.out.print(numeros2[i]+" ");
		}
		
		System.out.println(" ");
		System.out.println(" ");
		System.out.println("Los números que se repiten son: ");
		
		for(int i=0;i<numeros1.length;i++) {
			pos=buscar(numeros2,numeros1[i]);
			if(pos!=-1)
				System.out.println(numeros1[i]);
		}
		
		System.out.println(" ");
		System.out.println("Los números que no solo estan en el primer array son: ");
		
		for(int i=0;i<numeros1.length;i++) {
			pos=buscar(numeros2,numeros1[i]);
			if(pos==-1)
				System.out.println(numeros1[i]);
		}
	
		
	}
	public static int buscar(int numeros2[],int num) {
		for(int i=0;i<numeros2.length;i++) {
				if(numeros2[i]==num)
					return i;
		}
		return -1;
	}
}
