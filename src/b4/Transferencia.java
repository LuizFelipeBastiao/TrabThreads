package b4;

import java.util.Random;

public class Transferencia extends Thread{
	private Conta origem;
	private Conta destino;

	public Transferencia(Conta origem, Conta destino) {
		this.origem = origem;
		this.destino = destino;
	}
	Random r = new Random();

	public void run() {
		try {
			origem.transferir(destino, r.nextFloat(100));
		}catch (InterruptedException e){
			Thread.currentThread().interrupt();
		}
	}
}
