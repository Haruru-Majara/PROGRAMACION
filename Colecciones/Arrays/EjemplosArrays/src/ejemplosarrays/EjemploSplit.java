package ejemplosarrays;

import java.util.Arrays;

public class EjemploSplit {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		String cadena="lunes,martes,miércoles,jueves,viernes,sabado";
		String [] resultado=cadena.split(",");
		for(int i=0; i<resultado.length;i++)
		System.out.println(resultado[i]);
		
		System.out.println(" ");
		
		//LOS CARACTERES MAS RAROS NECESITAN UN CARACTER ESPECIAL DE AYUDA
		String cadena1="lunes$martes$miércoles$jueves$viernes$sabado";
		String [] resultado1=cadena1.split("\\$"); //tambien sirve para .
		for(int i=0; i<resultado1.length;i++)
		System.out.println(resultado1[i]);
		
		System.out.println(" ");
		
		//LOS BLANCOS SOLO NECESITAN UN ESPACIO EN BLANCO
		String cadena2="lunes martes miércoles jueves viernes sabado";
		String [] resultado2=cadena2.split(" ");
		for(int i=0; i<resultado2.length;i++)
		System.out.println(resultado2[i]);
		
		System.out.println(" ");
		
		//Y UN MIX DE SEPARADORES?
		String cadena3="lunes.martes,miércoles,jueves.viernes;sabado";
		String [] resultado3=cadena3.split("[.,;]");
		for(int i=0; i<resultado3.length;i++)
		System.out.println(resultado3[i]);
		
		//EJEMPLO YA CON NUMEROS
		String cadena4="1.73$3.14$0.12$2.7";
		String [] resultado4=cadena4.split("\\$");
		
		double cadena4N[];
		
		for(int i=0; i<resultado4.length;i++) {
			cadena4N[i]=Double.parseDouble(resultado4[i]);
			System.out.println(resultado4[i]);
		}
		
		//Arrays.sort(cadena4N);
	}

}
