package dominio;

/**
 * Representa una operación realizada por la calculadora. Guarda la expresión
 * original y su resultado.
 */
public class Operacion {

	private final String expresion;
	private final double resultado;

	/**
	 * Crea una nueva operación.
	 *
	 * @param expresion Expresión introducida por el usuario.
	 * @param resultado Resultado obtenido.
	 */
	public Operacion(String expresion, double resultado) {
		this.expresion = expresion;
		this.resultado = resultado;
	}

	public String getExpresion() {
		return expresion;
	}

	public double getResultado() {
		return resultado;
	}

	@Override
	public String toString() {
		return expresion + " = " + resultado;
	}
}