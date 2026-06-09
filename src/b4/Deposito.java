package b4;

import java.util.Random;

public class Deposito extends Thread{
	private Conta conta;
	
	public Deposito(Conta conta) {
		this.conta = conta;
	}
	Random r = new Random();
	
	public void run() {
		try {
			
				conta.depositar(r.nextFloat(100));
			
		}catch (InterruptedException e){
			Thread.currentThread().interrupt();
		}
	}
}
