package projet1;

class ManutARisque extends Manutentionnaire implements Risque { 
public ManutARisque(String prenom, String nom, int age, String date, int heures) { 
super(prenom, nom, age, date, heures);} 
@Override 
public double calculerSalaire() { 
return super.calculerSalaire() + PRIME ;}}