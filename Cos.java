package Calculatrice;

public class Cos extends OperationUnaire {

 // Constructeur : reçoit l’angle en degrés et l’envoie à la classe mére
 // via super(a) afin d’initialiser l’attribut hérité.
 public Cos(double a) {
     super(a);
 }
 @Override
 public double Calculer() {

     // Math.cos() travaille avec des angles en radians.
     // Math.toRadians(a) convertit les degrés en radians.
     return Math.cos(Math.toRadians(a));
  }
}