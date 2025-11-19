package Challenge5;

public class Voiture {
    private String immatriculation;
    private String marque;
    private int modele;

    public Voiture(String immatriculation, String marque, int modele) {
        this.immatriculation = immatriculation;
        this.marque = marque;
        this.modele = modele;
    }

    public String getImmatriculation() {
        return immatriculation;
    }

    public void setImmatriculation(String immatriculation) {
        this.immatriculation = immatriculation;
    }

    public String getMarque() {
        return marque;
    }

    public void setMarque(String marque) {
        this.marque = marque;
    }

    public int getModele() {
        return modele;
    }

    public void setModele(int modele) {
        this.modele = modele;
    }
    void lierCarteGrise(CarteGrise c){
        c.setProprietaire(this);
    }
}
