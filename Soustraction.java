package Calculatrice;


public class Soustraction extends OperationBinaire {
    public Soustraction(double a, double b) {
        super(a, b); //ça signifie que tu appelles le constructeur de la classe
    }

    @Override // pour indiquer qu’on redéfinit une méthode déjà définie dans une classe Mère ou une interface
    public double Calculer() { // pour garantir que la méthode renvoie toujours une valeur correcte et précise ,Assure le calcul de la soustraction 
        return a - b;            
    }
}