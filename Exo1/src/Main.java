public class Main {
    public static void main(String[] args) {
        Personne p1 = new Personne();

        p1.initialiser("HH45634", "EL KIHEL", "Riyad", "elkihelriyad@gmail.com", 21);

        p1.afficherPersonne();

        Personne p2 = new Personne();
        p2.initialiser("HH64626", "Walter", "Junior", "WalterJr@gmail.com", 25);
        p2.afficherPersonne();
    }
}