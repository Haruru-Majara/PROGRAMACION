package practica1;

import java.util.InputMismatchException;
import java.util.Locale;
import java.util.Scanner;

/**
 * Programa que lee números de teclado hasta anotar un 0 y calcula su media.
 * Usa excepciones para que si el usuario se equivoca al introducir un número se
 * muestre un error y se vuelva a pedir, también usa una excepción para controlar
 * la división por cero.
 * */

public class Ejercicio3 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		sc.useLocale(Locale.ENGLISH);
		
		int num=0,acum=0,cont=0,media;
	
		do {
			try {
				System.out.println("Anota un número: ");
				num=sc.nextInt();
				if(num==0)
					break;
				acum=acum+num;
				cont++;
				
			}catch(InputMismatchException e) {
				sc.nextLine();
				System.out.println("Se esperaba un número");
			}
		}while(num!=0);
		try {
			System.out.println("La media es igual a: "+acum/cont);
		}catch(ArithmeticException e) {
			System.out.println("No se puede dividir entre 0!");
		}
	}

}
