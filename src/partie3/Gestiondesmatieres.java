package partie3;
import java.util.HashSet;
import java.util.TreeSet;
import java.util.Set;
import java.util.Iterator;

public class Gestiondesmatieres {
    public static void main(String[] args) {
       
        Set<String> matieres = new HashSet<>();
        matieres.add("Java");
        matieres.add("Python");
        matieres.add("PHP");
        matieres.add("C++");

        
        matieres.add("Java"); 

        System.out.println(matieres); 

        TreeSet<String> matieresTriees = new TreeSet<>(matieres);

    
    
       
        Iterator<String> it = matieresTriees.iterator();
        while (it.hasNext()) {
            System.out.println(it.next());
        }
    }
}