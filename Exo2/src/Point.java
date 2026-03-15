public class Point {

    private char nom;
    private double abscisse;

    public void initialiser(char nom, double abscisse) {
        this.nom = nom;
        this.abscisse = abscisse;
    }
    public void initialiser2(Point objet){
        this.nom = objet.nom;
        this.abscisse = objet.abscisse;
    }
    public void affiche() {
        System.out.println("Nom du point : " + nom);
        System.out.println("Abscisse : " + abscisse);
    }
    public void setAbscisse(int facteur ) {
        this.abscisse += facteur;
    }

}