package c4;

import java.util.concurrent.Semaphore;

class BufferSemaforo {
	private int valor = 0;
	private Semaphore mutex  = new Semaphore(1);
	private Semaphore vazios;
	private Semaphore cheios;

	public BufferSemaforo(int capacidade) {
		this.vazios = new Semaphore(capacidade);
		this.cheios = new Semaphore(0);
	}

	public void produzir() throws InterruptedException {
		vazios.acquire();
		mutex.acquire();
		try {
			valor++;
			System.out.println("[Semáforo] Produziu! Buffer = " + valor);
		} finally {
			mutex.release();
			cheios.release();
		}
	}

	public void consumir() throws InterruptedException {
		cheios.acquire();
		mutex.acquire();
		try {
			valor--;
			System.out.println("[Semáforo] Consumiu! Buffer = " + valor);
		} finally {
			mutex.release();
			vazios.release();
		}
	}
}

class ProdutorSemaforo extends Thread {
	private BufferSemaforo buffer;
	private int n;

	public ProdutorSemaforo(BufferSemaforo buffer, int n) {
		this.buffer = buffer;
		this.n = n;
	}

	public void run() {
		for (int i = 0; i < n; i++) {
			try {
				Thread.sleep(500);
				buffer.produzir();
			} catch (InterruptedException e) {
				Thread.currentThread().interrupt();
			}
		}
	}
}

class ConsumidorSemaforo extends Thread {
	private BufferSemaforo buffer;
	private int n;

	public ConsumidorSemaforo(BufferSemaforo buffer, int n) {
		this.buffer = buffer;
		this.n = n;
	}

	public void run() {
		for (int i = 0; i < n; i++) {
			try {
				buffer.consumir();
			} catch (InterruptedException e) {
				Thread.currentThread().interrupt();
			}
		}
	}
}

public class MainSemaforo {
	public static void main(String args[]) throws InterruptedException {
		int n = 10;
		BufferSemaforo b = new BufferSemaforo(5);
		ProdutorSemaforo  p = new ProdutorSemaforo(b, n);
		ConsumidorSemaforo c = new ConsumidorSemaforo(b, n);

		p.start();
		c.start();

		p.join();
		c.join();

		System.out.println("[Semáforo] Fim");
	}
}
