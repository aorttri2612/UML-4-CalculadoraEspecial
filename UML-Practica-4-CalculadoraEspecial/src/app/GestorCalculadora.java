package app;

import java.util.List;

import dominio.Calculadora;
import dominio.Operacion;
import dominio.ResultadoAnalisis;

/**
 * Clase que actúa como intermediaria entre la consola y el dominio.
 *
 * Gestiona la ejecución de comandos y cálculos.
 */
public class GestorCalculadora {

	private final Calculadora calculadora;

	/**
	 * Crea un nuevo gestor asociado a una calculadora.
	 */
	public GestorCalculadora() {
		this.calculadora = new Calculadora();
	}

	/**
	 * Ejecuta la acción correspondiente al resultado del análisis.
	 *
	 * @param resultado Resultado del análisis.
	 * @param entrada   Texto original introducido.
	 * @return true si el programa debe continuar; false si debe terminar.
	 */
	public boolean ejecutar(ResultadoAnalisis resultado, String entrada) {

		switch (resultado.comando()) {

		case CALCULO -> {
			try {
				double res = calculadora.calcular(resultado.numeros(), resultado.operadores(), entrada);
				System.out.println(res);
			} catch (ArithmeticException e) {
				System.out.println("ERROR: " + e.getMessage());
			}
		}

		case LIST -> {
			List<Operacion> historial = calculadora.getHistorial();

			for (int i = 0; i < historial.size(); i++) {
				System.out.println((i + 1) + ". " + historial.get(i));
			}

			System.out.println("Resultado actual: " + calculadora.getResultadoActual());
		}

		case RESET -> {
			calculadora.reset();
			System.out.println("Calculadora reiniciada.");
		}

		case RESULT -> {
			System.out.println(calculadora.getResultadoActual());
		}

		case QUIT -> {
			return false;
		}

		case ERROR -> {
			System.out.println("ERROR: " + resultado.mensajeError());
		}
		}

		return true;
	}

	public double getResultadoActual() {
		return calculadora.getResultadoActual();
	}
}