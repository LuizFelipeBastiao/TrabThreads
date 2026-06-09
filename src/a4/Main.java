package a4;

public class Main {
	public static void main(String args[]) {
		int qtClientes = 15;
		Cassino cassino = new Cassino(3);
		
		Cliente clientes[] = new Cliente[qtClientes];
		
		for(int i = 0;i<qtClientes;i++) {
			clientes[i] = new Cliente("C"+i,cassino);
			clientes[i].start();
		}
		
	}
}
