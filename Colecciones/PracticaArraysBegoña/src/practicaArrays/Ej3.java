package practicaArrays;

import java.util.Scanner;

public class Ej3 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int tam,cont=0;
		int numeros[];

		Scanner sc = new Scanner(System.in);

		do {
			System.out.println("Introduce cuántos números quieres leer:");
			tam = sc.nextInt();
			if (tam <= 0)
				System.out.println("La cantidad tiene que ser positiva");
		} while (tam <= 0);
		
		numeros=new int[tam];
		
		for (int i=0; i<tam; i++) {
			System.out.println("Anota número:");
			numeros[i]=sc.nextInt();
		}
		
		for(int i=0; i<tam; i++) {
			if (numeros[i]==numeros[tam-1])
				cont++;
		}
		
		System.out.println("El número "+ numeros[tam-1]+ " aparece "+cont+" veces en el array");

	}

}
