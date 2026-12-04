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
		
		int cuantos,numero,cont=0,ultimo=0;
		int numeros[];
		
		do {
			System.out.println("Anota cuantos numeros vas a querer meter en el array: ");
			cuantos=sc.nextInt();
			
			if(cuantos<=0)
				System.out.println("Tiene que ser número positivo");
				
		}while(cuantos<=0);
		
		numeros=new int[cuantos];
		
		for(int i=0;i<numeros.length;i++) {
			System.out.println("Anota numero: ");
			numero=sc.nextInt();
			numeros[i]=numero;
			if(numeros.length==cuantos)
				ultimo=numeros[i];
		}
		
		for(int i=0;i<numeros.length;i++) {
			if(ultimo==numeros[i])
				cont++;
			
		}
		
		System.out.println("El número "+ultimo+" se ha repetido "+cont+" veces.");
	}

}
