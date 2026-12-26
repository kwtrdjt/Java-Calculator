package Calculatrice;

public class Division extends OperationBinaire {
    public Division(double a, double b) {
        super(a, b); //ça signifie que tu appelles le constructeur de la classe
    }

    @Override // pour indiquer qu’on redéfinit une méthode déjà définie dans une classe Mère ou une interface
    public double Calculer() {
        if (b == 0) {
            System.	out.println("Erreur: Division par zéro !");
            return Double.NaN; //  on retourne NaN pour indiquer que le calcul est invalide.(cas impossible)
        }
        return a / b; // Assure le calcul de la division 
    }
}
