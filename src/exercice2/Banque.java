package exercice2;

public class Banque {
	public static void main(String[] args) {
		
       Compte co1 = new Compte();
       Compte co2 = new Compte();
       Compte co3 = new Compte();
       System.out.println(co1.getnum());
       System.out.println(co2.getnum());
       System.out.println(co1.getsolde());
       System.out.println(co2.getsolde());
       co1.deposer(1200);
       co2.deposer(500);
       co3.deposer(600);
       System.out.println(co1.getsolde());
       System.out.println(co2.getsolde());
       co2.transferer(700, co1);
        if(co2.getsolde()<0)
        	System.out.println("le compe de numero "+co2.getnum() +" est en rouge ET SON SOLDE + "+co2.getsolde());
        else {
        	System.out.println(co1.getsolde());
            System.out.println(co2.getsolde());
        }
        
        Compte[] tab = new Compte[3];
        tab[0]=co1;
        tab[1]=co2;
        tab[2]=co3;
        
        for(int i=0;i<tab.length;i++) {
        	System.out.println(tab[i].getnum());
        	System.out.println(tab[i].getsolde());
        }
        
	}

}
