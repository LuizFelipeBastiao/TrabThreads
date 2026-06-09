package a4;

public class Cliente extends Thread{
	private String nome;
	private Cassino cassino;
	
	public Cliente(String nome, Cassino cassino) {
		this.nome = nome;
		this.cassino = cassino;
	}
	
	public void run() {
		Roleta roleta = null;
		try {
			roleta = cassino.pegarRoleta();
			System.out.println("Cliente "+nome+" pegou a roleta "+roleta.id);
			roleta.atender(this);
		}catch(InterruptedException e) {
			Thread.currentThread().interrupt();
		}finally {
			if(roleta != null) {
				cassino.devolverRoleta(roleta);
				System.out.println("Cliente "+nome+" devolveu a roleta "+roleta.id);
			}
		}
	}

	public String getNome() {
		return nome;
	}
}
