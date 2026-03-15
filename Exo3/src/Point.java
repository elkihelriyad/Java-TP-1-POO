public class Point {

    private char nom;
    private double abscisse;
    Point(char nom, double abscisse) {
        this.nom=nom;
        this.abscisse=abscisse;
    }
    public void affiche() {
        System.out.println("Nom du point : " + nom);
        System.out.println("Abscisse : " + abscisse);
    }
    public void setAbscisse(int facteur ) {
        this.abscisse += facteur;
    }

}
