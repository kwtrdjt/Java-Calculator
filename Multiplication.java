package Calculatrice;


public class Multiplication extends OperationBinaire {
    public Multiplication(double a , double b) {
    	// TODO Auto-generated method stub
        super(a, b); //ça signifie que tu appelles le constructeur de la classe
    }

    @Override // pour indiquer qu’on redéfinit une méthode déjà définie dans une classe Mère ou une interface
    public double Calculer() {
    	
        return a * b; // Assure le calcul de la multiplication 
    }
}