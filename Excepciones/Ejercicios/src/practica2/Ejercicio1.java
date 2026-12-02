package practica2;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.time.temporal.ChronoUnit;
import java.util.Scanner;

/**
 * Lee dos fechas de teclado en formato dd/mm/aa, de manera que la primera sea
 * menor que la segunda. Controla con excepciones que la fecha sea correcta.
 * Haz una función que reciba las dos fechas y si son del mismo mes retorna los días que
 * hay entre ambas, si no retorna los meses que hay entre ambas.
 * */

public class Ejercicio1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		
		String fecha1,fecha2;
		LocalDate fecha1N,fecha2N;
		long tiempo;
		
		do {
			System.out.println("Anota la primera fecha (dd/mm/aa): ");
			fecha1=sc.nextLine();
			
			fecha1N=validarFecha(fecha1);
			
			if(fecha1N==null)
				System.out.println("Fecha incorrecta");
			else
				do {
					System.out.println("Anota la segunda fecha (dd/mm/aa): ");
					fecha2=sc.nextLine();
					
					fecha2N=validarFecha(fecha2);
					
					if(fecha2N==null)
						System.out.println("Fecha incorrecta");
					else
						if(fecha2N.isBefore(fecha1N))
							System.out.println("La segunda fecha no puede ser anterior a la primera.");
						else {
							System.out.println(" ");
							System.out.println("Tenemos las dos fechas, calculando tiempo entre las dos...");
							tiempoEntreFechas(fecha1N,fecha2N);
						}
				}while(fecha2N==null || fecha2N.isBefore(fecha1N));
			
		}while(fecha1N==null);
		
		
	}
	
	public static void tiempoEntreFechas(LocalDate f1,LocalDate f2) {
		long dias,meses;
		int mes=f1.getMonthValue();
		
		if(mes==f2.getMonthValue()) {
			 dias=ChronoUnit.DAYS.between(f1, f2);
			 System.out.println("Han pasado: "+dias+" dias");
		}
		else {
			if(mes!=f2.getMonthValue()) {
				meses=ChronoUnit.MONTHS.between(f1, f2);
				System.out.println("Han pasado: "+meses+" meses.");
			}
		}
			
	}
	
	public static LocalDate validarFecha(String fecha) {
		DateTimeFormatter patron=DateTimeFormatter.ofPattern("dd/MM/yy");
		
		try {
			LocalDate fechaDada=LocalDate.parse(fecha,patron);
			
			return fechaDada;
		}catch(DateTimeParseException e) {
			return null;
		}
	}
}


