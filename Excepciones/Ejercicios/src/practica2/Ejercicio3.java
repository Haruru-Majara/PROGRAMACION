package practica2;

import java.time.DateTimeException;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.ResolverStyle;
import java.util.Random;
import java.util.Scanner;

/**
 * 3. Haz un juego interactivo donde el ordenador genera una fecha secreta y el
 * usuario trata de averiguarla. El usuario va haciendo preguntas en las que
 * indica una fecha y el ordenador responde si la fecha secreta es mayor o menor
 * que la introducida. El juego termina cuando se averigua la fecha. Los casos
 * en los que el usuario no introduzca una fecha con un formato válido deben
 * manejarse con excepciones.
 */

public class Ejercicio3 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Random r = new Random();
		Scanner sc = new Scanner(System.in);

		int dia, mes, año;
		LocalDate fechaRandom = null, fechaUsuario = null;
		boolean correcta = false, correctaUsuario = false;

		do {
			dia = r.nextInt(1, 32);
			mes = r.nextInt(1, 13);
			año = r.nextInt(0, 50) + 2000;
			try {
				fechaRandom = LocalDate.of(año, mes, dia);
				correcta = true;
			} catch (DateTimeException e) {
				System.out.println("Fecha incorrecta");
			}
		} while (!correcta);
		System.out.println("La fecha generada es: "+fechaRandom);

		System.out.println("---JUGUEMOS A ADIVINAR LA FECHA---");
		System.out.println(" ");
		do {
			do {
				try {
					System.out.println("Anota una fecha: ");
					System.out.print("Dia: ");
					dia = sc.nextInt();
					System.out.print("Mes:");
					mes = sc.nextInt();
					System.out.print("Año: ");
					año = sc.nextInt();
					fechaUsuario = LocalDate.of(año, mes, dia);
					correctaUsuario = true;
				} catch (DateTimeException e) {
					System.out.println("Fecha incorrecta");
				}
			} while (!correctaUsuario);
			
			System.out.println("Tu fecha es: "+fechaUsuario);
			
			if(fechaUsuario.isAfter(fechaRandom))
				System.out.println("Tu fecha es posterior a la fecha secreta.");
			else
				if(fechaUsuario.isBefore(fechaRandom))
				System.out.println("Tu fehca es anterior a la fecha secreta");
				else
					System.out.println("SEEEEEEEHHHHH la fecha era "+fechaRandom);
		} while (!fechaUsuario.equals(fechaRandom));

	}

}
