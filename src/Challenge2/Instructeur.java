package Challenge2;

import java.util.ArrayList;
import java.util.List;

public class Instructeur {
    private int id;
    private String nom;
    private String specialisation;
    private List<Cours> coursEnseignes;

    public Instructeur(int id,String nom,String specialisation){
        this.id = id;
        this.nom = nom;
        this.specialisation = specialisation;
        this.coursEnseignes = new ArrayList<>();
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

    public String getSpecialisation() {
        return specialisation;
    }

    public void setSpecialisation(String specialisation) {
        this.specialisation = specialisation;
    }

    public List<Cours> getCoursEnseignes() {
        return coursEnseignes;
    }

    public void setCoursEnseignes(List<Cours> coursEnseignes) {
        this.coursEnseignes = coursEnseignes;
    }

    void ajouterCours(Cours c){
        coursEnseignes.add(c);
    }
    void afficherCours(){
        for (Cours cour : coursEnseignes){
            System.out.println("L'id : "+cour.getId()+", le titre : "+cour.getTitre()+", la description : "+cour.getDescription());
        }
    }
}
