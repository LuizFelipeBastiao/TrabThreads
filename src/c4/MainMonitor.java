package c4;

class BufferMonitor {
	private int valor = 0;
	private int capacidade;

	public BufferMonitor(int capacidade) {
		this.capacidade = capacidade;
	}

	public synchronized void produzir() throws InterruptedException {
		while (valor >= capacidade)
			wait();
		valor++;
		System.out.println("[Monitor] Produziu! Buffer = " + valor);
		notifyAll();
	}

	public synchronized void consumir() throws InterruptedException {
		while (valor == 0)
			wait();
		valor--;
		System.out.println("[Monitor] Consumiu! Buffer = " + valor);
		notifyAll();
	}
}

class ProdutorMonitor extends Thread {
	private BufferMonitor buffer;
	private int n;

	public ProdutorMonitor(BufferMonitor buffer, int n) {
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

class ConsumidorMonitor extends Thread {
	private BufferMonitor buffer;
	private int n;

	public ConsumidorMonitor(BufferMonitor buffer, int n) {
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

public class MainMonitor {
	public static void main(String args[]) throws InterruptedException {
		int n = 10;
		BufferMonitor b = new BufferMonitor(5);
		ProdutorMonitor  p = new ProdutorMonitor(b, n);
		ConsumidorMonitor c = new ConsumidorMonitor(b, n);

		p.start();
		c.start();

		p.join();
		c.join();

		System.out.println("[Monitor] Fim");
	}
}
