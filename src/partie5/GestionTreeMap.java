package partie5;
import java.util.TreeMap;
import java.util.Map;
import java.util.SortedMap;

public class GestionTreeMap {
    public static void main(String[] args) {
    	
        TreeMap<Integer, String> etudiants = new TreeMap<>();

    
        etudiants.put(105, "Reda");
        etudiants.put(101, "Ilyas");
        etudiants.put(110, "Brahim");
        etudiants.put(95, "Smlali");

     
        for (Map.Entry<Integer, String> entry : etudiants.entrySet()) {
            System.out.println("Id: " + entry.getKey() + " | Nom: " + entry.getValue());
        }

       
        System.out.println("le premier etudiant" + etudiants.firstEntry());
        System.out.println("le dernier etudiant" + etudiants.lastEntry());

        SortedMap<Integer, String> etudiantsSup100 = etudiants.tailMap(101);
        System.out.println(etudiantsSup100);
    }
}