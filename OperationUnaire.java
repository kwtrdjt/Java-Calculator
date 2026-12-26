package Calculatrice;



  abstract class OperationUnaire implements CalculMath {
	protected double a;
	  // 'protected' : la variable est visible dans cette classe et dans ses classes filles,
	    // mais pas depuis n'importe quelle autre classe du projet.
	    //  Utile car les sous-classes (ex: Sin, Cos, Log) doivent accéder/modifier la valeur.
	    // Pourquoi pas 'private' ? Si elle était private, les sous-classes ne pourraient pas y accéder directement.
	    // Pourquoi pas 'public' ? Public exposerait l'état interne à tout le monde (mauvaise encapsulation).
	    // Pourquoi pas 'final' ? Final empêcherait toute modification ultérieure ; or on veut parfois setter la valeur.
	    // Pourquoi pas 'static' ? Static partagerait la même valeur entre toutes les instances (inacceptable ici).
	  

	    // Constructeur pour initialiser la valeur a
	     public OperationUnaire(double a) {
	        this.a = a;
	    }
  
 /*
    Il n’est pas obligatoire de redéclarer une méthode dans une classe abstraite , si elle est déjà définie dans une interface.
	 La classe abstraite hérite automatiquement des signatures des méthodes de l’interface qu’elle implémente.
	     On redéfinit la méthode uniquement si l’on souhaite fournir une implémentation.
	     */ 
	   
	}


