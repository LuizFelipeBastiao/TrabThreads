package a4;

import java.util.Random;

public class Roleta {
	public int id;
	
	public Roleta(int id) {
		this.id = id;
	}
	
	public void atender(Cliente c) throws InterruptedException{
		Random r = new Random();
		System.out.println("Cliente "+c.getNome()+" esta girando a roleta "+id);
		Thread.sleep((1+r.nextInt(5))*1000);
	}
}
