package ejerContador;

public class Contador {
	private long cuenta; 
	public Contador (long valorInicial) {
		cuenta = valorInicial;
	}
	public void incrementar () {
		cuenta++; 
	}
	public long valor () { 
		return cuenta;
	}
}
