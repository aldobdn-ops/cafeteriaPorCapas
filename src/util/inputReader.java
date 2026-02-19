package util;

import java.util.Scanner;

public class inputReader {
		private static final Scanner sc = new Scanner(System.in);
			
			
			/**
			 * funcion para mostrar pregunta leer un entero
			 * @param question
			 * @return devuelve el entero introducido por el usuario
			 */
			public int readEntero(String question) {
				System.out.println(question);
				while (!sc.hasNextInt()) {
					
					System.out.println("Valor inválido. Intente de nuevo: ");
					sc.next();
				}
				return sc.nextInt();
			}
			/**
			 * funcion para leer un string que introduzca el usuario
			 * @param input
			 * @return el string introducido por el usuario
			 */
			public static String readString(String input) {
				System.out.println(input);
				return sc.next();
			}
}

