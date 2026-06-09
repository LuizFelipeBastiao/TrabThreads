package b4;

import java.util.Random;
import java.util.Scanner;

public class Main {
	static void i() throws InterruptedException {
		Random r = new Random();
		Conta origem  = new Conta("Origem",  r.nextFloat(100));
		Conta destino = new Conta("Destino", r.nextFloat(100));
		System.out.println("Simulação i");
		System.out.printf("[%s] Saldo inicial: R$%.2f\n", origem.getNome(),  origem.getSaldo());
		System.out.printf("[%s] Saldo inicial: R$%.2f\n", destino.getNome(), destino.getSaldo());

		Transferencia t = new Transferencia(origem, destino);
		Deposito d = new Deposito(origem);
		Credito c = new Credito(origem);

		t.start();
		d.start();
		c.start();

		t.join();
		d.join();
		c.join();
		System.out.println("Fim da simulação i\n");
	}

	static void ii() throws InterruptedException {
		Random r = new Random();
		Conta origem  = new Conta("Origem",  r.nextFloat(100));
		Conta destino = new Conta("Destino", r.nextFloat(100));
		System.out.println("Simulação ii");
		System.out.printf("[%s] Saldo inicial: R$%.2f\n", origem.getNome(),  origem.getSaldo());
		System.out.printf("[%s] Saldo inicial: R$%.2f\n", destino.getNome(), destino.getSaldo());

		Saque s = new Saque(origem);
		Transferencia t = new Transferencia(origem, destino);
		Deposito d = new Deposito(origem);
		Credito c = new Credito(origem);

		s.start();
		t.start();
		d.start();
		c.start();

		s.join();
		t.join();
		d.join();
		c.join();
		System.out.println("Fim da simulação ii\n");
	}

	public static void main(String args[]) throws InterruptedException {
		try (Scanner sc = new Scanner(System.in)) {
			int input;
			do {
				System.out.println("Escolha a simulação:");
				System.out.println("1. Transferência, depósito, crédito de juros");
				System.out.println("2. Saque, depósito, crédito de juros, transferência");
				System.out.println("3. Sair");
				input = sc.nextInt();
				switch(input) {
					case 1: i(); break;
					case 2: ii(); break;
					default: break;
				}
			} while(input != 3);
			System.out.println("Tchau");
		}
	}
}
