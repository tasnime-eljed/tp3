package exercice3;

public class Maison {
	private String type;
	private String adr;
	private int nbchambre;
	private float surface;
	
	
	public Maison(String type,String adr,int nbchambre) {
		this.type=type;
		this.adr=adr;
		this.nbchambre=nbchambre;
	}
	
	public Maison(String type,String adr,int nbchambre, float surface) {
		this.type=type;
		this.adr=adr;
		this.nbchambre=nbchambre;
	   this.surface=surface;
	
}
	public void setSurface(float s) {
		this.surface=s;
	}
	public void calculPrix(float pcm) {
		System.out.println(pcm*this.surface );
	}
	public void calculPrix() {
		System.out.println(2100*this.surface );
	}
	public String tochaine() {
		return (this.type+" de "+this.surface+" m2 à  "+this.adr+" avec  "+this.nbchambre+"  chambre .");
	}
	
	public static void main (String[] args) {
		Maison m1=new Maison("un duplex","tunis",4,210);
		Maison m2=new Maison("une villa","nabeul",5);
		System.out.println(m1.tochaine());
		System.out.println(m2.tochaine());
		m2.setSurface(230);
		m2.calculPrix();
		m1.calculPrix();
		m2.calculPrix(1000);
		m1.calculPrix(1500);
		
   }
	
}