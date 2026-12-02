package practica2;

import java.util.Scanner;

/**
 * Lee dos cadenas. Haz una función que devuelva el número de veces que la primera
 * está incluida en la segunda. Devuelve una excepción propia si cualquiera de las dos
 * está vacía.
 * */

public class Ejercicio2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		
		String cad1,cad2;
		int cont=0;
		
		System.out.println("Anota primera cadena: ");
		cad1=sc.nextLine();
		System.out.println("Anota segunda cadena: ");
		cad2=sc.nextLine();
		
		try {
			cont=contenida(cad1,cad2);
			System.out.println("Está contenida "+cont+" veces");
		}catch(StringVacioException e) {
			System.out.println(e.getMessage());
		}
		
	}
	
	public static int contenida(String s1,String s2) throws StringVacioException {
		int cont=0,pos=0;
		if(s1.length()==0 || s2.length()==0)
			throw new StringVacioException("Al menos una cadena está vacía");
		
		//Codigo para buscar una cadena dentro de otra
		
		while(pos!=-1) {
			s1.indexOf(s2,pos);
			s1=s1.substring(pos-s2.length(),s1.length());
			cont++;
		}
		
		return cont;
 }
	
}
