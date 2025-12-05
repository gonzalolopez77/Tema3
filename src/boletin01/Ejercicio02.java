package boletin01;

import java.util.Scanner;

public class Ejercicio02 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Scanner sc = new Scanner(System.in);
		
		double[] tabla = new double[5];
		
		//
		for(int i = 0; i<tabla.length; i++) {
		
		//
		System.out.println("Introduce un numero decimal: ");
		tabla[i] = sc.nextDouble();
		
		}

		for(int i = 0; i<tabla.length; i++) {
			
			System.out.println("Indice " + i + ": " + tabla[i]);
			
		}
			
		sc.close();
		}		
		
	}

