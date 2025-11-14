package Challenge4;

public class Produit {
    private String nom;
    private Double prixUnitaire;
    private int quantite;

    public Produit(Double prixUnitaire, String nom, int quantite) {
        this.prixUnitaire = prixUnitaire;
        this.nom = nom;
        this.quantite = quantite;
    }

    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public Double getPrixUnitaire() {
        return prixUnitaire;
    }

    public void setPrixUnitaire(Double prixUnitaire) {
        this.prixUnitaire = prixUnitaire;
    }

    public int getQuantite() {
        return quantite;
    }

    public void setQuantite(int quantite) {
        this.quantite = quantite;
    }
    Double PrixProduits(){
        return prixUnitaire * quantite ;
    }
}
