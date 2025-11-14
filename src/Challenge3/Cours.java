package Challenge3;

import java.util.ArrayList;
import java.util.List;

public class Cours {
    private int id;
    private String titre;
    private List<Etudiant> inscrits;

    public Cours(int id,String titre){
        this.id = id;
        this.titre = titre;
        this.inscrits = new ArrayList<>();
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getTitre() {
        return titre;
    }

    public void setTitre(String titre) {
        this.titre = titre;
    }

    public List<Etudiant> getInscrits() {
        return inscrits;
    }

    public void setInscrits(List<Etudiant> inscrits) {
        this.inscrits = inscrits;
    }
    void ajouterEtudiant(Etudiant e){
        this.inscrits.add(e);
    }
    void afficherEtudiant(){
        System.out.println("Liste des Etudiants : ");
        for (Etudiant etud : inscrits){
            System.out.println("l'id : "+etud.getId()+", Nom : "+etud.getNom());
        }
    }
}
