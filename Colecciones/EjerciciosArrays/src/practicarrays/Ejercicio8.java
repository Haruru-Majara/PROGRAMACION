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
		int num,numP;
		
		for(int i=0;i<numeros.length;i++) {
			num=r.nextInt(10);
			numeros[num]+=1;
			numP=numeros[i];
			if(ne)
		}
		
		System.out.println("Esta ha sido la frecuencia con la que los numeros han salido: ");

		for (int j = 0; j < numeros.length; j++) {
			System.out.println("Número " + i + ": " + numeros[i] + " veces");
		}
		
		System.out.println(" ");

		
		System.out.println(" ");
		//System.out.println("El número que más se repite es: "+numP);
	}

}
