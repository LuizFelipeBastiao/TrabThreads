package a4;

import java.util.concurrent.Semaphore;

public class Cassino {
	private Roleta[] roletas;
	private Semaphore vagas;
	private boolean[] ocupadas;
	private int numRoletas;
	
	public Cassino(int numRoletas) {
		this.numRoletas = numRoletas;
		roletas = new Roleta[numRoletas];
		ocupadas = new boolean[numRoletas];
		
		for(int i= 0; i< numRoletas;i++) {
			roletas[i] = new Roleta(i);
		}
		
		
		vagas = new Semaphore(numRoletas, true);
	}
	
	public Roleta pegarRoleta() throws InterruptedException{
		vagas.acquire();
		
		synchronized(this) {
			for(int i=0; i<numRoletas;i++) {
				if(!ocupadas[i]) {
					ocupadas[i] = true;
					
					return roletas[i];
				}
				
			}
		}
		return null;
		
		
	}
	
	public void devolverRoleta(Roleta r) {
		synchronized(this) {
			ocupadas[r.id] = false;
		}
		vagas.release();
	}
}
