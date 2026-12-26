package Calculatrice;
import java.util.Scanner; // pour l'accéder de utiliser méthode Scanner


// Classe main
public class Calculatrice {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in); //Création du scanner pour lire les entrées utilisateur
        boolean continuer = true; // Variable pour contrôler la répétition du programme (until false)

     // Boucle principale : permet de relancer la calculatrice plusieurs fois
       
        while (continuer) {

            // Affichage du menu
            System.out.println("\n---♨️♨️♨️ Ma Calculatrice ♨️♨️♨---");
            System.out.println("Choisissez une opération :");
            System.out.println("1. Addition ✅");
            System.out.println("2. Soustraction ✅");
            System.out.println("3. Multiplication ✅");
            System.out.println("4. Division ✅");
            System.out.println("5. Sin ✅");
            System.out.println("6. Cos ✅");
            System.out.println("7. Log ✅");
            System.out.println("8. Exp ✅");
            System.out.println("9. Sqrt ✅");
            System.out.print("Votre choix selon le nombre d'opération: ");

            // Lecture du choix de l'utilisateur
            int choix = sc.nextInt();

            // Déclaration de l’opération (polymorphisme)
            CalculMath op = null;
            /*
            * La variable 'op' est une référence vers un objet de type CalculMath. Elle est initialisée à null pour indiquer qu’aucun objet n’a encore été créé.
           En Java, une variable de type objet ne peut pas contenir une valeur numérique comme 0, car elle stocke une référence et non une donnée primitive.
           La valeur null est la seule valeur possible pour représenter l'absence d'objet.
            */
          

            // Si l’opération est binaire (2 valeurs)
            if (choix >= 1 && choix <= 4) {  

                System.out.print("Entrez la première valeur : ");
                double a = sc.nextDouble(); 

                System.out.print("Entrez la deuxième valeur : ");
                double b= sc.nextDouble();

                // Choix de l'opération à créer
                switch (choix) {
                    case 1: op = new Addition(a, b); break;
                    case 2: op = new Soustraction(a, b); break;
                    case 3: op = new Multiplication(a, b); break;
                    case 4: op = new Division(a, b); break;
                }

            } 
            // Si l’opération est unaire (1 seule valeur)
            else if (choix >= 5 && choix <= 9) {

                System.out.print("Entrez la valeur : ");
                double a = sc.nextDouble();

                switch (choix) {
                    case 5: op = new Sin(a); break;
                    case 6: op = new Cos(a); break;
                    case 7: op = new Log(a); break;
                    case 8: op = new Expo(a); break;
                    case 9: op = new Sqrt(a); break;
                }

            } 
            // Si le choix est invalide
            else {
                System.out.println("Choix invalide !");
            }
            if (op != null) { // Resulalt 
                System.out.println("Résultat = " + op.Calculer());
            }

            // Demander à l'utilisateur s'il veut recommencer
            System.out.print("\nVoulez-vous continuer l'opération ? (oui / non) : ");
            String rep = sc.next(); // lire le choix de l'utilisateur (oui ou non)

            

/* On utilise rep.equalsIgnoreCase("oui") au lieu de '==' ou 'equals'.
// Pourquoi pas '==' ?
//   En Java, '==' compare uniquement les références des objets String,
//   pas le contenu. Donc deux chaînes identiques peuvent être différentes en mémoire.
// Pourquoi pas 'equals()' ?
//   equals() compare le contenu mais est sensible aux majuscules/minuscules.
//   Donc "oui" et "OUI" seraient considérés différents.
// equalsIgnoreCase() compare le contenu et ignore la casse,
  ce qui permet à l'utilisateur d'écrire "oui", "OUI" ou "Oui" sans problème.*/ 

            if (!rep.equalsIgnoreCase("oui")) {
                continuer = false; // Si l'utilisateur écrit non → sortir de la boucle
                System.out.println("Ma Calculatrice est éteinte.");
            }
        }
   
       
  // On ferme le scanner pour libérer les ressources associées à l'entrée clavier. Cela évite les fuites de mémoire et est une bonne pratique.
 

        sc.close();// Fermeture du scanner 
  
   }
    // Note : fermer le Scanner ferme aussi System.in, donc on ne pourra plus lire d'autres entrées après.
}      
       
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        
