package Calculatrice;

public abstract class OperationBinaire implements CalculMath {
    // implements: est un mot clé pour instancier la classe abstract de l'interface 
   
    protected double a; /* protected : permet d’accéder à cette variable depuis les classes filles
     tout en la protégeant des accès extérieurs au package.*/
    
  /*'protected' : la variable est visible dans cette classe et dans ses classes filles,
  mais pas depuis n'importe quelle autre classe du projet.
  Utile car les sous-classes (ex: addition, soustraction) doivent accéder/modifier la valeur.
  Pourquoi pas 'private' ? Si elle était private, les sous-classes ne pourraient pas y accéder directement.
  Pourquoi pas 'public' ? Public exposerait l'état interne à tout le monde (mauvaise encapsulation).
  Pourquoi pas 'final' ? Final empêcherait toute modification ultérieure ; or on veut parfois setter la valeur.
  Pourquoi pas 'static' ? Static partagerait la même valeur entre toutes les instances (inacceptable ici).*/
    protected double b;

 // On utilise un constructeur pour garantir l'initialisation de 'a' et 'b' dès la création de l'objet
    // et éviter qu'un objet soit créé sans valeur valide.
    public OperationBinaire(double a, double b) {
        this.a = a; 
        this.b = b; 
    }

    // La méthode Calculer() est abstraite et doit être implémentée  par les classes concrètes (Addition, Soustraction, Multiplication, Division) .
    @Override // pour indiquer qu’on redéfinit une méthode déjà définie dans une classe Mère ou une interface
   public abstract double Calculer();
}

