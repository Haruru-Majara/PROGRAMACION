package practica1;

import java.util.InputMismatchException;
import java.util.Scanner;

public class Ejercicio3b {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		
		int numero=0,media=0,cont=0;
		boolean correcto=false;
		
		do {
			do {
				try {
					System.out.println("Anota número: ");
					numero=sc.nextInt();
					correcto=true;
				}catch(InputMismatchException e) {
					sc.nextLine();
					System.out.println("Formato leido incorrecto");
				}
			}while(!correcto);
			
			if(numero!=0) {
				media+=numero;
				cont++;
			}
			
		}while(numero!=0);
		try {
			media=media/cont;
			System.out.println("La media es: "+media);
		}catch(ArithmeticException e) {
			System.out.println("No has introducido ningún número");
		}
	}

}
