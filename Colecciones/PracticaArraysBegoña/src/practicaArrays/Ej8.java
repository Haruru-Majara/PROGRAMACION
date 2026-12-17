package practicaArrays;

import java.util.Random;

public class Ej8 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String peliculas[]= {"Ulises","La bola negra","En nombre de otro","El buen patron"};
		char anotado[];
		int tam;
		
		Random r=new Random();
		
		char pelicula[]=peliculas[r.nextInt(peliculas.length)].toCharArray();
		tam=pelicula.length;
		for(int i=0;i<tam;i++)
			System.out.print(pelicula[i]);
		System.out.println();
		anotado=new char[tam];
		for (int i=0;i<tam;i++) {
			if (pelicula[i]!=' ')
				anotado[i]='_';
			else
				anotado[i]=' ';
		}
		anotado[0]=pelicula[0];
		anotado[tam-1]=pelicula[tam-1];
		mostrarPeli(anotado);
		

	}
	
	public static void mostrarPeli(char a[]) {
		for(int i=0;i<a.length;i++)
			System.out.print(a[i]+" ");
	}

}
