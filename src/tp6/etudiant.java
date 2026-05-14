package tp6;
public class etudiant {
	int  id ;
	String  nom;
	double moyenne ;
	
	public etudiant(int id ,String nom,double moyenne) {
		this.id=id;
		this.nom=nom;
		this.moyenne=moyenne ;	
	}
	 public int getId() {
	        return id;
	    }

	    public String getNom() {
	        return nom;
	    }

	    public double getMoyenne() {
	        return moyenne;
	    }

	    @Override
	    public String toString() {
	        return "ID : " + id +
	               "  Nom : " + nom +
	               "  Moyenne : " + moyenne;
	    }
}
