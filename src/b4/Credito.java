package b4;

import java.util.Random;

public class Credito extends Thread{
	private Conta conta;
	
	public Credito(Conta conta) {
		this.conta = conta;
	}
	Random r = new Random();
	
	public void run() {
		try {
			conta.creditarJuros((1+r.nextFloat(4))/100);

		}catch(InterruptedException e){
			Thread.currentThread().interrupt();
		}
	}
	
}
