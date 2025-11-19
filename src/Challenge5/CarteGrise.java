package Challenge5;

public class CarteGrise {
    private int numero;
    private Voiture proprietaire;
    private String dateEmission;

    public CarteGrise(int numero, String dateEmission) {
        this.numero = numero;
        this.dateEmission = dateEmission;
        this.proprietaire = proprietaire;
    }

    public int getNumero() {
        return numero;
    }

    public void setNumero(int numero) {
        this.numero = numero;
    }

    public String getDateEmission() {
        return dateEmission;
    }

    public void setDateEmission(String dateEmission) {
        this.dateEmission = dateEmission;
    }

    public Voiture getProprietaire() {
        return proprietaire;
    }

    public void setProprietaire(Voiture proprietaire) {
        this.proprietaire = proprietaire;
    }

    public void affichage(){
        System.out.println("numero : "+getNumero());
        System.out.println("proprietaire : "+getProprietaire().getImmatriculation());
        System.out.println("dateEmission : "+getDateEmission());
    }

}
