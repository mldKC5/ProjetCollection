package metier;

public class Service {
    private String libelle;

    public String getLibelle() {
        return libelle;
    }

    public void setLibelle(String libelle) {
        this.libelle = libelle;
    }

    public Service( String libelle) {
        setLibelle(libelle);
    }
}
