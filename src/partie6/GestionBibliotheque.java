package partie6;

import java.util.*;

public class GestionBibliotheque {
  
    private List<Livre> listeLivres = new ArrayList<>();

   
    private Set<String> categories = new HashSet<>();

     
    private Map<String, Livre> emprunts = new HashMap<>();

    
    public void ajouterLivre(Livre l, String cat) {
        listeLivres.add(l);
        categories.add(cat);
    }

   
    public void rechercherLivre(String titre) {
        for (Livre l : listeLivres) {
            if (l.getTitre().equalsIgnoreCase(titre)) {
                System.out.println("le livre est trouve " + l);
                return; 
            }
        }
        System.out.println("le livre n est pas trouve");
    }

    public void supprimerLivre(String isbn) {
        Iterator<Livre> it = listeLivres.iterator();
        while (it.hasNext()) {
            if (it.next().getIsbn().equals(isbn)) {
                it.remove();
                System.out.println("le livre est supprime" + isbn);
            }
        }
    }

    
    public void genererRapport() {
       
        System.out.println("le nombre des livres" + listeLivres.size());
        System.out.println("اles categories valable" + categories);
 
        for (Map.Entry<String, Livre> entry : emprunts.entrySet()) {
            System.out.println("l etudiant" + entry.getKey() + " emprunte : " + entry.getValue().getTitre());
        }
    }

    public static void main(String[] args) {
        GestionBibliotheque biblio = new GestionBibliotheque();
        
        Livre l1 = new Livre("101", "Java Programming", "Ahmed", 2024);
        Livre l2 = new Livre("102", "Python Basics", "Sara", 2023);
        
        biblio.ajouterLivre(l1, "Informatique");
        biblio.ajouterLivre(l2, "Informatique"); 
        
       
        biblio.emprunts.put("Reda Tizliouine", l1);
        
        biblio.genererRapport();
    }
}
