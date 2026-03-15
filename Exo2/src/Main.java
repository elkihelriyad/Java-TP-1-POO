public class Main {
    public static void main(String[] args) {
        Point p1=new Point();
        p1.initialiser('A',5);
        Point p2=new Point();
        p2.initialiser2(p1);
        p1.affiche();
        p2.setAbscisse(10);
        p2.affiche();
    }
}