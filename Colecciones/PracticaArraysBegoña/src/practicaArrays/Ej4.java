package practicaArrays;

/**
 * Lee el nombre de 5 personas, y las ordena.
 * Lee hasta anotar fin el nombre de una persona y las ventas realizadas y las va actualizando
 * en el array de ventas.
 * Al terminar el programa me muestra las ventas de cada una de las personas.
 */
import java.util.Arrays;
import java.util.Scanner;

public class Ej4 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String personas[] = new String[5];
		String persona;
		int ventas[] = new int[5];
		int pos, v;

		Scanner sc = new Scanner(System.in);

		for (int i = 0; i < personas.length; i++) {
			System.out.println("Introduce nombre:");
			personas[i] = sc.nextLine().toUpperCase();
			// personas[i]=personas[i].toUpperCase();
		}

		Arrays.sort(personas);

		for (int i = 0; i < personas.length; i++) {
			System.out.println(personas[i]);
		}

		do {
			System.out.println("Anota persona, fin para salir:");
			persona = sc.nextLine().toUpperCase();
			if (!persona.equalsIgnoreCase("fin")) {
				pos = Arrays.binarySearch(personas, persona);
				if (pos >= 0) {
					System.out.println("Encontrada en posición:" + pos);
					System.out.println("Introduce ventas:");
					v = sc.nextInt();
					// ventas[pos]=ventas[pos]+v;
					ventas[pos] += v;
					sc.nextLine(); //Limpio buffer
				}
				else {
					System.out.println("No existe ese vendedor");
				}
			}

		} while (!persona.equalsIgnoreCase("fin"));
		
		for(int i=0; i<personas.length; i++)
			System.out.println("El vendedor:"+personas[i]+" ha vendido "+ventas[i]+" unidades");

	}

}
