package Challenge1;

import java.util.Date;

public class Passeport {
    int numero;
    String nationalite;
    Date dateExpiration;

    public Passeport(String nationalite, int numero, Date dateExpiration) {
        this.nationalite = nationalite;
        this.numero = numero;
        this.dateExpiration = dateExpiration;
    }

    public int getNumero() {
        return numero;
    }

    public void setNumero(int numero) {
        this.numero = numero;
    }

    public String getNationalite() {
        return nationalite;
    }

    public void setNationalite(String nationalite) {
        this.nationalite = nationalite;
    }

    public Date getDateExpiration() {
        return dateExpiration;
    }

    public void setDateExpiration(Date dateExpiration) {
        this.dateExpiration = dateExpiration;
    }
    void afficherInfo(){
        System.out.println("numero : "+getNumero());
        System.out.println("nationalite : "+getNationalite());
        System.out.println("date d'expiration : "+getDateExpiration());
    }
}
