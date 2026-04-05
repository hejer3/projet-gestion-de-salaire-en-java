package projet1;

class Vendeur extends Employe { 
private double chiffreAffaires; 
public Vendeur(String prenom, String nom, int age, String date, double ca) { 
super(prenom, nom, age, date); 
this.chiffreAffaires = ca; } 
@Override 
public double calculerSalaire() { 
return (0.2 * chiffreAffaires) + 1000; } 
@Override 
public String getNom() { 
return "Le vendeur " + super.getNom() ;}} 