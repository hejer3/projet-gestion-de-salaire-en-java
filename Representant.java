package projet1;

class Representant extends Employe { 
private double chiffreAffaires; 
public Representant(String prenom, String nom, int age, String date, double ca) { 
super(prenom, nom, age, date); 
this.chiffreAffaires = ca ;} 
@Override 
public double calculerSalaire() { 
return (0.2 * chiffreAffaires) + 2000; } 
@Override 
public String getNom() { 
return "Le représentant " + super.getNom();}} 