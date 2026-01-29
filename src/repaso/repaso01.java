package repaso;

import java.util.Arrays;
import java.util.Scanner;

public class repaso01 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Scanner sc = new Scanner(System.in);
		
		System.out.println("Introduce una frase: ");
		String frase = sc.nextLine();
		
		String[] palabras = obtenerPalabras(frase);
		
		String palabraMasLarga = palabraMasLarga(palabras);
		
		int palabrasLargas = contarPalabras(palabras, 5);
		
		System.out.println("Array de palabras: " + Arrays.toString(palabras));
		System.out.println("Numero de palabras: " + palabras.length);
		System.out.println("Palabras con mas de 5 letras: " + palabrasLargas);
		System.out.println("Palabra mas larga: " + palabraMasLarga);
		
		sc.close();
		
	}

	static String[] obtenerPalabras(String frase) {
		String limpia = frase.trim().toLowerCase();
		return limpia.split(" ");
	}
	
	static int contarPalabras(String[] palabras, int longitudMin) {
		int cont = 0;
		for (String p : palabras) {
			if(p.length() >= longitudMin) {
				cont++;
			}
		}
		return cont;
	}
	
	static String palabraMasLarga(String[] palabras) {
		String palabraLarga = palabras[0];
		for(int i = 0; i<palabras.length; i++) {
			if(palabras[i].length() > palabraLarga.length()) {
				palabraLarga = palabras[i];
			}
		}
		return palabraLarga;
	}
}
