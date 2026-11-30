package ejercicios;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Scanner;

/**
 * Haced una función que lea una fecha en formato dd/mm/aa mientras sea
 * incorrecta.
 * */

public class Ejercicio2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		
		String fecha;
		
		System.out.println("Anota la fecha con este patron (dd/mm/aaaa): ");
		fecha=sc.nextLine();
		
		
	}
	public static boolean validarFecha(String fecha) {
		LocalDate hoy=LocalDate.now();
		DateTimeFormatter patron=DateTimeFormatter.ofPattern("dd/MM/yyyy")
	}
}
