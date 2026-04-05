package projet1;

class Manutentionnaire extends Employe { 
private int heures; 
public Manutentionnaire(String prenom, String nom, int age, String date, int heures) { 
super(prenom, nom, age, date); 
this.heures = heures;} 
@Override 
public double calculerSalaire() { 
return heures * 65;} 
@Override 
public String getNom() { 
return "Le manutentionnaire " + super.getNom() ; }} 
