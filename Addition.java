package Calculatrice;

public class Addition extends OperationBinaire {

   public Addition(double a, double b) {
	// TODO Auto-generated constructor stub
       super(a, b); //ça signifie que tu appelles le constructeur de la classe Mère
   }

   
   
   @Override // pour indiquer qu’on redéfinit une méthode déjà définie dans une classe Mère ou une interface
   
   /**
    * Implémentation de la méthode Calculer() pour l'addition 
    * return La somme de a et b.
    */
   
   public double Calculer() { 
       return a + b;
   }
}