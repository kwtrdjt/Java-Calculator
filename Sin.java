package Calculatrice;

public class Sin extends OperationUnaire {

	   // Constructeur qui appelle le constructeur de la classe mére
    public Sin(double a) {
    	// TODO Auto-generated method stub
        super(a);
    }
    // Implémentation de la méthode Calculer() pour le sinus
    @Override
    public double Calculer() {
        return Math.sin(Math.toRadians(a)); // Conversion en radians pour Math.sin
    }
}

