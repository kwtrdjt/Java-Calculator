package Calculatrice;


public class Log extends OperationUnaire {
    //Constructeur : reçoit une valeur en paramètre et
    // l'envoie vers le constructeur de la classe mère (OperationUnaire)
    public Log(double a) {
        super(a);
    }
    // Implémentation de la méthode Calculer() pour le logarithme 
    @Override
    public double Calculer() {
        if (a <= 0) {
       // Affiche un message d'erreur au lieu de lancer une exception,
      

        System.out.println("Erreur : log d’un nombre <= 0 interdit !");
        return Double.NaN; // on  retourne NaN pour signaler un résultat invalide.
        }
       
        return Math.log(a);
    }
}