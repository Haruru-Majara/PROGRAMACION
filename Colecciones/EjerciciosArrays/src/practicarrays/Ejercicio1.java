package practicarrays;

import java.util.Random;

/**
 * Leed 10 números en un array. Una vez leídos todos recorred el array
 * y mostrad los que son pares, recorredlo de nuevo para mostrar los impares.
 * */

public class Ejercicio1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Random r= new Random();
		
		int numeros[]=new int [10];
		
		//Aqui hacemos un bucle que se recorra el array y por cada casilla metemos un numero
		//con random
		
		for(int i=0;i<numeros.length;i++) {
			numeros[i]=r.nextInt(10)+1;
			System.out.println(numeros[i]);
		}
		System.out.println(" ");
		//Aqui recorremos el array para enseñar los pares
		System.out.println("Numeros pares: ");
		
		for(int i=0;i<numeros.length;i++) {
			if(numeros[i]%2==0)
				System.out.println(numeros[i]);
		}
		
		//Aqui recorremos el array para enseñar los impares
		System.out.println(" ");
		System.out.println("Numeros impares: ");
		
		for(int i=0;i<numeros.length;i++) {
			if(numeros[i]%2!=0)
				System.out.println(numeros[i]);
		}
		
	}

}
