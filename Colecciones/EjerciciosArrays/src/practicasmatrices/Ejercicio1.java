package practicasmatrices;

import java.util.Random;

public class Ejercicio1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Random r=new Random();
		
		int matriz[][]=new int[5][4];
		final int F=5,C=4;
		int max,min;
		
		for(int f=0;f<F;f++) 
			for(int c=0;c<C;c++) 
				matriz[f][c]=r.nextInt(0,20);
			
		max=min=matriz[0][0]; //abreviatura
		
		for(int f=0;f<F;f++) {
			for(int c=0;c<C;c++) {
				System.out.print("\t"+matriz[f][c]);
				if(matriz[f][c]>max)
					max=matriz[f][c];
				if(matriz[f][c]<min)
					min=matriz[f][c];
			}
			System.out.println();
		}
		System.out.println(" ");
		System.out.println("Máximo: "+max);
		System.out.println("Minimo: "+min);
	}

}
