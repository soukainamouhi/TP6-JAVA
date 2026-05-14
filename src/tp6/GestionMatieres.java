package tp6;
import java.util.*;
public class GestionMatieres {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		 HashSet<String> matieres = new HashSet<>();

	        // 1. Ajouter plusieurs matières
	        matieres.add("Maths");
	        matieres.add("Physique");
	        matieres.add("Informatique");
	        matieres.add("Maths"); // doublon

	        // 2. Vérifier qu'aucun doublon n'existe
	        //HashSet sans doublons

	        // 3. Afficher les matières
	        for (String m : matieres) System.out.println("- " + m);

	        // 4. Copier dans un TreeSet
	        TreeSet<String> matieresTriees = new TreeSet<>(matieres);

	        // 5. Afficher triées par ordre alphabétique
	        System.out.println("\nMatières triées : " + matieresTriees);
	    }
	}


