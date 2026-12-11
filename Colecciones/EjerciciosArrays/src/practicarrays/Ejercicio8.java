package practicarrays;

import java.util.Random;

/**
 * Dado un array de 10 números decid cual es el número que más se repite.
 * */

public class Ejercicio8 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Random r=new Random();
		
		int numeros[]=new int[10];
		int numP,cont=0;
		
		for(int i=0;i<numeros.length;i++) {
			numeros[i]=r.nextInt(10);
			System.out.print(numeros[i]+" ");
		}
		System.out.println(" ");
		System.out.println("El número que más se repite es: ");
		
		for(int i=0;i<numeros.length;i++) {
			cont=0;
			numP=buscar(numeros,numeros[i]);
			if(numP!=-1)
				cont++;
		}
		
	}
	public static int buscar(int numeros[],int num) {
		for(int i=0;i<numeros.length;i++) {
			if(num==numeros[i])
				return i;
		}
		return -1;
	}
}
