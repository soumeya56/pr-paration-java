package model;

public class Etudiant {

	private String nom;
	private int age;
	private double moyenne;
	private String adresse;

	public String getNom() {
		return nom;
	}

	public void setNom(String nom) {
		if(nom==null || nom.length()<8 || nom.length()>30) {
			System.out.println("le nom doit etre entre 8 et 30 caractéres");
			return;
		}
		this.nom=nom;
	
	}

	public int getAge() {
		return age;
	}

	public void setAge(int age) {
		if(age<18||age>28) {
			System.out.println("l'age doit etre entre 18 et 28");
			return ;
		}
		this.age = age;
	}

	public double getMoyenne() {
		return moyenne;
	}

	public void setMoyenne(double moyenne) {
		if(moyenne<0|| moyenne>20) {
			return ;
		}
		this.moyenne = moyenne;
	}

	public String getAdresse() {
		return adresse;
	}

	public void setAdresse(String adresse) {
		this.adresse = adresse;
	}

	Etudiant() {

	}

	Etudiant(String nom, int age, double moyenne, String adresse) {
		setNom(nom);
		setAge(age);
		setMoyenne(moyenne);
		this.adresse = adresse;
	}

	void info() {
		System.out.println("nom Etudiant :" + this.nom + " " + "age :" + this.age + " " + "moyenne :" + this.moyenne
				+ " " + "adresse :" + this.adresse);
	}
}
