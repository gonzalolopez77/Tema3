package funciones;

import java.util.Scanner;

public class Ejercicio03 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Scanner sc = new Scanner(System.in);

		int longitud = 0;
		System.out.println("Introduce el tamaño de la tabla: ");
		longitud = sc.nextInt();
		int[] num = new int[longitud];

		int fin;
		System.out.println("Introduce el numero maximo: ");
		fin = sc.nextInt();
		int random = (int) (Math.random()*fin);
		
		int[] numPares = rellenaPares(num);
		System.out.println(numPares.length);

		sc.close();
	}

	public static int[] rellenaPares (int longitud, int fin) {
		int[] tabla = new int[longitud];
		if (tabla == null) {
            throw new IllegalArgumentException("La tabla no puede ser null o estar vacia.");
		}
		for(int indice = 1; indice<tabla.length; indice++) {
			
		}
	}
	
}
