package boletin01;

import java.util.Scanner;

public class Ejercicio06 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Scanner sc = new Scanner(System.in);
		
		int[] tabla = new int[8];
		
		//
		for(int i = 0; i<tabla.length; i++) {
		
		//
		System.out.println("Introduce un numero: ");
		tabla[i] = sc.nextInt();
		
		}

		for(int i = 0; i<tabla.length; i++) {
			
			if(tabla[i] % 2 == 0) {
			System.out.println("Indice " + i + ": " + tabla[i] + " par");
			
			}else {
				System.out.println("Indice " + i + ": " + tabla[i] + " impar");
			}
			
		}
			
		sc.close();		
		
	}

}
