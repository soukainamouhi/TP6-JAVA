package tp6;

public class Client {
	   int numero;
	    String nom;

	    public Client(int numero, String nom) {
	        this.numero = numero;
	        this.nom = nom;
	    }

	    public String toString() {
	        return "Numéro : " + numero + " | Nom : " + nom;
	    }
}
