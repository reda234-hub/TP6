package partie2;
import java.util.LinkedList;
import java.util.Deque;
import java.util.Iterator;

public class GestionFilledattente {
    public static void main(String[] args) {
       
        Deque<Filledattente> fileAttente = new LinkedList<>();

        fileAttente.addLast(new Filledattente(1, "Ahmed"));
        fileAttente.addLast(new Filledattente(2, "Sara"));
        fileAttente.addLast(new Filledattente(3, "Omar"));
        
        Iterator<Filledattente> it = fileAttente.iterator();
        while (it.hasNext()) {
            System.out.println(it.next());
        }

     
        if (!fileAttente.isEmpty()) {
        	Filledattente servi = fileAttente.removeFirst();
            System.out.println("le client est servi  " + servi);
        }
        
        fileAttente.addLast(new Filledattente(4, "Fatima"));
        System.out.println("اle client est ajoute ");

     
        if (!fileAttente.isEmpty()) {
            System.out.println("le client en tete de file" + fileAttente.getFirst());
        }
    }
}
