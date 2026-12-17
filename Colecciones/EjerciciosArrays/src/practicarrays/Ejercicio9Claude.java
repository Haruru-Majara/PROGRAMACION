package practicarrays;

import java.util.Random;
import java.util.Scanner;

/**
 * Implementad el juego del ahorcado. Llevad un array con el nombre de 10 películas.
 * 
 * Cuando empieza el juego elegir una al azar.
 * 
 * Mostrar al usuario el primer y último carácter de dicha película y todas las apariciones 
 * de estas letras en la película.
 * 
 * El usuario va diciendo letras una a una y éstas se van mostrando en la película. 
 * 
 * Si falla 5 letras pierde y termina el juego. Si adivina antes la película gana 3 puntos y 
 * tiene que adivinar el nombre de otra película. Se muestra al final el total de puntos
 * obtenidos.
 * */

public class Ejercicio9Claude {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		Random r = new Random();

		String peliculas[] = { "El dorado", "101 dalmatas", "Los picapiedra", "Hermanastras", "Jumanji",
				"Hercules", "La sirenita", "Krakens adolescentes", "The amazing digital circus", "La boticaria" };

		int puntos = 0;
		boolean perdido = false;

		System.out.println("-----JUEGO DEL AHORCADO-----");
		System.out.println(" ");

		// Se juegan películas hasta que el jugador pierda una
		while (!perdido) {

			// Elegimos una película al azar y la pasamos a minúsculas
			String peliElegida = peliculas[r.nextInt(peliculas.length)].toLowerCase();
			char peli[] = peliElegida.toCharArray(); // la película de verdad
			char oculta[] = new char[peli.length];   // lo que ve el jugador
			int tam = peli.length;
			int intentos = 5;

			// Al principio todo son huecos, menos los espacios
			for (int i = 0; i < tam; i++) {
				if (peli[i] == ' ')
					oculta[i] = ' ';
				else
					oculta[i] = '_';
			}

			// Destapamos la primera y la última letra con todas sus apariciones
			destapar(peli, oculta, peli[0]);
			destapar(peli, oculta, peli[tam - 1]);

			System.out.println("Nueva película. Tienes " + intentos + " intentos.");
			System.out.println(" ");

			// Se pide letras mientras queden intentos y huecos por descubrir
			while (intentos > 0 && quedanHuecos(oculta)) {
				mostrar(oculta);
				System.out.println("Anota una letra: ");
				String entrada = sc.nextLine();

				if (entrada.isEmpty()) // si pulsa Enter sin escribir, se vuelve a pedir
					continue;

				char letra = Character.toLowerCase(entrada.charAt(0));

				if (destapar(peli, oculta, letra)) {
					System.out.println("Yuju, la letra " + letra + " sí está!!!");
				} else {
					intentos--;
					System.out.println("Ohhhh... La " + letra + " no está!");
					System.out.println("Intentos restantes: " + intentos);
				}
				System.out.println(" ");
			}

			// Ha salido del bucle: o ha ganado o se ha quedado sin intentos
			if (quedanHuecos(oculta)) {
				perdido = true;
				System.out.println("¡Has perdido! La película era: " + peliElegida);
			} else {
				mostrar(oculta);
				puntos += 3;
				System.out.println("¡Has acertado! +3 puntos. Llevas " + puntos + " puntos.");
				System.out.println(" ");
			}
		}

		System.out.println(" ");
		System.out.println("Puntos totales: " + puntos);
	}

	// Destapa todas las apariciones de la letra. Devuelve true si había alguna
	public static boolean destapar(char peli[], char oculta[], char letra) {
		boolean encontrada = false;
		for (int i = 0; i < peli.length; i++) {
			if (peli[i] == letra) {
				oculta[i] = letra;
				encontrada = true;
			}
		}
		return encontrada;
	}

	// Devuelve true si todavía queda algún hueco '_' sin descubrir
	public static boolean quedanHuecos(char oculta[]) {
		for (int i = 0; i < oculta.length; i++) {
			if (oculta[i] == '_')
				return true;
		}
		return false;
	}

	// Muestra la película tal como la ve el jugador
	public static void mostrar(char oculta[]) {
		for (int i = 0; i < oculta.length; i++) {
			System.out.print(oculta[i] + " ");
		}
		System.out.println(" ");
	}
}