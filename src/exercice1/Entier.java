package exercice1;

public class Entier {
	
	  static int nb=0;
  
	public  static int factoriel(int n) {
		int f=1;
		for(int i=1;i<=n;i++) {
			f=f*i;
		}
		return f;
	}
	
	public static int absolu (int n) {
		if(n>0 )
			return n;
		else
			return n*(-1);
	}
	
   public static void  compare (int e1,int e2) {
	   if(e1>e2)
		   System.out.println("le premiere entier  est supperieur au deuxieme entier ");
	   else if (e1==e2)
		   System.out.println("les deux entier sont egaux");
	   else 
		   System.out.println("le premiere entier  est inferieur au deuxieme entier");
   }
   
   public static void premier(int n) {
	   int nb=1;
	   for(int i=2;i<n;i++)
		   if(n%i==0)
			   nb++;
	   if(nb==1)
		   System.out.println("le nombre est premier");
	   else
		   System.out.println("le nombre est non premier");
   }
}
