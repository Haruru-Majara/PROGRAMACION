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

public class Ejercicio9 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		Random r=new Random();
		int tam;
		
		String peliculas[]= {"El dorado","101 dalmatas","Los picapiedra","Hermanastras","Jumanji","Hercules","La sirenita","Krakens adolescentes","The amazing digital circus","La boticaria"};
		String peliElegida;
		
		int nRandom=r.nextInt(peliculas.length);
		int cont=6,letraEncontrada;
		char letra;
		
		System.out.println("-----JUEGO DEL AHORCADO-----");
		System.out.println(" ");
		System.out.println("Tienes 5 intentos para acertar la película elegida al azar.");
		peliElegida=buscar(peliculas,nRandom);
		char peliElegidaChar[]=peliElegida.toCharArray(); //Array de chars con el nombre de la peli
		tam=peliElegidaChar.length;
		
		for(int i=0;i<tam;i++) {
			if(i==0 || i==tam-1 || peliElegidaChar[i]==peliElegidaChar[0] || peliElegidaChar[i]==peliElegidaChar[tam-1]) {
					System.out.print(peliElegidaChar[i]+" ");
			}else
				if(peliElegidaChar[i]==' ')
					System.out.print("  ");
				else
					System.out.print("_ ");
		}
		
		System.out.println(" ");
		System.out.println(" ");
		
		while(cont!=0) {
			System.out.println("Anota una letra: ");
			letra=Character.toLowerCase(sc.nextLine().charAt(0));
		
			letraEncontrada=buscarLetra(peliElegidaChar,letra);
			
			if(letraEncontrada<0) {
				System.out.println("Ohhhh...La "+letra+" no está!");
				cont--;
				System.out.println("Intentos restantes: "+cont);
			}else {
				System.out.println("Yuju, la letra "+letra+" si está!!!");
			}
			System.out.println(" ");
		}
		
	}
	public static String buscar(String pelis[],int num) {
		for(int i=0;i<pelis.length;i++) {
			if(i==num)
				return pelis[i];
		}
		return "No encontrada";
	}
	
	public static int buscarLetra(char pelis[],char l) {
		for(int i=0;i<pelis.length;i++) {
			if(pelis[i]==l)
				return i;
		}
		return -1;
	}
	
}
