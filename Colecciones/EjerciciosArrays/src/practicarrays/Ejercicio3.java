package practicarrays;

import java.util.Random;
import java.util.Scanner;

/**
 * El usuario dice cuántos números va a leer, a continuación leemos la cantidad de
 * números indicada y los guardamos en un array. Decid cuántas veces se repite el
 * último número.
 * */

public class Ejercicio3 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		
		int tam,numero,cont=0,ultimo=0;
		int numeros[];
		
		do {
			System.out.println("Anota cuantos numeros vas a querer leer: ");
			tam=sc.nextInt();
			
			if(tam<=0)
				System.out.println("Tiene que ser número positivo");
				
		}while(tam<=0);
		
		numeros=new int[tam];
		
		for(int i=0;i<numeros.length;i++) {
			System.out.println("Anota numero: ");
			numero=sc.nextInt();
			numeros[i]=numero;
			if(numeros.length==tam)
				ultimo=numeros[i];
		}
		
		//En lugar de poner el if dentro del for puedes hacer esto:
		
		/*
		 * for (int i=0;i<tam;i++{
		 * 		if(numeros[i]==numeros[tam-1])
		 * 			cont++;
		 * }
		 */
		
		for(int i=0;i<numeros.length;i++) {
			if(ultimo==numeros[i])
				cont++;
		}
		
		System.out.println("El número "+ultimo+" se ha repetido "+cont+" veces.");
	}

}
