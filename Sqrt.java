package Calculatrice;


public class Sqrt extends OperationUnaire {

    // Constructeur : transmet la valeur au constructeur de la classe mère
    // pour initialiser l'attribut hérité.
    public Sqrt(double a) {
        super(a);
    }

    // Redéfinition de la méthode abstraite Calculer()
    // pour calculer la racine carrée.
    @Override
    public double Calculer() {

        // La racine carrée n'est définie que pour les nombres positifs ou nuls.
        // Si a < 0, on affiche un message d'erreur
        
        if (a < 0) {
            System.out.println("Erreur : racine carrée d’un nombre négatif impossible");
            return Double.NaN;// et on retourne NaN pour indiquer que le calcul est invalide.
        }

        // Calcul de la racine carrée grâce à la classe Math
        // sqrt(a) retourne √a.
        return Math.sqrt(a);
    }
}