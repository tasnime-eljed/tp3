package exercice1;

public class Calcule {
	public static void main(String[] args) {
		Entier.compare(13, 11);
		System.out.println(Entier.absolu(-5));
		System.out.println(Entier.factoriel(5));
		Entier.premier(7);
		Entier t=new Entier();
		Entier t1=new Entier();
		t.compare(10, 2);
		t.premier(4);
		System.out.println(t.absolu(-5));
		System.out.println(t.factoriel(5));
		Entier.nb++;
		System.out.println(Entier.nb++);
		System.out.println(t.nb++);
		System.out.println(t.nb++);
		System.out.println(Entier.nb++);
		System.out.println(t1.nb++);
	}

}
