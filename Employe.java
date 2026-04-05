package projet1;
abstract class Employe {  
private String nom;  
private String prenom; 
private int age;  
private String dateEntree;  
public Employe(String prenom, String nom, int age, String dateEntree) {  
this.prenom = prenom;  
this.nom = nom;  
this.age = age;  
this.dateEntree = dateEntree; }  
public abstract double calculerSalaire();  
public String getNom() { return "L'employé " + prenom + " " + nom ; } } 
