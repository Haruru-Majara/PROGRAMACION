package practica2;

import java.time.DateTimeException;
import java.time.LocalDate;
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
		Scanner sc=new Scanner(System.in);
		
		int dia, mes, año;
		LocalDate fechaRandom=null;
		boolean correcta = false;

		do {
			dia = r.nextInt(1, 32);
			mes = r.nextInt(1, 13);
			año = r.nextInt(0, 50) + 2000;
			try {
				fechaRandom = LocalDate.of(año, mes, dia);
				correcta=true;
			} catch (DateTimeException e) {
				System.out.println("Fecha incorrecta");
			}
		} while (!correcta);
		System.out.println("La fecha generada es: "+fechaRandom);
		//Falta codigo para que el usuario adivine la fecha
	}

}
