package tp6;
import java.util.*;
public class GestionNotes {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		HashMap<String, Double> notes = new HashMap<>();
		 Scanner scanner = new Scanner(System.in);
        // Ajouter plusieurs étudiants avec leurs notes
        notes.put("Ali", 15.5);
        notes.put("sara", 12.0);
        notes.put("alaa", 18.0);

        //  Afficher les notes
        System.out.println("Notes : " + notes);
        
     // Rechercher note 
        System.out.print("\nEntrez le nom de l'étudiant à rechercher : ");
        String nom = scanner.nextLine();
        
        if (notes.containsKey(nom)) {
            System.out.println("Note de " + nom + " : " + notes.get(nom));
        } else {
            System.out.println("Étudiant non trouvé !");
        }
        
        // 4. Modifier note 
        System.out.print("\nEntrez le nom de l'étudiant pour modifier sa note : ");
        
        String nomModif = scanner.nextLine();
        
        if (notes.containsKey(nomModif)) {
            System.out.print("Entrez la nouvelle note : ");
            double nouvelleNote = scanner.nextDouble();
            notes.put(nomModif, nouvelleNote);
            System.out.println("Note modifiée avec succès !");
        } else {
            System.out.println("Étudiant non trouvé !");
        }
        
        // 5. Supprimer étudiant
        System.out.print("\nEntrez le nom de l'étudiant à supprimer : ");
        String nomSuppr = scanner.nextLine();
        
        if (notes.containsKey(nomSuppr)) {
            notes.remove(nomSuppr);
            System.out.println("Étudiant supprimé !");
        } else {
            System.out.println("Étudiant non trouvé !");
        }
        // 6. Afficher... après modifications
        System.out.println("\n=== Liste mise à jour ===");
        for (Map.Entry<String, Double> entry : notes.entrySet()) {
            System.out.println(entry.getKey() + " : " + entry.getValue());
        }

        // 7. Calculer moyenne
        if (!notes.isEmpty()) {
            double somme = 0;
            for (double note : notes.values()) {
                somme += note;
            }
            double moyenne = somme / notes.size();
            System.out.printf("\nMoyenne générale de la classe : %.2f\n", moyenne);
        } else {
            System.out.println("\nAucun étudiant dans la liste.");
        }

        scanner.close();
    }    
}


