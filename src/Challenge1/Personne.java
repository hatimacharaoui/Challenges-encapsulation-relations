package Challenge1;

public class Personne {
    String nom;
    int age;
    Passeport passeport;

    public Personne(String nom, Passeport passeport, int age) {
        this.nom = nom;
        this.passeport = passeport;
        this.age = age;
    }

    public Passeport getPasseport() {
        return passeport;
    }

    public void setPasseport(Passeport passeport) {
        this.passeport = passeport;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    void afficherInfo(){
        System.out.println("Nom : "+getNom());
        System.out.println("Age : "+getAge());
        passeport.afficherInfo();
    }
    void assignerPasseport(Passeport p){
        setPasseport(p);
    }
}
