package ejerContador;

public class PruebaContador {
	public static void main(String[] args) throws InterruptedException {
		Contador contador = new Contador(0);
		Thread hebra1 = new Incrementa(contador);
		Thread hebra2 = new Incrementa(contador);
		
		hebra1.start();
		hebra2.start();
		Thread.sleep(1000);
		System.out.println(contador.valor());			
	}
}
