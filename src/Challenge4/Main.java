package Challenge4;

public class Main {
    public static void main(String[] args) {
        Produit produit1 = new Produit(30.99,"chaise",30);
        Produit produit2 = new Produit(70.99,"bureau",20);
        Produit produit3 = new Produit(60.99,"table",10);
        Commande commande1 = new Commande(1);

        commande1.ajouterProduit(produit1);
        commande1.ajouterProduit(produit2);
        commande1.ajouterProduit(produit3);
        commande1.calculerTotal();



    }
    }
