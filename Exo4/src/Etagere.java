public class Etagere {
    private Livre[] livres;
    private int compteur; // nombre de livres actuellement sur l'étagère

    public Etagere(int capacite) {
        livres = new Livre[capacite];
        compteur = 0;
    }

    // Nombre maximum de livres
    public int getCapacite() {
        return livres.length;
    }

    // Nombre de livres présents
    public int getNbLivres() {
        return compteur;
    }

    // Ajouter un livre
    public void ajouter(Livre l) {
        if (compteur < livres.length) {
            livres[compteur] = l;
            compteur++;
        } else {
            System.out.println("Erreur : l'étagère est pleine.");
        }
    }

    // Récupérer un livre par position (position commence à 1)
    public Livre getLivre(int position) {
        if (position >= 1 && position <= compteur) {
            return livres[position - 1];
        } else {
            System.out.println("Erreur : position invalide.");
            return null;
        }
    }

    // Chercher un livre par titre et auteur
    public int chercher(String titre, String auteur) {
        for (int i = 0; i < compteur; i++) {
            if (livres[i].getTitre().equals(titre) && livres[i].getAuteur().equals(auteur)) {
                return i + 1; // retourne la position à partir de 1
            }
        }
        return 0; // pas trouvé
    }

    // Supprimer un livre par position
    public void supprimer(int position) {
        if (position >= 1 && position <= compteur) {
            for (int i = position - 1; i < compteur - 1; i++) {
                livres[i] = livres[i + 1];
            }
            livres[compteur - 1] = null;
            compteur--;
        } else {
            System.out.println("Erreur : position invalide.");
        }
    }
}
