public class Main {
    public static void main(String[] args) {
        // Création des livres
        Livre livre1 = new Livre("1984", "George Orwell", 328);
        Livre livre2 = new Livre("La Boîte à merveilles", "Ahmed Sefrioui", 256 , 60);
        Livre livre3 = new Livre("Les Misérables", "Victor Hugo", 1200);

        // Fixer le prix de livre1
        livre1.setPrix(20.0); // prix fixé avec succès
        livre1.setPrix(25.0); // tentative échouée, affichera un message d'erreur

        // Comparer livre1 et livre2
        int comparaison = livre1.compare(livre2);
        if (comparaison == 0) {
            System.out.println("livre1 et livre2 ont le même nombre de pages.");
        } else if (comparaison == 1) {
            System.out.println("livre1 a plus de pages que livre2.");
        } else {
            System.out.println("livre1 a moins de pages que livre2.");
        }

        // Afficher les informations des livres
        System.out.println("\n--- Infos livres ---");
        System.out.println(livre1);
        System.out.println(livre2);
        System.out.println(livre3);

        // Créer une étagère pouvant contenir 3 livres
        Etagere etagere = new Etagere(3);

        // Ajouter les livres sur l'étagère
        etagere.ajouter(livre1);
        etagere.ajouter(livre2);
        etagere.ajouter(livre3);

        // Afficher le contenu de l'étagère
        System.out.println("\n--- Contenu de l'étagère ---");
        for (int i = 1; i <= etagere.getNbLivres(); i++) {
            Livre l = etagere.getLivre(i);
            System.out.println(i + ". " + l.getTitre() + " - " + l.getAuteur());
        }

        // Récupérer un livre par position
        Livre livrePosition2 = etagere.getLivre(2);
        System.out.println("\nLivre à la position 2 : " + livrePosition2.getTitre() + " - " + livrePosition2.getAuteur());

        // Chercher un livre par titre et auteur
        int pos = etagere.chercher("1984", "George Orwell");
        if (pos != 0) {
            System.out.println("Le livre '1984' se trouve à la position : " + pos);
        } else {
            System.out.println("Le livre '1984' n'est pas sur l'étagère.");
        }

        // Supprimer le livre à la position 2
        etagere.supprimer(2);
        System.out.println("\n--- Contenu de l'étagère après suppression ---");
        for (int i = 1; i <= etagere.getNbLivres(); i++) {
            Livre l = etagere.getLivre(i);
            System.out.println(i + ". " + l.getTitre() + " - " + l.getAuteur());
        }

        // Essayer d'ajouter un livre supplémentaire dans une étagère potentiellement pleine
        Livre livre4 = new Livre("Harry Potter", "J.K. Rowling", 450);
        etagere.ajouter(livre4); // affichera une erreur si l'étagère est pleine
    }
}