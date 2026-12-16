package practicarrays;

import java.util.Arrays;
import java.util.Locale;
import java.util.Random;
import java.util.Scanner;

/**
 * Tenemos dos arrays de tamaño 10.
 * 
 * Leemos 10 temperaturas, por cada una de ellas, si es negativa la introducimos
 * en un array y si no en el otro. (4 ptos)
 * 
 * Ordenar ambos arrays. (2 ptos)
 * 
 * Me anotan una temperatura y tengo que decir si está en uno de los dos arrays
 * mediante una función. (4 ptos)
 */

public class EjercicioExamenTemperaturas {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		Random r = new Random();
		sc.useLocale(Locale.ENGLISH);

		double positivas[] = new double[10];
		double negativas[] = new double[10];

		int posN = 0, posP = 0,posTempB=0;
		double temp,tempB;

		for (int i = 0; i < 10; i++) {
			System.out.println("Anota una temperatura: ");
			temp = r.nextDouble(20) - 10; // //10 grados a -10 (no necesitas 21 porq es double)
			temp = Math.round(temp * 10.0) / 10.0; // para que nos de 2 decimales solo

			if (temp > 0) {
				positivas[posP] = temp;
				System.out.println(temp);
				posP++;
			} else {
				negativas[posN] = temp;
				System.out.println(temp);
				posN++;
			}
			//System.out.println(i);
		}
		
		//Ordenamos las temperaturas que nos han dado y las enseñamos
		
		Arrays.sort(positivas,0,posP); //Ordenarlo como si fuera un substring
		Arrays.sort(negativas);
		
		System.out.println(" ");
		System.out.println("Positivas: ");
		for (int i = 0; i < positivas.length; i++) {
			System.out.print(positivas[i] + " | ");
		}
		System.out.println(" ");
		System.out.println(" ");

		System.out.println("Negativas: ");
		for (int i = 0; i < negativas.length; i++) {
			System.out.print(negativas[i] + " | ");
		}
		
		System.out.println(" ");
		System.out.println(" ");
		System.out.println("Anota una temperatura que quieras buscar: ");
		tempB=sc.nextDouble();
		
		posTempB=buscar(positivas,negativas,tempB);
		
		if(tempB>=0) {
			if(posTempB>=0)
				System.out.println("La temperatura ha sido encontrada en la posición "+posTempB+" de temperaturas positivas");
			else
				System.out.println("La temperatura no se encontró.");
		}else {
			if(posTempB>=0)
				System.out.println("La temperatura ha sido encontrada en la posición "+posTempB+" de temperaturas negativas");
			else
				System.out.println("La temperatura no se encontró.");
		}
	}
	public static int buscar(double p[],double n[], double temp) {
		if(temp<0) {
			for(int i=0;i<n.length;i++) {
				if(n[i]==temp)
					return i;
			}
			return -1;
		}else {
			for(int i=0;i<p.length;i++) {
				if(p[i]==temp)
					return i;
			}
			return -1;
		}
	}
}
