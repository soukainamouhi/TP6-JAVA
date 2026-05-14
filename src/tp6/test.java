package tp6;
import java.util.ArrayList;
import java.util.Scanner; 
import java.util.Collections;
import java.util.Comparator;
public class test {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		ArrayList<etudiant> liste = new ArrayList<>();

        
        liste.add(new etudiant(1, "Ali", 20));
        liste.add(new etudiant(2, "Sara", 18));
        liste.add(new etudiant(3, "Yassine", 11));
        liste.add(new etudiant(4, "Lina", 19));
        liste.add(new etudiant(5, "Amine", 2));
	
        System.out.println("Liste des étudiants :");
		for (etudiant e :liste ){
	 System.out.println(e);
	}
	//chercher
		Scanner sc = new Scanner(System.in);
		System.out.print("Entrer le nom à rechercher : ");
		String nomRecherche = sc.nextLine();

		boolean trouve = false;

		for (int i = 0; i < liste.size(); i++) {

		    if (liste.get(i).getNom().equalsIgnoreCase(nomRecherche)) {

		        System.out.println("Etudiant trouvé : ");
		        System.out.println(liste.get(i));

		        trouve = true;

		        break;
		    }
		}

		if (trouve == false) {

		    System.out.println("Aucun étudiant trouvé.");
		}
		//supp
        System.out.print("Entrer l'id à supprimer : ");
        int idSupp = sc.nextInt();
        boolean trv = false;
        for (int i = 0; i < liste.size(); i++) {

            if (liste.get(i).getId() == idSupp) {

                liste.remove(i);

                System.out.println("Etudiant supprimé.");   
                trv = true;

		        break;
		    }
		}

		if (trv == false) {

		    System.out.println("Aucun ID trouvé.");
		} 
    
     // Affichage après suppression
        System.out.println("\n=== Liste après suppression ===");
        for (etudiant e : liste) {
            System.out.println(e);
        }
        //Trier
        for (int i = 0; i < liste.size(); i++) {

            for (int j = i + 1; j < liste.size(); j++) {

                if (liste.get(i).getMoyenne() > liste.get(j).getMoyenne()) {

                    etudiant temp = liste.get(i);

                    liste.set(i, liste.get(j));

                    liste.set(j, temp);
                }
            }
        }
        System.out.println("=== Liste triée ===");

        for (int i = 0; i < liste.size(); i++) {

            System.out.println(liste.get(i));
        }
	
	//meilleure moyenne
        etudiant meilleur = liste.get(0);

        for (int i = 1; i < liste.size(); i++) {

            if (liste.get(i).getMoyenne() > meilleur.getMoyenne()) {

                meilleur = liste.get(i);
            }
        }
        System.out.println("=== Meilleure moyenne ===");

        System.out.println(meilleur);
	
	
	
	
	}
	
}       
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
 

