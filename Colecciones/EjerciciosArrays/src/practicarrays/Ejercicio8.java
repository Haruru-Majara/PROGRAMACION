package practicarrays;

import java.util.Random;

/**
 * Dado un array de 10 números decid cual es el número que más se repite.
 * */

public class Ejercicio8 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Random r=new Random();
		
		int numeros[]=new int[10];
		int num,cont=0,contMax=0,numP=0;
		
		for(int i=0;i<numeros.length;i++) {
			num=r.nextInt(10); //numero random entre 0 y 9
			numeros[i]=num; //se guarda el numero de random en la posicion i de numeros
			System.out.print(numeros[i]+" "); //enseñamos todo el array con los numeros
		}
		
		for(int i=0;i<numeros.length;i++) {
			cont=contar(numeros,numeros[i]); //mandamos contar en la funcion cuantas veces ha salido ese numero
			if(cont>contMax) { //si cont es mayor que contMax que es 0 ...
				contMax=cont; //se guarda cont en contMax
				numP=numeros[i]; // y numP pasa a ser el numero de i
			}
		}
		System.out.println(" ");
		System.out.println("El número más repetido ha sido "+numP+" y ha salido "+contMax+" veces");
		
	}
	public static int contar(int numeros[],int num) {
		int cont=0;
		for(int i=0;i<numeros.length;i++) {
			if(numeros[i]==num)
				cont++;
		}
		return cont;
	}
}
