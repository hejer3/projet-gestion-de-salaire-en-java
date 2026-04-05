package projet1;

import java.util.ArrayList;  
class Personnel {  
private ArrayList<Employe> staff = new ArrayList<>();  
public void ajouterEmploye(Employe e) {  
staff.add(e); }  
public void afficherSalaires() {  
for (Employe e : staff) {  
System.out.println(e.getNom() + " gagne " + e.calculerSalaire() + " dhs.");  } } 
public double salaireMoyen() {  
if (staff.isEmpty()) 
return 0;  
double total = 0;  
for (Employe e : staff) { 
total += e.calculerSalaire(); }  
return total / staff.size(); }} 