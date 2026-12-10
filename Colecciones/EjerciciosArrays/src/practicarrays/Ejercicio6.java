package practicarrays;

import java.util.Scanner;

//REPASAAAAAAAAARLOOOOOOOOOOOOOOOOOOO

/**
 * EJERCICIO ARRAY DE FRECUENCIAS
 * 
 * Leed números de teclado del 0 al 9 hasta que lo desee el usuario. Mostrad al
 * finalizar cuántos números se han leído de cada uno. Usad un array de
 * frecuencias.
 */

public class Ejercicio6 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);

		int frecuencia[] = new int[10];
		int numero=0;

		for (int i = 0; i < frecuencia.length; i++) {
			// System.out.println(i);
			do {
				System.out.println("Di un número entre 0 y 9, -1 para salir: ");
				numero = sc.nextInt();

				if (numero == -1)
					break;
				else 
					if(numero < -1 || numero > 9)
						System.out.println("El número tiene que ser positivo y menor que 10");
					else
						frecuencia[numero] += 1;
				
			} while (numero < 0 || numero > 9);
		}

		System.out.println("Esta ha sido la frecuencia con la que los numeros han salido: ");

		for (int i = 0; i < frecuencia.length; i++) {
			System.out.println("Número " + i + ": " + frecuencia[i] + " veces");
		}
		
		/*
		while(numero!=-1){
			do{
				System.out.println("Anota número: ");
				numero=sc.nextInt();
			
			if(numero<-1 || numero>9)
				System.out.println("Número leido incorrecto");
			
			}while(numero< -1 || numero>9);
			if(numero!=-1)
				frecuencia[numero]++;
		}
		*/
	}

}
