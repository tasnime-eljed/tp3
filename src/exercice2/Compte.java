package exercice2;

public class Compte {
	private  int numero ;
	private float solde=0;
	public  static int compteur=0; 
	
	public Compte() {
		compteur++;
		this.numero=compteur;
		solde=0;
	}
	public int getnum() {
		return this.numero;
	}
	
	public float getsolde() {
		return this.solde;
	}
	
	public  void deposer(float m) {
		this.solde+=m;
	}
	
	public void retirer(float m) {
		this.solde-=m;
	}
	public float avoirSolde() {
		return this.solde;
	}
	public void transferer(float m,Compte c) {
		retirer( m);
		c.solde+=m;	
	}
	
	}


