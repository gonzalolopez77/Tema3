package boletin01;

import java.util.Scanner;

public class Ejercicio03 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Scanner sc = new Scanner(System.in);
		
		int[] tabla = new int[10];
		
		//
		for(int i = 0; i<tabla.length; i++) {
		
		//
		System.out.println("Introduce un numero : ");
		tabla[i] = sc.nextInt();
		
		}

		for(int i = tabla.length -1; i>=0 ; i--) {
			
			System.out.println("Indice " + i + ": " + tabla[i]);
			
		}
			
		sc.close();
		
	}

}
