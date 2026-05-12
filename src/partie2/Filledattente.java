package partie2;
public class Filledattente {
    private int numero;
    private String nom;

    public Filledattente(int numero, String nom) {
        this.numero = numero;
        this.nom = nom;
    }

   
    public String toString() {
        return "Client [N°=" + numero + ", Nom=" + nom + "]";
    }
}