package app;

import java.util.Scanner;

import dominio.ResultadoAnalisis;

/**
 * Clase encargada de la interacción con el usuario. Contiene el método main.
 */
public class Consola {

	/**
	 * Punto de entrada del programa.
	 *
	 * @param args Argumentos de línea de comandos.
	 */
	public static void main(String[] args) {

		Scanner scanner = new Scanner(System.in);
		Analizador analizador = new Analizador();
		GestorCalculadora gestor = new GestorCalculadora();

		System.out.println("CALCULADORA");
		System.out.println("-----------------");

		boolean continuar = true;

		while (continuar) {
			System.out.print("> ");
			String entrada = scanner.nextLine();

			ResultadoAnalisis resultado = analizador.analizar(entrada, gestor.getResultadoActual());

			continuar = gestor.ejecutar(resultado, entrada);
		}

		scanner.close();
	}
}