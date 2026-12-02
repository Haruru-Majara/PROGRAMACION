package practica1;

import java.util.InputMismatchException;
import java.util.Locale;
import java.util.Scanner;

/**
 * Haced una función que lee un double, controlando que no anoten letras
 * usando excepciones.
 * */

public class Ejercicio1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		sc.useLocale(Locale.ENGLISH);
		
		double num;
		
		System.out.println("Anota un número: ");
		num=sc.nextDouble();
		
		num=leerDouble(sc);
		
		System.out.println("Número leído: "+num);
	}
	public static double leerDouble(Scanner sc) {
		boolean correcto=false;
		double numero=0;
		
		while(!correcto) {
			try {
				numero=sc.nextDouble();
				correcto=true;
			}catch(InputMismatchException e) {
				sc.nextLine();
				System.out.println("Tienes que introducir un formato correcto");
			}
		}
		return numero;
	}
}
