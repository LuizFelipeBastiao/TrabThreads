package b4;

import java.util.concurrent.Semaphore;

public class Conta {

	private String nome;
	private float saldo;
	private Semaphore semaforo;

	public Conta(String nome, float saldoInicial) {
		this.nome = nome;
		this.saldo = saldoInicial;
		semaforo = new Semaphore(1);
	}

	public void depositar(float valor) throws InterruptedException {
		try{
			semaforo.acquire();
			this.saldo += valor;
			System.out.printf("[%s] Depósito: R$%.2f | Saldo: R$%.2f\n", nome, valor, saldo);
		}finally {
			semaforo.release();
		}
	}

	public void sacar(float valor) throws InterruptedException {
		try{
			semaforo.acquire();
			this.saldo -= valor;
			System.out.printf("[%s] Saque: R$%.2f | Saldo: R$%.2f\n", nome, valor, saldo);
		}finally {
			semaforo.release();
		}
	}

	public void transferir(Conta destino, float valor) throws InterruptedException {
		try{
			semaforo.acquire();
			this.saldo -= valor;
			System.out.printf("[%s -> %s] Transferência enviada: R$%.2f | Saldo: R$%.2f\n", nome, destino.nome, valor, saldo);
		}finally {
			semaforo.release();
		}
		try{
			destino.semaforo.acquire();
			destino.saldo += valor;
			System.out.printf("[%s <- %s] Transferência recebida: R$%.2f | Saldo: R$%.2f\n", destino.nome, nome, valor, destino.saldo);
		}finally {
			destino.semaforo.release();
		}
	}

	public void creditarJuros(float taxa) throws InterruptedException {
		semaforo.acquire();
		try {
			float juros = saldo * taxa;
			saldo += juros;
			System.out.printf("[%s] Juros (%.2f%%): R$%.2f | Saldo: R$%.2f\n", nome, taxa*100, juros, saldo);
		} finally {
			semaforo.release();
		}
	}

	public String getNome() {
		return nome;
	}

	public float getSaldo() {
		return saldo;
	}
}
