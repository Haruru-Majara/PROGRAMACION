package practicaArrays;

public class Ej7 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int uno[]= {7,3,2,1,5};
		int dos[]= {5,6,8,2,9};
		int pos;
		
		System.out.println("Los números que están en los dos arrays son:");
		
		for(int i=0;i<uno.length;i++) {
			//pos=buscar(dos,uno[i]);
			pos=buscar2(dos,uno[i],0);
			if (pos!=-1)
				System.out.println(uno[i]);
		}
		
		System.out.println("Los números que sólo están en el primer array son:");
		
		for(int i=0;i<uno.length;i++) {
			//pos=buscar(dos,uno[i]);
			pos=buscar2(dos,uno[i],0);
			if (pos==-1)
				System.out.println(uno[i]);
		}
		
	}
	
	public static int buscar(int numeros[], int n) {
		for(int i=0;i<numeros.length;i++) {
			if (n==numeros[i])
				return i;
		}
		return -1;
	}

	public static int buscar2(int numeros[], int n, int pos) {
		for(int i=pos;i<numeros.length;i++) {
			if (n==numeros[i])
				return i;
		}
		return -1;
	}
}
