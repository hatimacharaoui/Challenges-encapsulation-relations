package Challenge2;

public class Main {
    public static void main(String[] args) {

        Instructeur inst = new Instructeur(1,"hatim","Info");
        Cours cours1 = new Cours(1,"Informatique","developpement informatique");
        Cours cours2 = new Cours(2,"Réseau","réseau informatique");
        Cours cours3 = new Cours(3,"IA","l'intelligence artificielle");
        inst.ajouterCours(cours1);
        inst.ajouterCours(cours2);
        inst.ajouterCours(cours3);
        inst.afficherCours();




    }
}