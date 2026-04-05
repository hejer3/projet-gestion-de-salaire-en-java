package projet1;

class Salaires { 
    public static void main(String[] args) { 
        Personnel p = new Personnel(); 
        p.ajouterEmploye(new Vendeur("Yassine", "Mansouri", 34, "2015", 45000)); 
        p.ajouterEmploye(new Representant("Amine", "Tazi", 29, "2020", 30000)); 
        p.ajouterEmploye(new Technicien("Khadija", "El Amrani", 26, "2022", 1200)); 
        p.ajouterEmploye(new Manutentionnaire("Omar", "Bennani", 41, "2010", 180)); 
        p.ajouterEmploye(new TechnARisque("Siham", "Rami", 28, "2021", 1000)); 
        p.ajouterEmploye(new ManutARisque("Ali", "Zouhair", 35, "2018", 160)); 
        System.out.println("--- Détails des Salaires du Personnel ---");
        p.afficherSalaires(); 
        System.out.println("------------------------------------------");
        System.out.println("Le salaire moyen dans l'entreprise est de : " + p.salaireMoyen() + " dhs."); 
    } 
}