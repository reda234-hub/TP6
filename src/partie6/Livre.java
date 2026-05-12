package partie6;
class Livre {
    private String isbn, titre, auteur;
    private double annee; 

    public Livre(String isbn, String titre, String auteur, double annee) {
        this.isbn = isbn; 
        this.titre = titre; 
        this.auteur = auteur; 
        this.annee = annee;
    }

    public String getIsbn() { return isbn; }
    public String getTitre() { return titre; }

  
    public String toString() {
        return "Livre [ISBN=" + isbn + ", Titre=" + titre + ", Auteur=" + auteur + "]";
    }
}