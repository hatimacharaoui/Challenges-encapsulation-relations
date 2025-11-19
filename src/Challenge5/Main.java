package Challenge5;

public class Main {
    public static void main(String[] args) {

        Voiture voiture = new Voiture("234-634","BMW",2025);
        CarteGrise carteGrise = new CarteGrise(5432,"2025-06-12");
        voiture.lierCarteGrise(carteGrise);

        carteGrise.affichage();
    }
}
