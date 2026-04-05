package projet1;

class TechnARisque extends Technicien implements Risque { 
public TechnARisque(String prenom, String nom, int age, String date, int unites) { 
super(prenom, nom, age, date, unites);} 
@Override 
public double calculerSalaire() { 
return super.calculerSalaire() + PRIME ;}}