package partie1;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;

public class GestionEtudiant {
    public static void main(String[] args) {
        ArrayList<Etudiant> listeEtudiants = new ArrayList<>();

        listeEtudiants.add(new Etudiant(1, "Reda", 15.5));
        listeEtudiants.add(new Etudiant(2, "Ilyas", 12.0));
        listeEtudiants.add(new Etudiant(3, "Brahim", 18.25));
        listeEtudiants.add(new Etudiant(4, "Smlali", 14.75));
        listeEtudiants.add(new Etudiant(5, "Yassine", 10.5));

        System.out.println("Liste complète des étudiants");
        for (Etudiant e : listeEtudiants) {
            System.out.println(e);
        }
        String nomRecherche = "Ilyas";
        System.out.println(" Recherche de : " + nomRecherche);
        for (Etudiant e : listeEtudiants) {
            if (e.getNom().equalsIgnoreCase(nomRecherche)) {
                System.out.println("Trouvé : " + e);
            }
        }
        Iterator<Etudiant> it = listeEtudiants.iterator(); 
        while (it.hasNext()) {
            if (it.next().getId() == 4) { 
                it.remove(); 
                System.out.println("l etudiant numero 4 est supprimer");
            }
        }
        
        Collections.sort(listeEtudiants, new Comparator<Etudiant>() {
         
            public int compare(Etudiant e1, Etudiant e2) {
             
                return Double.compare(e1.getMoyenne(), e2.getMoyenne());
            }
        });

        for (Etudiant e : listeEtudiants) System.out.println(e);
        if (!listeEtudiants.isEmpty()) {
            
            Etudiant top = listeEtudiants.get(listeEtudiants.size() - 1);
            System.out.println("le meillieure etudiant " + top);
        }
    }
}
