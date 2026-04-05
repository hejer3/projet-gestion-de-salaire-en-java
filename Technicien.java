package projet1;

class Technicien extends Employe { 
private int unites; 
public Technicien(String prenom, String nom, int age, String date, int unites) { 
super(prenom, nom, age, date); 
this.unites = unites;} 
@Override 
public double calculerSalaire() { 
return unites * 5; } 
@Override 
public String getNom() { 
return "Le technicien " + super.getNom() ; }} 