package practicaArrays;

import java.util.Scanner;

public class Ej2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int numeros[]=new int[5];
		
		
		Scanner sc=new Scanner(System.in);
		
		for(int i=0; i<numeros.length; ) {
			System.out.println("Introduce número:");
			numeros[i]=sc.nextInt();
			if (numeros[i]<0) {
				System.out.println("El número tiene que ser positivo");			
			}
			else
				i++;
		}
		
		System.out.println("Los cuadrados de los números leidos son:");
		for(int i=0; i<numeros.length;i++)
			//System.out.println(numeros[i]*numeros[i]);
			System.out.println(Math.pow(numeros[i], 2));

	}

}
