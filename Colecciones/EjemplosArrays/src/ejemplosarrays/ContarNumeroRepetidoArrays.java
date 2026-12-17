package ejemplosarrays;

/**
 * Programa que lea 10 números por teclado , pida otro más y compruebe cuantas
 * veces se repite este último entre los 10 introducidos.
 * */

import java.util.Random;
import java.util.Scanner;

public class ContarNumeroRepetidoArrays {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		Random r=new Random();
		
		int numeros[]=new int[10];
		int num,cont=0;
		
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
