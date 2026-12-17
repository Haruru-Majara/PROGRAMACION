package practicaArrays;

import java.util.Scanner;

public class Ej6 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int numeros[] = new int[10];
		int n = 0;

		Scanner sc = new Scanner(System.in);

		while (n != -1) {
			do {
				System.out.println("Anota número del 0 al 9, -1 para salir:");
				n = sc.nextInt();
				if (n < -1 || n > 9)
					System.out.println("Número leido incorrecto");
			} while (n < -1 || n > 9);
			if (n!=-1) {
				numeros[n]++;
			}

		}
		
		System.out.println("Se han anotado los siguientes números:");
		
		for(int i=0;i<numeros.length;i++) {
			if (numeros[i]>0)
				System.out.println("El número "+i+" "+numeros[i]+" veces");
		}

	}

}
