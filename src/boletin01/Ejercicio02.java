package boletin01;

import java.util.Random;

public class Ejercicio02 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		int[] tabla = new int[10];
		
		Random numRandom = new Random();
		
		for(int i = 0; i<tabla.length; i++) {
			int num = numRandom.nextInt(100) +1; 
			tabla[i] = num;
			System.out.println("Indice " + i + ": " + tabla[i]);
			
		}		
		
	}

}
