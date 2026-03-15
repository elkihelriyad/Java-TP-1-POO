public class Personne {
    String CIN;
    String nom;
    String prenom;
    String email;
    int age;

    public void initialiser(String CIN, String nom, String prenom, String email, int age) {
        this.CIN = CIN;
        this.nom = nom;
        this.prenom = prenom;
        this.email = email;
        this.age = age;
    }
    public void afficherPersonne() {
        System.out.println("CIN : " + CIN);
        System.out.println("Nom : " + nom);
        System.out.println("Prénom : " + prenom);
        System.out.println("Email : " + email);
        System.out.println("Age : " + age);
    }
}
