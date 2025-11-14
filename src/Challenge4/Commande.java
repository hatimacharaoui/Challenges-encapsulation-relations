package Challenge4;

import java.util.ArrayList;
import java.util.List;

public class Commande {
    private int id;
    private List<Produit> produits;

    public Commande(int id) {
        this.id = id;
        this.produits = new ArrayList<>();
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public List<Produit> getProduits() {
        return produits;
    }

    public void setProduits(List<Produit> produits) {
        this.produits = produits;
    }

    void ajouterProduit(Produit p){
        this.produits.add(p);
    }
    void calculerTotal() {
        Double Totale = 0.0d;
        for (Produit prod : produits) {
            Totale = Totale + prod.PrixProduits();
        }
        System.out.println("Totale : "+Totale);
    }
}
