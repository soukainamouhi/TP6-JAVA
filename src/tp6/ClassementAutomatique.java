package tp6;
import java.util.*;
public class ClassementAutomatique {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		TreeMap<Integer, String> etudiants = new TreeMap<>();

        //  Ajouter
        etudiants.put(105, "ali");
        etudiants.put(99, "Imane");
        etudiants.put(110, "Omar");
        etudiants.put(101, "Fatima");

        // Treemap stock les elements tres automatiquement selon la cle 
        System.out.println("Étudiants triés par numéro : " + etudiants);

        // 4. Premier et dernier étudiant
        System.out.println("Premier : " + etudiants.firstEntry());
        System.out.println("Dernier : " + etudiants.lastEntry());

        // Extraire 
        SortedMap<Integer, String> superieurs = etudiants.tailMap(101);
        System.out.println("Numéros > 100 : " + superieurs);
	}

}
