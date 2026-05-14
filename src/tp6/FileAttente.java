package tp6;
import java.util.LinkedList;
import java.util.Scanner;
public class FileAttente {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		LinkedList<Client> file = new LinkedList<>();
		 Scanner sc = new Scanner(System.in);
        //  Ajouter 
        file.add(new Client(1, "Ali"));
        file.add(new Client(2, "Sara"));
        file.add(new Client(3, "Yassine"));

        // Afficher
        //System.out.println("File des clients :");
        //for (Client c : file) {
          //  System.out.println(c);
        //}
        System.out.println("File d'attente : " + file);

        // Servir 
        Client servi = file.removeFirst();
        System.out.println("\nClient servi : " + servi);

        //nouveau client
        System.out.print("Entrer le numéro du client : ");
        int num = sc.nextInt();

        sc.nextLine(); 

        System.out.print("Entrer le nom du client : ");
        String nom = sc.nextLine();
        // Ajouter le nouveau client
        file.addLast(new Client(num, nom));
        //Afficher..en tête
        System.out.println("\nClient en tête : " + file.getFirst());

        // Affi final
        //System.out.println("\nNouvelle file :");
        //for (Client c : file) {
          //  System.out.println(c);
        //}
        System.out.println("File d'attente : " + file);
	}

}
