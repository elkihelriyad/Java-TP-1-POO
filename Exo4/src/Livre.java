public class Livre {
    private String titre;
    private String auteur;
    private double prix;
    private int nbrPages;
    boolean prixFixe;

    // Premier constructeur : sans prix
    public Livre(String titre, String auteur, int nbrPages) {
        this.titre = titre;
        this.auteur = auteur;
        this.nbrPages = nbrPages;
        this.prix = -1; // prix non encore donné
        this.prixFixe = false;
    }

    // Deuxième constructeur : avec prix
    public Livre(String titre, String auteur, int nbrPages, double prix) {
        this.titre = titre;
        this.auteur = auteur;
        this.nbrPages = nbrPages;
        this.prix = prix;
        this.prixFixe = true;
    }
    //GET
    public String getTitre() {
        return titre;
    }
    public String getAuteur() {
        return auteur;
    }
    public int getNbrpages() {
        return nbrPages;
    }
    public double getPrix() {
        return prix;
    }
    //Set
    public void setPrix(double prix) {
        if (prixFixe) {
            System.out.println("Erreur : le prix a déjà été fixé et ne peut plus être modifié.");
        } else {
            this.prix = (double) prix;
            this.prixFixe = true;
        }
    }
    public void setTitre(String titre) {
        this.titre = titre;
    }
    public void setAuteur(String auteur) {
        this.auteur = auteur;
    }
    public void setNbrpages(int nbrpages) {
        this.nbrPages = nbrpages;
    }
    //tostring
    public String toString() {
        String description = "Titre: " + titre + ", Auteur: " + auteur + ", Prix: ";
        if (prix == -1) {
            description += "Prix pas encore donné";
        } else {
            description += prix;
        }
        return description;
    }

    public boolean prixEstFixe() {
        return prixFixe;
    }
    public int compare(Livre L1) {
        if (this.nbrPages == L1.nbrPages){
            return 0;
        }
        else if (this.nbrPages > L1.nbrPages) {
            return 1;
        }
        else {
            return -1;
        }
    }
}
