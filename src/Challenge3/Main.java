package Challenge3;

public class Main {
    public static void main(String[] args) {
        Etudiant etudiant1 = new Etudiant(1,"hatim");
        Etudiant etudiant2 = new Etudiant(2,"ahmad");
        Etudiant etudiant3 = new Etudiant(3,"mohammad");
        Cours cours1 = new Cours(1,"Informatique");
        Cours cours2 = new Cours(2,"maths");
        Cours cours3 = new Cours(3,"réseau");
        etudiant1.inscrire(cours1);
        etudiant1.inscrire(cours2);
        etudiant1.inscrire(cours3);
        cours1.ajouterEtudiant(etudiant1);
        cours1.ajouterEtudiant(etudiant2);
        cours1.ajouterEtudiant(etudiant3);

        etudiant1.afficherCours();
        cours1.afficherEtudiant();

    }
    }
