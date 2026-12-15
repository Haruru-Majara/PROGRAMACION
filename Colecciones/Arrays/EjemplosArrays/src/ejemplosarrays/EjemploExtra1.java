package ejemplosarrays;

import java.util.Scanner;

/**
 * Introducir numeros distintos en el array
 * */

public class EjemploExtra1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		
		int numeros[]=new int[5];
		int cont=0,num;
		int numRep;
		
		System.out.println("Introduce un número: ");
		numeros[0]=sc.nextInt();
		
		cont++;
		
		while(cont<numeros.length) {
			System.out.println("Introduce otro número: ");
			num=sc.nextInt();
			
			numRep=buscar(numeros,num,cont);
			
			//El número no está
			if(numRep==-1) {
				numeros[cont]=num;
				cont++;
			}else
				System.out.println("Este número ya está repetido");
			
		}
		
		System.out.print("El array es : ");
		for(int i=0;i<numeros.length;i++) {
			System.out.print(numeros[i]+" ");
		}
		
	}
	public static int buscar (int a[],int num, int lim) {
		for(int i=0;i<lim;i++) {
			if(a[i]==num)
				return i;
		}
		return -1;
	}
}
