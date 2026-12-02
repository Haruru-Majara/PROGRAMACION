package practica1;

import java.time.LocalDate;
import java.time.Period;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.time.format.ResolverStyle;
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
		boolean fechaCorrecta;
		
		do {
			System.out.println("Anota la fecha con este patron (dd/mm/aa): ");
			fecha=sc.nextLine();
			
			fechaCorrecta=validarFecha(fecha);
			if(fechaCorrecta)
				System.out.println("Fecha correcta");
			else
				System.out.println("Fecha incorrecta");
		}while(!fechaCorrecta);
		
	}
	public static boolean validarFecha(String fecha) {
		LocalDate hoy=LocalDate.now();
		DateTimeFormatter patron=DateTimeFormatter.ofPattern("dd/MM/yy").withResolverStyle(ResolverStyle.STRICT);
		
		try {
			LocalDate fechaDada=LocalDate.parse(fecha,patron);
			
			return true;
		}catch(DateTimeParseException e) {
			return false;
		}
	}
}   
