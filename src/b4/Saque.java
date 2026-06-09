package b4;

import java.util.Random;

public class Saque extends Thread{
	private Conta conta;
	
	public Saque(Conta conta) {
		this.conta = conta;
	}
	
	Random r = new Random();
	
	public void run() {
		try {
			conta.sacar(r.nextFloat(100));
		}catch (InterruptedException e){
			Thread.currentThread().interrupt();
		}
	}
}
