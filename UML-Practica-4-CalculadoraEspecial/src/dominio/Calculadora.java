package dominio;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Clase que representa el núcleo del sistema. Gestiona el resultado actual y el
 * historial.
 */
public class Calculadora {

	private double resultadoActual;
	private final List<Operacion> historial;

	/**
	 * Inicializa la calculadora con resultado 0 y sin historial.
	 */
	public Calculadora() {
		this.resultadoActual = 0;
		this.historial = new ArrayList<>();
	}

	/**
	 * Realiza un cálculo evaluando de izquierda a derecha.
	 *
	 * @param numeros    Lista de operandos.
	 * @param operadores Lista de operadores.
	 * @param expresion  Texto original introducido.
	 * @return Resultado final.
	 * @throws ArithmeticException Si se divide entre cero.
	 */
	public double calcular(List<Double> numeros, List<TipoOperador> operadores, String expresion) {

		double resultado = numeros.get(0);

		for (int i = 0; i < operadores.size(); i++) {
			resultado = operadores.get(i).aplicar(resultado, numeros.get(i + 1));
		}

		this.resultadoActual = resultado;
		historial.add(new Operacion(expresion, resultado));

		return resultado;
	}

	/**
	 * Reinicia el estado interno.
	 */
	public void reset() {
		historial.clear();
		resultadoActual = 0;
	}

	public double getResultadoActual() {
		return resultadoActual;
	}

	public List<Operacion> getHistorial() {
		return Collections.unmodifiableList(historial);
	}
}