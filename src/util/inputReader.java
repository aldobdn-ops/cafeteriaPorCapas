package util;

import java.util.Scanner;

public class inputReader {
		private static final Scanner sc = new Scanner(System.in);
			
			
			
			public static int readEntero() {
				/**System.out.println(texto);**/
				while (!sc.hasNextInt()) {
					
					System.out.println("Valor inválido. Intente de nuevo: ");
					sc.next();
				}
				return sc.nextInt();
			}


			
			public static double readDouble() {
					while (!sc.hasNextDouble()) {
					
					System.out.print("Valor inválido. Intente de nuevo: ");
					sc.next();
				}
				return sc.nextDouble();
			}
			public static String readString(String input) {
				System.out.println(input);
				return sc.next();
			}
}

