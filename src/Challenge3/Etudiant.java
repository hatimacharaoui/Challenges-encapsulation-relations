package Challenge3;

import java.util.ArrayList;
import java.util.List;

public class Etudiant {
    private int id;
    private String nom;
    private List<Cours> coursSuivis;

    public Etudiant(int id, String nom){
        this.id = id;
        this.nom = nom;
        this.coursSuivis = new ArrayList<>();
    }
    public int getId(){
        return id;
    }
    public void setId(int id){
        this.id = id;
    }

    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public List<Cours> getCoursSuivis() {
        return coursSuivis;
    }

    public void setCoursSuivis(List<Cours> coursSuivis) {
        this.coursSuivis = coursSuivis;
    }
    void inscrire(Cours c){
        c.ajouterEtudiant(this);
        this.coursSuivis.add(c);

    }
    void afficherCours(){
        System.out.println("Liste des Cours : ");
        for (Cours cour : coursSuivis){
        System.out.println("l'id : "+cour.getId()+", le titre : "+cour.getTitre());
    }}
}
