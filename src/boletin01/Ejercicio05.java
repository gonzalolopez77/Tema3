package boletin01;

import java.util.Scanner;

public class Ejercicio05 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Scanner sc = new Scanner(System.in);
		
		int[] tabla = new int[10];
		int suma = 0;
		
		//
		for(int i = 0; i<tabla.length; i++) {
		
		//
		System.out.println("Introduce un numero : ");
		tabla[i] = sc.nextInt();
		
		}

		int max=tabla[0];
		int min=tabla[0];
		
		for(int num: tabla) {
			suma += num;		
		
			if(num > max) {
				max = num;
			}else if(num <min) {
				min = num;
			}
			
		}
		
		System.out.println("La suma es: " + suma);
		System.out.println("El minimo es: " + min);
		System.out.println("El maximo es: " + max);
		
		sc.close();		
		
	}

}
