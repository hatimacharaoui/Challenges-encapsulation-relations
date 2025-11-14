package Challenge2;

public class Cours {
    int id;
    String titre;
    String description;

    public Cours(int id,String titre,String description){
        this.id = id;
        this.titre = titre;
        this.description = description;
    }
    public int getId(){
        return id;
    }
    public void setId(int id){
        this.id = id;
    }

    public String getTitre() {
        return titre;
    }

    public void setTitre(String titre) {
        this.titre = titre;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }
}
