package practicarrays;

import java.util.Arrays;
import java.util.Scanner;

/**
 * Lee el nombre de 5 personas y las ordena. Lee hasta anotar fin el nombre de
 * una personas y las ventas realizadas y las va actualizando en el array de
 * ventas. Al terminar el programa me muestra las ventas de cada una de las
 * personas.
 */

public class Ejercicio4Y5 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);

		String personas[] = new String[5]; // Se crea pero tenemos null
		int ventas[] = new int[5]; // Inicialmente todo a 0
		int pos = 0, numVentas;
		String persona;

		for (int i = 0; i < personas.length; i++) {
			System.out.println("Anota nombre: ");
			personas[i] = sc.nextLine().toUpperCase();
		}

		Arrays.sort(personas);

		for (int i = 0; i < personas.length; i++) {
			System.out.println(personas[i]);

		}

		do {
			System.out.println("Anota persona, fin para salir: ");
			persona = sc.nextLine().toUpperCase();

			if (!persona.equalsIgnoreCase("fin")) {
				pos = Arrays.binarySearch(personas, persona);
				if (pos >= 0) {
					System.out.println("Encontrada en posicion: " + pos);
					System.out.println("Anota ventas: ");
					numVentas = sc.nextInt();
					ventas[pos] = ventas[pos] + numVentas;
					// ventas[pos]+=v;
					sc.nextLine(); // Limpio buffer
				} else
					System.out.println("No existe ese vendedor");
			}

		} while (!persona.equalsIgnoreCase("fin"));

		for (int j = 0; j < personas.length; j++) {
			System.out.println(personas[j] + " tiene " + ventas[j] + " ventas");
		}

	}

}
