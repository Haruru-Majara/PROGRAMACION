package ejemplosarrays;

/**
 * Programa que lea los numeros que el usario quiera , pida otro más y compruebe cuantas
 * veces se repite este último entre los 10 introducidos.
 * */

import java.util.Random;
import java.util.Scanner;

public class ContarNumeroRepetidoArrays2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		Random r=new Random();
		
		int numeros[];
		
		int num,cont=0,tam=0;
		
		do {
		
			System.out.println("Cuantos números quieres introducir?");
			tam=sc.nextInt();
			
		}while(tam<=0);
		
		numeros=new int[tam]; // Creo el array con tantas celdas como desee el usuario
		
		do {
			System.out.println("Anota un número entre 1 y 20");
			num=sc.nextInt();
			
			if(num<1 || num>20)
				System.out.println("Número incorrecto.");
		}while(num<1 || num>20);
		
		for(int i=0;i<numeros.length;i++) {
			numeros[i]=r.nextInt(20)+1;
			System.out.println("Número "+i+": "+numeros[i]);
			if(numeros[i]==num)
				cont++;
		}
		System.out.println(" ");
		System.out.println("El número "+num+" se ha repetido "+cont+" veces.");
	}

}
