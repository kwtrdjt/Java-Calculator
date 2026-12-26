package Calculatrice;


public class Expo extends OperationUnaire {

    // Constructeur : reçoit une valeur en paramètre et
    // l'envoie vers le constructeur de la classe mère (OperationUnaire)
    // via super(a) pour initialiser l'attribut hérité.
    public Expo(double a) {
        super(a);
    }

    // la méthode Calculer() définie dans la classe abstraite OperationUnaire.
    // Cela permet au compilateur de vérifier qu'on respecte bien la signature.
    @Override
    public double Calculer() {
       
        // Cette méthode appartient à la classe Math de Java.
        return Math.exp(a);
    
   }
}