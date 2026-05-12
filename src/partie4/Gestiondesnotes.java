package partie4;
import java.util.HashMap;
import java.util.Map;

public class Gestiondesnotes {
    public static void main(String[] args) {
        
        HashMap<String, Double> notesEtudiants = new HashMap<>();

      
        notesEtudiants.put("Reda", 16.5);
        notesEtudiants.put("Ilyas", 14.0);
        notesEtudiants.put("Brahim", 15.0);
        notesEtudiants.put("Smlali", 12.5);

        
        for (Map.Entry<String, Double> entry : notesEtudiants.entrySet()) {
            System.out.println("Etudiant: " + entry.getKey() + " | Note: " + entry.getValue());
        }

       
        String searchName = "Reda";
        if (notesEtudiants.containsKey(searchName)) {
            System.out.println("\nنقطة " + searchName + " هي: " + notesEtudiants.get(searchName));
        }

        notesEtudiants.put("Ilyas", 15.5);
        System.out.println("la note est modifiable");

       
        notesEtudiants.remove("Smlali");
        System.out.println("Smlali est supprime");

      
        double somme = 0;
        for (double note : notesEtudiants.values()) {
            somme += note;
        }
        double moyenneGenerale = somme / notesEtudiants.size();
        System.out.println("la moyenne generale est  " + moyenneGenerale);
    }
}