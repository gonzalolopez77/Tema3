package repaso;

public class ej01 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		int[][] arr = new int[4][5];
		int sumaTotal = 0;
		int sumaColumnas = 0;
		int sumaFilas = 0;
		
		for (int i = 0; i<arr.length; i++) {
			sumaFilas = 0;
			for(int j = 0; j<arr[i].length; j++) {
				arr[i][j] = random(100, 900);
				System.out.print(arr[i][j] + "   ");
				sumaFilas += arr[i][j];
			}
			System.out.println("|" + sumaFilas);
			sumaTotal += sumaFilas;
		}
		
		System.out.println("---------------------------");
		
		//calcular la suma de las columnas
		for(int i = 0; i<arr[1].length; i++) {
			sumaColumnas = 0;
			for(int j = 0; j<arr.length; j++) {
				sumaColumnas += arr[j][i];
			}
			System.out.print(sumaColumnas + "   ");
		}
		
		System.out.println("|" + sumaTotal);
		
	}

	public static int random(int min, int max) {
		return (int)(Math.random() * (max - min + 1)) + min;
	}
	
}
